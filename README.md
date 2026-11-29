# Alarm_Clock
A simple Java-based alarm clock that allows users to set an alarm and plays an audio file when the specified time is reached.


# Alarm Clock ⏰

A simple **Alarm Clock application built using Java** that allows users to set a specific alarm time and plays an audio file when the set time is reached.

## Features
- Set an alarm using a specific time.
- Continuously checks the current system time.
- Plays an audio file when the alarm goes off.
- Uses Java Multithreading (`Runnable` and `Thread`) for time monitoring.
- Uses Java Sound API for audio playback.

## Technologies Used
- Java
- Java Time API (`LocalTime`)
- Multithreading
- Java Sound API (`javax.sound.sampled`)

## How to Run
1. Clone or download this repository.
2. Open the project in your preferred Java IDE.
3. Update the audio file path in the source code.
4. Run `AlarmClock.java`.
5. Set your desired alarm time.

**Note:** The audio file should be in a supported format, preferably WAV.
