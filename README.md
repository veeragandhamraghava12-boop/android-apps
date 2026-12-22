# Android Apps

Android apps and small UI examples in Kotlin and Java. Each folder is its own Gradle project: open that folder in Android Studio.

## Apps

| App | Description |
|-----|-------------|
| [weather](apps/weather) | Weather by city or location, with Google Places suggestions (Kotlin, Jetpack Compose, Retrofit) |
| [flickr-search](apps/flickr-search) | Flickr image search with a grid and detail screen (Kotlin, Compose) |
| [countries](apps/countries) | Country list using MVVM and Retrofit (Java) |
| [albums](apps/albums) | Albums and photos from a REST API (Kotlin) |
| [food-order](apps/food-order) | Build-your-own-bowl order screen (Kotlin) |

## API keys

The weather app needs two keys in `apps/weather/local.properties`, which git ignores:

```properties
GOOGLE_PLACES_API_KEY=your-key
WEATHER_API_KEY=your-key
```

## Basics

One concept per project: [AlertDialog](basics/AlertDialog), [BroadcastReceivers](basics/BroadcastReceivers), [ButtonNavigationView](basics/ButtonNavigationView), [CheckBoxAndRadioButtons](basics/CheckBoxAndRadioButtons), [ComposeEx](basics/ComposeEx), [EditText](basics/EditText), [ExplicitIntents](basics/ExplicitIntents), [ForegroundService](basics/ForegroundService), [Fragments](basics/Fragments), [ImplicitIntents](basics/ImplicitIntents), [IntentService](basics/IntentService), [Intents](basics/Intents), [JsonRecycler](basics/JsonRecycler), [MyServices](basics/MyServices), [Permissions](basics/Permissions), [Profile](basics/Profile), [PushNotification](basics/PushNotification), [RecycleView](basics/RecycleView), [RecyclerView](basics/RecyclerView), [SharedPreferences](basics/SharedPreferences), [SlideMenu](basics/SlideMenu), [Spinner](basics/Spinner), [SwapableViews](basics/SwapableViews), [TextView](basics/TextView), [ToastAndContext](basics/ToastAndContext), [ToolBar](basics/ToolBar).
