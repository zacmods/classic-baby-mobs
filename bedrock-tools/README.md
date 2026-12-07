# Bedrock pack generator

`build.py` builds the two Bedrock resource packs from Mojang's official vanilla samples
(https://github.com/Mojang/bedrock-samples). It merges each baby mob's entity file from 26.0 (before
Tiny Takeover) with the current one, so the old and new looks can be switched per mob.

Run it with `python3 bedrock-tools/build.py`. It downloads what it needs from bedrock-samples the first
time (into `bedrock-tools/bedrock-samples`, ignored by git) and writes to `bedrock-tools/out/`:

- `Classic-Baby-Mobs.mcpack`: per-mob toggles in the pack's Settings screen
- `Classic-Baby-Mobs-All-Classic.mcpack`: every baby classic, no settings

These two files are what you upload to CurseForge. The store text is in `CURSEFORGE.md`.
GitHub also builds them on every push (Actions tab → latest run → **classic-baby-mobs-bedrock**).

`python3 bedrock-tools/validate.py bedrock-tools/out/ClassicBabyMobs` checks that every animation,
controller, model and texture the packs refer to exists. It currently lists 7 animations
(camel, cat, fox, sheep, villager) that Mojang's own current entity files name but never play;
they are harmless.

When Bedrock updates: change `NEW_TAG` in `build.py` (and `NEW` in `common.py`), and raise the version
number passed to `manifest()`. Keep `uuids.json` unchanged so the packs keep their identity.
