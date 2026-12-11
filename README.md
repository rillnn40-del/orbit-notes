# Orbit Notes

Spatial sticky notes for **PICO OS 6**, built with the **PICO Spatial SDK** (Android/Kotlin) and an AI coding agent, for the [Build with AI – PICO Space Program](https://pico-space-program.devpost.com/) competition.

Jot a thought, pin what matters, tap a note to change its colour, and tap Done to clear it. The board floats beside you while you work.

## Status
Early work in progress (v0.1.0): one planar notes window, in-memory board.

## Roadmap
- [x] Add / pin / recolour / clear notes (pure `NoteBoard` model with unit tests)
- [x] Planar notes window
- [ ] Pull a note out into its own small window you can place anywhere in your room
- [ ] Save notes between sessions
- [ ] Voice input

## Build & run
1. Set up Android Studio with the PICO Spatial Plugin ([guide](https://developer.picoxr.com/document/spatial-sdk/set-up-development-environment/)).
2. Open this project and run it on the **PICO Emulator** (no headset needed).

## License
Apache-2.0
