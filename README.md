# Compose Remote Demo (Server-Driven UI)

This project demonstrates a modern **Server-Driven UI (SDUI)** architecture using **Jetpack Compose Remote**. It enables rendering complex, fully interactive screens on an Android client where the layout tree, components, assets, and actions are dynamically defined and served by a Kotlin JVM backend on the fly.

Both the client and the backend use the familiar Jetpack Compose Composable programming style.

🔗 **Презентация проекта:** [https://remote-compose-138845097556.asia-southeast1.run.app](https://remote-compose-138845097556.asia-southeast1.run.app)

---

## Screenshots

Here is the application rendering server-driven screens in real time:

| Banking Dashboard | Playground Home Gateway | Detail Showcase |
| :---: | :---: | :---: |
| ![Banking Dashboard](screenshots/dashboard.png) | ![Playground Home](screenshots/playground.png) | ![Typography Detail](screenshots/typography.png) |

---

## Project Structure

The project is split into two modules:

```text
compose_remote_demo/
├── android/            # Android Client Application
│   └── app/            # Hosts the RemotePlayer displaying server-driven screens
└── backend/            # Kotlin JVM Ktor Server
    ├── src/main/       # Composable screen definitions & head-less JVM stubs
    └── screenshots/    # Visual assets for documentation
```

### 1. Android Client (`/android`)
- Implements the playback shell using Compose Remote's client player.
- Fetches serialized binary screen definitions from the backend and inflates them into native Jetpack Compose layouts.
- Handles custom host actions (e.g. `TOAST` messages, back navigation `BACK`, screen transitions `NAVIGATE`).

### 2. JVM Backend Server (`/backend`)
- Built on top of **Ktor** (port `8080`).
- Configured with the **Kotlin Compose compiler plugin** to support writing declarative `@Composable` code on the server.
- Contains **headless JVM stubs** (for classes like `android.graphics.Canvas`, `Bitmap`, and `LocalConfiguration`) allowing composition to run in pure Java environments without the Android SDK.
- Renders screens using standard capital layouts (`Box`, `Column`, `Row`, `Spacer`, `Text`, `Image`) and modifier chaining, serializing the resulting nodes into optimized remote binary packets.

---

## Server Endpoints

The Ktor server serves the following endpoints (returning binary octet-streams):

| Endpoint | Description |
| :--- | :--- |
| `/bankdemo` | A rich, modern mobile banking dashboard layout featuring a profile header, card sliders, quick transfer action chips, list items, and news feed. |
| `/v1/screen/playground` | The main hub layout showing available playground sections. |
| `/v1/screen/typography` | Educational detail showing type scales, font sizes (sp), line-heights, and font families. |
| `/v1/screen/layouts` | Visual specs demonstrating Row/Column weight nesting, vertical/horizontal alignment behaviors, and Box overlays. |
| `/v1/screen/media` | Media loader showcasing local vectors, remote network images, and content scaling types (Fit, Crop, Stretch). |

---

## How it Works: Composable Backend

The backend is built so Android developers feel right at home. Screens are defined using standard Composable functions and modifiers:

```kotlin
@Composable
private fun HeaderWidget(
    avatarImage: Int,
    chevronRightIcon: Int,
    shieldIcon: Int,
    notificationIcon: Int,
    modifier: RemoteModifier = Modifier
) {
    Row(
        modifier.fillMaxWidth().padding(16.dp, 48.dp, 16.dp, 12.dp),
        horizontalArrangement = Arrangement.Start,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier
                .size(40.dp)
                .clip(RemoteRoundedCornerShape(20.dp))
                .background(COLOR_ITEM_HIGHLIGHT.rc)
        ) {
            Image(RemoteBitmapFromId(avatarImage), "Avatar", Modifier.fillMaxSize())
        }
        Spacer(Modifier.width(12.dp))
        Text("Данияр", color = COLOR_TEXT_WHITE.rc, fontSize = 22.sp, fontWeight = FontWeight.Bold)
    }
}
```

---

## Getting Started

### Prerequisites
- JDK 17 or higher
- Android Studio Ladybug (or newer) to run the client app

### Step 1: Run the Backend Server
Navigate to the `backend` directory and run the Gradle task to spin up Ktor:

```bash
cd backend
./gradlew run
```

The server will start up on `http://localhost:8080`. You can check if the server is healthy by fetching any endpoint:
```bash
curl -i http://localhost:8080/bankdemo
```

### Step 2: Run the Android Client
1. Open the `/android` directory as a project in Android Studio.
2. Build and run the `app` module on an Android Emulator or physical device.
3. Ensure the emulator can access host loopback (`10.0.2.2:8080`) to fetch the screens.
