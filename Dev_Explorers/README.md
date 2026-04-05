🎀 Chaos Playground Android App 🎀

A fun Android app that fetches jokes, Pokemon info, and space news/images from online APIs. Built with Kotlin, Retrofit, Coroutines, and Glide.

Features
Explore Space: Fetches the latest space news or images from Spaceflight News API.
Laugh with Jokes: Displays random Kanye quotes.
Pokemon Fun: Shows a sample Pokemon/character from Rick & Morty API with its image.
APIs Used
Category	API	Endpoint
Humor	Kanye Rest	https://api.kanye.rest

Fandom	Rick & Morty	https://rickandmortyapi.com/api/character

Science	Spaceflight News	https://api.spaceflightnewsapi.net/v4/articles/
Screenshots

(Add screenshots here if available)

Setup Instructions
Clone the repository
git clone <your-repo-url>
Open in Android Studio
Add Internet Permission in AndroidManifest.xml:
<uses-permission android:name="android.permission.INTERNET" />
Dependencies (add to build.gradle):
implementation 'com.squareup.retrofit2:retrofit:2.9.0'
implementation 'com.squareup.retrofit2:converter-gson:2.9.0'
implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.6.4'
implementation 'com.github.bumptech.glide:glide:4.15.1'
implementation 'com.google.android.material:material:1.9.0'
Run the App
Project Structure
com.example.app_event
│
├── api
│   ├── ApiClient.kt       # Retrofit clients for each API
│   └── ApiService.kt      # API interface definitions
│
├── model
│   ├── Joke.kt            # Model for Kanye quotes
│   ├── Pokemon.kt         # Model for Pokemon/characters
│   └── SpaceImage.kt      # Model for Space news/image
│
├── repository
│   └── DataRepository.kt  # Fetches data from APIs
│
└── ui
└── MainActivity.kt    # Main activity handling UI & API calls
How to Use
Open the app on your device/emulator.
Click Explore Space to fetch the latest space news.
Click Let's Laugh to fetch a random Kanye quote.
Click Check it to see a Pokemon/character with its image.
Notes
Make sure you have an active Internet connection.
All data is fetched live from public APIs.
Contributors
Developed by:TEAM DEV_EXPLORERS( NIDHI,GAYATHRY,NIVEDITA )
APIs by their respective providers.

VIDEO LINK:
https://drive.google.com/file/d/1UQPEwO9U5j1SoQ-pVLROFriERaSVdc1G/view?usp=sharing

THANK YOU.......❤️