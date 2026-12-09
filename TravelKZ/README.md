# TravelKZ

Қазақстанның туристік орындары мен турлары туралы ақпараттық және бронь жасауға арналған Android қосымшасы.

**Ұраны:** Қазақстанды бірге ашайық!

Интерфейс қазақ тілінде. Баптаулардан орыс және ағылшын тілдерін қосуға болады.

Package name: `com.example.travelkz`

## Қолданылған технологиялар

- Kotlin
- Jetpack Compose
- Material 3
- MVVM
- Navigation Compose
- Room Database
- DataStore Preferences
- Coil Compose
- Kotlin Coroutines және Flow
- Firebase Authentication / Firestore / Storage (қосымша)
- Google Maps Compose (қосымша)

Android параметрлері: minSdk 24, compileSdk 35, targetSdk 35, JDK 17, Gradle Kotlin DSL.

## Android Studio-да ашу жолы

1. Android Studio-ны ашыңыз (Windows).
2. **File → Open** арқылы осы репозиторийдегі `TravelKZ` қалтасын таңдаңыз.
3. Gradle Sync аяқталғанша күтіңіз.
4. JDK 17 орнатылғанын тексеріңіз: **Settings → Build → Gradle → Gradle JDK**.

## Жобаны іске қосу жолы

Эмулятор немесе телефонды қосып, `app` конфигурациясын Run етіңіз.

Егер Android Studio **Default Activity not found** деп шықса:

1. **File → Sync Project with Gradle Files**
2. **Run → Edit Configurations → app**
3. Launch өрісін **Specified Activity** етіп қойыңыз
4. Activity: `com.example.travelkz.MainActivity`
5. Apply → Run

Эмуляторда ескі **ADOPTME** белгішесі көрінсе, ол алдыңғы жоба. TravelKZ сәтті орнатылған соң **TravelKZ** белгішесі шығады.

Терминалдан:

```bat
cd TravelKZ
gradlew.bat assembleDebug
```

macOS / Linux:

```bash
cd TravelKZ
./gradlew assembleDebug
```

APK файлы:

`TravelKZ/app/build/outputs/apk/debug/app-debug.apk`

Unit тесттер:

```bash
./gradlew testDebugUnitTest
```

Firebase немесе Google Maps бапталмаса да қосымша **Demo Mode** режимінде жергілікті мәліметтермен ашылады.

## Demo аккаунт

- Email: `demo@travelkz.kz`
- Password: `123456`

## Firebase қосу жолы

1. [Firebase Console](https://console.firebase.google.com/) ішінде Android қосымшасын құрыңыз (`com.example.travelkz`).
2. Authentication (Email/Password), Firestore және Storage-ты қосыңыз.
3. `google-services.json` файлын жүктеп, мына жерге қойыңыз:

`TravelKZ/app/google-services.json`

4. Gradle Sync жасап, қайта жинаңыз.

`google-services.json` жоқ кезде плагин қолданылмайды және қосымша Demo Mode-та жұмыс істейді.

Үлгі файл: `TravelKZ/app/google-services.json.example`

## Google Maps API кілтін қосу жолы

1. Google Cloud Console-да Maps SDK for Android кілтін алыңыз.
2. `TravelKZ/local.properties` файлына қосыңыз:

```
sdk.dir=C\:\\Users\\<USER>\\AppData\\Local\\Android\\Sdk
MAPS_API_KEY=YOUR_ANDROID_MAPS_KEY
```

3. Кілт жоқ болса Map экранында Demo карта — орындар тізімі мен координаттар көрсетіледі, қосымша жабылмайды.

## Жоба құрылымы

```
com.example.travelkz
- data
  - local
  - remote
  - model
  - repository
  - demo
- domain
  - model
  - repository
  - usecase
- ui
  - components
  - navigation
  - theme
  - screens
- viewmodel
- utils
```

## Негізгі функциялар

- Splash, onboarding, кіру / тіркелу / құпиясөзді қалпына келтіру
- Басты бет, турлар, іздеу, сүзгілер, list/grid
- Турдың толық ақпараты, галерея, бағдарлама
- Demo төлеммен бронь, бронь статустары, менің броньдарым
- Таңдаулылар (Room)
- Карта және Google Maps-қа маршрут
- Чат (demo автожауаптар)
- Пікірлер (тек аяқталған броньнан кейін)
- Профиль, баптаулар, light/dark theme
- Қазақ / орыс / ағылшын тілдері (string resources: `values/`, `values-kk/`, `values-ru/`, `values-en/`)
