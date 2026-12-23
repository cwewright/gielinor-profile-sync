package org.gielinor.profilesync;

import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Keybind;
import net.runelite.client.config.Range;

@ConfigGroup(GielinorProfileSyncPlugin.CONFIG_GROUP)
public interface GielinorProfileSyncConfig extends Config
{
	@ConfigSection(
		name = "Character history captures",
		description = "Save privacy-minded scene and character records locally.",
		position = 1
	)
	String characterCaptures = "characterCaptures";

	@Range(min = 10, max = 1000)
	@ConfigItem(
		keyName = "exportIntervalTicks",
		name = "Export interval",
		description = "Game ticks between local snapshots. 100 ticks is about one minute.",
		position = 0
	)
	default int exportIntervalTicks()
	{
		return 100;
	}

	@ConfigItem(
		keyName = "captureHotkey",
		name = "Capture scene",
		description = "Save a cropped scene and character details locally. Other players and overlays may be visible.",
		section = characterCaptures,
		position = 0
	)
	default Keybind captureHotkey()
	{
		return Keybind.NOT_SET;
	}

	@ConfigItem(
		keyName = "captureVesselHotkey",
		name = "Capture current vessel",
		description = "While aboard your own boat, save a privacy-cropped portrait correlated to that exact fleet slot.",
		section = characterCaptures,
		position = 1
	)
	default Keybind captureVesselHotkey()
	{
		return Keybind.NOT_SET;
	}

	@ConfigItem(
		keyName = "showFramingGuide",
		name = "Show framing guide",
		description = "Preview the scene crop and highlight your character. Overlays can still appear.",
		section = characterCaptures,
		position = 2
	)
	default boolean showFramingGuide()
	{
		return false;
	}

	@Range(min = 5, max = 300)
	@ConfigItem(
		keyName = "recentBankSeconds",
		name = "Bank context window",
		description = "Seconds after closing a bank that a capture may be tagged as a bank scene.",
		section = characterCaptures,
		position = 3
	)
	default int recentBankSeconds()
	{
		return 60;
	}

	@ConfigItem(
		keyName = "automaticCaptures",
		name = "Automatic history captures",
		description = "Save a cropped scene at the selected interval after gaining XP. Other players and overlays may be visible.",
		section = characterCaptures,
		position = 4
	)
	default boolean automaticCaptures()
	{
		return false;
	}

	@Range(min = 15, max = 240)
	@ConfigItem(
		keyName = "automaticCaptureMinutes",
		name = "Automatic capture interval",
		description = "Minutes of logged-in play between automatic skill-history scenes.",
		section = characterCaptures,
		position = 5
	)
	default int automaticCaptureMinutes()
	{
		return 60;
	}

	@Range(min = 1, max = 30)
	@ConfigItem(
		keyName = "skillContextMinutes",
		name = "Skill context window",
		description = "How recently XP must have changed for an automatic scene to receive that skill tag.",
		section = characterCaptures,
		position = 6
	)
	default int skillContextMinutes()
	{
		return 10;
	}

	@ConfigItem(
		keyName = "automaticBankCaptures",
		name = "After-bank captures",
		description = "Save a scene after closing the bank until this character has two bank scenes. Other players and overlays may be visible.",
		section = characterCaptures,
		position = 8
	)
	default boolean automaticBankCaptures()
	{
		return false;
	}

	@Range(min = 30, max = 500)
	@ConfigItem(
		keyName = "captureRetention",
		name = "Local capture limit",
		description = "Pending scenes per character. Keeps two bank scenes and the latest scene for each skill and owned vessel.",
		section = characterCaptures,
		position = 7
	)
	default int captureRetention()
	{
		return 100;
	}
}
