# Event Manager · ICS 108

A JavaFX desktop application with two ways to use the same event catalog. Visitors can browse events and book a ticket. Administrators can create, edit and delete listings, then save the catalog locally.

## Try a complete workflow

1. Open **Admin** and create an event with a title, date, location and capacity.
2. Choose **Save Events** to write the catalog to [events.txt](src/ems/events.txt).
3. Open the visitor view, use **Next** or **Previous** to find the event and choose **Book**. Use fictional details for the demo.

## How it works

[EMS.java](src/ems/EMS.java) builds the JavaFX screens. [EMSCore.java](src/ems/EMSCore.java) manages the in-memory collections of events, users and tickets. The text file stores the event catalog. Back it up before editing sample events.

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
