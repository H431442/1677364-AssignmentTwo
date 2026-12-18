# COMPX202/Y05853 — Assignment Two: Whack-a-Mole

Android implementation of the classic Whack-a-Mole arcade game, built to match the
Assignment Two specification, the four XML layout diagrams, the UML state diagram,
the UML class diagram and the reference screenshots.

Student ID (UoW): **1677364**  |  Repository: `1677364-AssignmentTwo`

## Gameplay

- 3x3 grid of mole holes; a mole appears in a random hole every 1 second.
- Tap a visible mole before it disappears to score one point.
- A 30-second `CountDownTimer` updates the timer every second and ends the round.
- After the round, the player enters their name and chooses an avatar colour
  (Grey, Blue, Orange, Green, Purple, Pink).
- The `Leaderboard` singleton stores and displays the top five scores in descending order.

## Architecture (UML Class Diagram — Appendix D)

| Class | Responsibility |
|---|---|
| `MainActivity` | Launch screen; `onClickPlay()`, `onClickLeaderboard()` |
| `GameActivity` | Hosts the 3x3 grid and owns one `GameLogic` instance |
| `GameLogic` | `Handler` mole loop, 30 s `CountDownTimer`, scoring, 9 `Mole` objects |
| `Mole` | Hole index, `ImageView`, visibility flag |
| `PlayerActivity` | Reads final score, collects name + avatar colour, `onClickSubmit()` |
| `Player` | Immutable name / avatar `Drawable` / score value object |
| `Leaderboard` | **Singleton** (`getInstance()`) maintaining `ArrayList<Player>` (max 5) |
| `LeaderboardActivity` | Renders the five leaderboard rows (`iv_leaderboard_avatar1..5`, etc.) |

### Design pattern: Singleton

`Leaderboard` uses a private constructor plus a synchronized `getInstance()` method so
that `PlayerActivity` (writer) and `LeaderboardActivity` (reader) share one in-memory
top-five table throughout the application lifecycle, exactly as shown by the `1` and
`0.5..5` multiplicities in Appendix D.

## Navigation (UML State Diagram — Appendix C)

```
MainActivity --"Play Game"--> GameActivity --timer finishes--> PlayerActivity
     ^                            |                              |         |
     |------ Back -----------------|                              | Back    | Submit
     |                                                            v         v
     |---------------------- Back / Back ------------------ LeaderboardActivity
```

`android:noHistory="true"` on `GameActivity`, `PlayerActivity` and `LeaderboardActivity`
removes finished screens from the back stack (Appendix E.3), so the Back button returns
directly to `MainActivity` as required by the state diagram.

## Android API notes (Appendix E)

- `Handler` + `postDelayed(Runnable, MOLE_DISPLAY_TIME)` drives the repeating mole loop
  without blocking the UI thread, and is cancelled in `stopMoleLoop()`.
- `new CountDownTimer(30000, 1000)` ticks once per second and transitions to
  `PlayerActivity` in `onFinish()`, passing the final score via an Intent extra.
- Primary colour `#6750A4` (purple) is defined in `res/values/colors.xml`.

## Building and running

Open the folder in Android Studio (Giraffe or newer, JDK 17+, Android SDK platform 34),
let Gradle sync, then Run on a Pixel 6 emulator or a physical device (API 26+).

Command line:

```bash
./gradlew assembleDebug
```

## Commit history

The repository is intentionally committed in stages, one commit per major addition:
project setup & resources, XML layouts, model classes (Singleton), game logic,
activities, and documentation.
