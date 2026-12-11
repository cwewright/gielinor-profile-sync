package org.gielinor.profilesync;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

final class AchievementDiaryTaskSignals
{
	private final Map<String, List<Task>> tiers = new LinkedHashMap<>();

	static AchievementDiaryTaskSignals load() throws IOException
	{
		AchievementDiaryTaskSignals catalogue = new AchievementDiaryTaskSignals();
		Set<String> taskIds = new HashSet<>();
		try (InputStream stream = AchievementDiaryTaskSignals.class.getResourceAsStream("diary-task-signals.tsv"))
		{
			if (stream == null)
			{
				throw new IOException("Missing diary task signal catalogue");
			}
			try (BufferedReader reader = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8)))
			{
				String line;
				while ((line = reader.readLine()) != null)
				{
					if (line.isBlank() || line.startsWith("#")) continue;
					String[] fields = line.split("\t");
					if (fields.length != 4 || !taskIds.add(fields[2]))
					{
						throw new IOException("Invalid or duplicate diary task definition");
					}
					List<Flag> flags = new ArrayList<>();
					for (String flag : fields[3].split(","))
					{
						flags.add(Flag.parse(flag));
					}
					String tier = fields[0] + ":" + fields[1];
					catalogue.tiers.computeIfAbsent(tier, key -> new ArrayList<>()).add(new Task(fields[2], flags));
				}
			}
		}
		return catalogue;
	}

	AchievementDiarySnapshot.TaskReader reader(AchievementDiarySnapshot.SignalReader varps,
		AchievementDiarySnapshot.SignalReader varbits, long observedAt)
	{
		return (region, tier, count, total) -> {
			List<Task> tasks = tiers.get(region + ":" + tier);
			if (count == null || count == 0 || tasks == null || tasks.size() != total) return Map.of();
			Map<String, Object> completed = new LinkedHashMap<>();
			for (Task task : tasks)
			{
				for (Flag flag : task.flags)
				{
					Integer value = flag.read(varps, varbits);
					if (value == null) return Map.of();
					if (flag.varp ? (value >>> flag.expected & 1) == 1 : value == flag.expected)
					{
						completed.put(task.id, Map.of("complete", true, "observedAt", observedAt));
						break;
					}
				}
			}
			// Let the journal supply the task identities if flag coverage disagrees with the game count.
			return completed.size() == count ? completed : Map.of();
		};
	}

	private static final class Task
	{
		private final String id;
		private final List<Flag> flags;

		private Task(String id, List<Flag> flags)
		{
			this.id = id;
			this.flags = flags;
		}
	}

	private static final class Flag
	{
		private final boolean varp;
		private final int id;
		private final int expected;

		private Flag(boolean varp, int id, int expected)
		{
			this.varp = varp;
			this.id = id;
			this.expected = expected;
		}

		private Integer read(AchievementDiarySnapshot.SignalReader varps, AchievementDiarySnapshot.SignalReader varbits)
		{
			try
			{
				return (varp ? varps : varbits).read(id);
			}
			catch (RuntimeException e)
			{
				return null;
			}
		}

		private static Flag parse(String text) throws IOException
		{
			if (!text.matches("[pb][0-9]+:[0-9]+")) throw new IOException("Invalid diary task flag");
			int colon = text.indexOf(':');
			boolean varp = text.charAt(0) == 'p';
			int expected = Integer.parseInt(text.substring(colon + 1));
			if (varp && expected >= Integer.SIZE) throw new IOException("Invalid diary task bit offset");
			return new Flag(varp, Integer.parseInt(text.substring(1, colon)), expected);
		}
	}
}
