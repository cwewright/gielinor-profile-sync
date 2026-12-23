# Gielinor Profile Sync

Gielinor Profile Sync saves your character's progress and gear to a local file
as you play. Open your bank or a boat's cargo hold to include its contents.
The plugin works on its own.

The screenshots below show how the optional [Sailor's Log dashboard](https://osrs.cwew.org/)
uses these exports.

## Your character and your next adventure

See your RuneLite character alongside suggested quests, useful diary errands,
and goals suited to your progress. Explore skills, Slayer, Collection Log pages,
and progress history from the same dashboard.

![Sailor's Log character dashboard with quest recommendations and an achievement diary goal](https://raw.githubusercontent.com/wiki/cwewright/gielinor-profile-sync/images/command-deck-2026-11-09.jpg)

## Find something worth cooking

Browse recipes by level, healing, training value, or ingredients you already have.
Compare dishes, follow their preparation steps, and scale a shopping list for
your next cooking session.

![The Cookbook showing recipe filters, bank-aware recommendations, and cooked karambwan details](https://raw.githubusercontent.com/wiki/cwewright/gielinor-profile-sync/images/cookbook-2026-11-09.jpg)

## Keep an eye on your supplies

Build a market watchlist and compare observed prices, trading volume, and price
history. The Money Making section also helps you explore earning routes suited
to your account.

![The market desk with a supply watchlist and seven days of yew log prices and trading volume](https://raw.githubusercontent.com/wiki/cwewright/gielinor-profile-sync/images/market-2026-11-09.jpg)

## Plan where to go next

Find activities, banks, and travel options on the Gielinor Atlas. Filter by skill
and access, compare destinations, and build a trip around the activities you
want to do.

![The Gielinor Atlas showing activity filters, bank locations, and travel options](https://raw.githubusercontent.com/wiki/cwewright/gielinor-profile-sync/images/atlas-2026-11-09.jpg)

## Keep your next goal beside the game

With a compatible Sailor's Log companion, the sidebar brings in two suggested
quests and ideas for your lowest skill. Your observed Slayer and Hunter
assignments appear alongside them. Choose **Make this my focus** to expand a
card's next steps and Wiki guide while keeping the other suggestions compact.
Slayer counts and skill XP update locally; your published Cooking or
Construction supply checklist stays available below.

## Your data, your choice

- Privacy-minded: the RuneLite plugin makes no network requests. Exports stay on your PC.
- The separate companion uploads only after you connect it; a website account is optional.
- Your last observed bank and Collection Log pages remain available between visits.

<details>
<summary>Exported data and file location</summary>

### What it exports

- Skill levels and XP, including Sailing
- A small selection of distinct character poses for compatible avatar displays
- A sidebar checklist for your logged-in character’s Construction or Cooking plan
- Manual and opt-in automatic character-history scenes, including portraits of your own Sailing boats
- Sailing boat names, fitted components, and observed cargo with freshness information
- House furniture and room layouts observed while visiting your own house in building mode
- Hunter Rumours observed in Hunter Guild dialogue or Quetzal whistle messages, with completed-rumour totals captured from the game's Hunter Guild total message and retained across restarts
- Mastering Mixology reward points and stored hopper paste, with separate Mox, Aga, and Lye balances
- Collection Log pages you have opened, retained separately for each account
- Quest states
- Achievement Diary task counts, tier completion, and separately claimed rewards
- Named diary task completion, captured automatically when you open each region's diary journal and retained for that character after it closes
- Current Slayer assignment, remaining count, assigned area, points, and task streak
- Bank, inventory, and equipment snapshots with freshness metadata
- Grand Exchange offers and RuneLite price estimates
- A player appearance descriptor and compact local-player model for private avatars

Profile exports omit world numbers, exact coordinates, FPS, account credentials
and Discord details.

### Optional scene photos

Each cropped image has a local record of appearance, animation and pose,
camera angle and zoom, and a broad map region when available. Other players
and overlays may still appear in the picture. Review photos before sharing.

Periodic skill photos and photos after closing the bank are separate settings.
Both start off. The bank option stops once you have two bank scenes for that
character. Each character has a separate folder for new photos.

### Where the file lives

After logging in, the plugin writes:

```text
%USERPROFILE%\.runelite\plugin-data\gielinor-profile-sync\latest.json
```

It also keeps one account-named JSON file in the same directory. Output stays
local; this plugin performs no network requests. A separate, user-controlled
sync tool may copy `latest.json` to a private service or repository.

RuneLite automatically moves existing exports from `.runelite/gielinor-profile-sync`
to this directory. Update any external sync tool to use the new path.

Snapshots refresh on the configured interval and promptly after bank,
inventory, or equipment changes so short bank visits are not missed.

</details>

<details>
<summary>Development</summary>

Run the tests with:

```text
gradlew.bat test
```

Run the RuneLite development client with:

```text
gradlew.bat run
```

See [docs/schema-v1.md](docs/schema-v1.md) for the stable top-level contract.

</details>

## Hunter Rumours field guide

Open the Hunter Rumours tab inside the Sailor's Log sidebar to see your observed assignment, creature picture, hunting locations, and supplies. Check your Quetzal whistle or Guild Hunter dialogue after changing rumours. Unobserved assignments remain unknown.

Creature images are © Jagex, sourced from the OSRS Wiki. Individual source links and the guide verification date are recorded in `src/main/resources/org/gielinor/profilesync/hunter/guide.json`. The guide and small images are bundled locally; this tab makes no network requests.
