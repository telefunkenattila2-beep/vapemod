# Vape Mod (Forge 1.16.5)
Build: install JDK 8, copy `gradlew`, `gradlew.bat` and the `gradle/` folder from the official
Forge 1.16.5 MDK (files.minecraftforge.net) into this folder, then run `./gradlew build`.
Jar: build/libs/vapemod-1.16.5-1.0.0.jar -> mods folder. Dev: `./gradlew runClient`.

Custom sounds: put .ogg files in assets/vapemod/sounds/ and point sounds.json "name" entries
at them (e.g. "vapemod:vape_inhale") instead of the vanilla "type":"event" entries.
