# Millionere GPT

**Millionere GPT** is a Fabric client mod for Minecraft 1.21.4. The project starts with a clean, testable foundation for an in-game progression assistant.

## Current version
- Fabric client mod scaffold
- Press **右**? No — press **M** to open the Millionere GPT dashboard.
- Dashboard placeholder for progress toward the 1,000,000 target.
- No autonomous gameplay or market actions are enabled.

## Requirements
- Minecraft 1.21.4
- Java 21
- Fabric Loader
- Fabric API

## Build
Install Gradle 8.12 or use the included GitHub Actions build. Run:

```bash
gradle build
```

The mod JAR will be in `build/libs/`.

## Safety and server rules
Automation must only be used in singleplayer or on a server where the server owner explicitly permits it. This project will not implement anti-cheat bypasses, stealth, or evasion of server protections. Public-server features must respect the server's rules and APIs.

## Roadmap
1. Dashboard and configuration.
2. Read-only inventory and progression analysis.
3. Local test-world planning and simulation.
4. Optional integrations only where explicitly permitted.

## License
MIT
