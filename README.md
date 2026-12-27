# Event manager · ICS 108

JavaFX desktop prototype for browsing events and managing a local catalog. The application reads and writes `src/ems/events.txt`. Keep a backup if you edit the samples.

## Run locally

Use JDK 17 and the JavaFX 17 SDK. Set PATH_TO_FX to its lib directory. In a macOS or Linux shell, run the following from this folder.

```bash
mkdir -p out
javac --module-path "$PATH_TO_FX" --add-modules javafx.controls -d out src/ems/*.java
read -rs EMS_ADMIN_PASSWORD
export EMS_ADMIN_PASSWORD
java --module-path "$PATH_TO_FX" --add-modules javafx.controls -cp out ems.EMS
```

Enter a nonempty demo password at the silent prompt. Sign in as admin using that password. This local demo has no production identity service.
