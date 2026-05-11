# 1. General Information
- **Class Name:** `Start`
- **Type:** Activity
- **Purpose:** This is the entry point (Splash Screen) of the application. It plays an introductory video to welcome the user and automatically transitions to the next screen when the video finishes.
- **Interaction:** It transitions to the `Junction` Activity.

# 2. Variables (Class Fields)
The class does not define any global variables. Local variables are used within the `onCreate` method.

| Name | Type | Purpose | Where is it used |
| :--- | :--- | :--- | :--- |
| `videoView` | `VideoView` | To display the intro video. | `onCreate()` |
| `videoPath` | `String` | Stores the path to the video file in resources. | `onCreate()` |
| `uri` | `Uri` | Uniform Resource Identifier to locate the video file. | `onCreate()` |

# 3. Class Methods
### Method name: `onCreate`
- **Type:** `protected`
- **Return value:** `void` (nothing)
- **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `savedInstanceState` | `Bundle` | Contains saved data if the activity is recreated. |
- **What does the method do:**
    1. Calls the parent `super.onCreate` to initialize the activity.
    2. Sets the layout from `activity_start.xml`.
    3. Finds the `VideoView` in the layout by its ID.
    4. Constructs a string path to the video file located in `res/raw/api`.
    5. Converts the path string into a `Uri` object.
    6. Attaches the video `Uri` to the `VideoView`.
    7. Sets a `OnCompletionListener` that triggers when the video stops.
    8. Inside the listener: Creates an `Intent` to move to `Junction.class`, starts it, and calls `finish()` to remove the splash screen from the history stack.
    9. Starts the video playback.
- **When called:** Automatically by the Android system when the app starts.
- **What is important to understand:** The `finish()` call is crucial so that if the user presses the "Back" button from the main menu, they don't return to the intro video.

# 4. Lifecycle
- **`onCreate()`**:
    - **When called:** When the Activity is first created.
    - **What happens:** Initialization of the UI and starting the video.

# 5. Interface Interaction (UI)
- **Elements used:** `VideoView`.
- **Relationship to code:** `findViewById(R.id.videoView)` is used to link the XML element to the Java object.
- **Events handled:** Video completion event (`OnCompletionListener`).

# 6. Interaction with other components
- **Transitions:** Uses an `Intent` to navigate to the `Junction` Activity.
- **Resources:** Accesses a video file from the `res/raw` folder.

# 7. General logic
The class starts, immediately plays a video, and once the video is over, it moves the user to the main navigation hub of the app and closes itself.

# 8. Simplified explanation
**Explanation in simple words:**
Imagine you are entering a cinema. Before the movie starts, you see a short logo animation of the production company. `Start` is exactly that logo animation. It plays automatically, and once it's done, you are "moved" into the main theater (the `Junction` screen) to choose what you want to watch. It's a "gatekeeper" that makes the app look more professional with a video intro.
