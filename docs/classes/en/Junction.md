# 1. General Information
- **Class Name:** `Junction`
- **Type:** Activity
- **Purpose:** Acting as the main menu or navigation hub of the application. It allows users to choose between four main categories: Education, Trips, Free Time, and Something Original.
- **Interaction:** Navigates to `Education`, `Trips`, `FreeTime`, or `SomethingOriginal` activities based on user clicks.

# 2. Variables (Class Fields)
The class does not define any global variables. All interactions are handled directly through method calls linked to UI buttons.

# 3. Class Methods
### Method name: `onCreate`
- **Type:** `protected`
- **Return value:** `void`
- **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `savedInstanceState` | `Bundle` | Saved state data. |
- **What does the method do:** Sets the layout for the main menu.
- **When called:** When the activity starts after the intro video.

### Method name: `goToEducation`, `goToTrips`, `goToFreeTime`, `goToSomethingOriginal`
- **Type:** `public`
- **Return value:** `void`
- **Parameters:**
| Name | Type | Description |
| :--- | :--- | :--- |
| `v` | `View` | The view (button) that was clicked. |
- **What do they do:** Each method creates an `Intent` targeting the respective Activity and starts it.
- **When called:** When the user clicks one of the buttons in the main menu.
- **What is important to understand:** These methods must be `public` and accept a `View` parameter to be visible in the XML layout's `onClick` attribute.

# 4. Lifecycle
- **`onCreate()`**:
    - **When called:** When the Activity is created.
    - **What happens:** Displays the main menu layout.

# 5. Interface Interaction (UI)
- **Elements used:** Buttons.
- **Relationship to code:** Buttons in `activity_junction.xml` use the `android:onClick` attribute to call the methods in this class.
- **Events handled:** Click events.

# 6. Interaction with other components
- **Transitions:** Uses `Intent` to start four different thematic Activities.

# 7. General logic
The user is presented with four buttons. Clicking any button triggers an Intent that opens a new screen related to that specific topic.

# 8. Simplified explanation
**Explanation in simple words:**
`Junction` is like a crossroads or a signpost in a forest. It doesn't perform complex calculations itself; instead, it points you in the right direction. If you want to learn something, you follow the "Education" sign. If you want to travel, you go towards "Trips". It's the central station where you decide your next destination in the app.
