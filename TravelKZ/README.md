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
2. **File → Open** арқылы осы репозиторийдегі `TravelKZ` қалтасын таңдаңыз (репозиторий түбірі емес).
3. **Settings → Build, Execution, Deployment → Build Tools → Gradle**
   - **Gradle JDK:** `jbr-17` немесе JDK 17 (embedded JDK 21 емес).
4. **File → Sync Project with Gradle Files**
5. Егер `build.gradle.kts` ішінде `plugins` / `id(...)` қызыл болып, Problems терезесінде `kotlin-script-runtime` немесе `KJvmCompiledScriptNio` шықса:
   - **File → Invalidate Caches… → Invalidate and Restart**
   - Қайта ашылған соң **Sync Project with Gradle Files**
6. Gradle wrapper **8.4**, AGP **8.3.0**, Kotlin **1.9.24** (Android Studio Iguana / AGP 8.3.0 дейін). Sync Gradle 8.4 жүктегенше күтіңіз.
7. Studio AGP-ны 8.8-ге көтеруді ұсынса — **Don't remind me again** / **Cancel**. Бұл Studio үшін максимум **8.3.0**.

Эмуляторда қосымша жұмыс істеп тұрса да, IDE highlight қатесі APK-ны бұзбайды. Sync сәтті болған соң `id("…")` жасыл болады.

## Жобаны іске қосу жолы

Эмулятор немесе телефонды қосып, `app` конфигурациясын Run етіңіз.

Егер Android Studio **Default Activity not found** деп шықса, тест файлын емес, қосымшаны іске қосыңыз:

1. **Git → Pull**
2. **File → Sync Project with Gradle Files**
3. **Build → Clean Project**, сосын **Build → Rebuild Project**
4. Жоғарыдағы іске қосу тізімінен **TravelKZ** немесе **app** таңдаңыз (TourFilterTest емес)
5. **Run → Edit Configurations**
6. Launch: **Specified Activity**
7. Activity: `com.example.travelkz.LaunchActivity`
8. **Do not launch Activity** қосулы болмасын
9. Apply → Pixel эмуляторын таңдап **Run**

Эмулятордағы **ADOPTME** — ескі қосымша. TravelKZ орнатылған соң **TravelKZ** белгішесі шығады.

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

Firebase немесе Google Maps бапталмаса да қосымша жабылмайды: каталог жергілікті seed деректерімен ашылады. Қоғамдық demo аккаунт жоқ — тіркеліп кіріңіз.

## Әкімші аккаунты

Firebase жоқ кезде әкімші жергілікті сақталады (өнімдік demo пайдаланушы емес):

- Email: `admin@travelkz.kz`
- Password: `TkzAdm#2027!Kz`

Әкімші панелінен тур қосуға (фото, аймақ, санат, баға, 2027 жылға дейінгі күндер) және клиент чаттарына жауап беруге болады.

## Firebase қосу жолы

1. [Firebase Console](https://console.firebase.google.com/) ішінде Android қосымшасын құрыңыз (`com.example.travelkz`).
2. Authentication (Email/Password), Firestore және Storage-ты қосыңыз.
3. `google-services.json` файлын жүктеп, мына жерге қойыңыз:

`TravelKZ/app/google-services.json`

4. Gradle Sync жасап, қайта жинаңыз.

`google-services.json` жоқ кезде плагин қолданылмайды; кіру мен каталог жергілікті жұмыс істейді.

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
- Demo төлеммен бронь (нақты ақша жоқ), күндер 2027 жылдың соңына дейін
- Таңдаулылар (Room)
- Карта және Google Maps-қа маршрут
- Чат (клиент автожауаптары; әкімші менеджер ретінде жауап береді)
- Пікірлер, галереядан фото қосу
- Әкімші панелі: тур қосу, барлық чаттар
- Профиль, баптаулар, light/dark theme
- Қазақ / орыс / ағылшын тілдері (string resources: `values/`, `values-kk/`, `values-ru/`, `values-en/`)
