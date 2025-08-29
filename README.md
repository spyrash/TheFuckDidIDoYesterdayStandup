# Standup Notes

A minimal Java Swing app to quickly jot down what you did yesterday (or today), so you don’t show up unprepared for your daily standup.  
Notes are saved in a plain text file (`standup.txt`) in the current directory and automatically reloaded on the next launch.

## How it works
- On launch, a window with a `JTextArea` appears.
- If a `standup.txt` file already exists, its contents are loaded into the editor.
- When closing the window or quitting the app (even with **⌘Q** on macOS), the contents are saved back to `standup.txt`.

## Requirements
- **Java 8+**
- Works on macOS, Linux, or Windows (mainly tested on macOS).

## Compile and Run
Compile:
```bash
javac StandupNotes.java
```
Run
```bash
java StandupNotes
```
For convenience, you can create a small executable script (e.g. standup):
```bash
cd /Users/<your-username>/standup-notes
java StandupNotes
```
Make it executable:
```bash
chmod +x standup
```
Now you can launch it from the terminal with:
```bash
./standup
```

## Quick Launch on macOS with Automator
Instead of opening the terminal every time, you can create a macOS app (.app) that runs your script:
1. Open Automator and create a new Application.
2. Add the action Run Shell Script.
3. Paste the following:
```bash
cd /Users/<your-username>/standup-notes
./standup
```
(replace <your-username> with your actual macOS username).
4. Save the app as Standup.app (for example in ~/Applications or /Applications).
5. You can now:
- Launch it with Spotlight (⌘Space → type Standup → Enter),
- Drag it to the Dock for quick access,
- Or assign a global keyboard shortcut using tools like Raycast
, FastScripts
, or Keyboard Maestro.

## Output File
All notes are automatically saved in:
```bash
standup.txt
```
You can version this file with git, sync it to the cloud, or share it with your team.

## Future Ideas
- Add automatic timestamps.
- Export notes to Markdown/HTML.
- Daily mode with a separate file for each day.
