# ReBuild KZ

Қазақстандағы құрылыс материалдарын қайта пайдалануға арналған Android қосымшасы (Kotlin, Jetpack Compose, Material 3, Room, MVVM). Firebase жоқ.

TravelKZ / ADOPTME жобаларына тәуелді емес. Репозиторийде басқа жобалар болса, осы қосымша **`ReBuildKZ/`** қалтасында тұрады.

## Android Studio-да ашу және іске қосу

1. Android Studio-да **File → Open** арқылы **`ReBuildKZ/`** қалтасын ашыңыз (репозиторий түбірін емес).
2. JDK **17**, AGP **8.3.0**, Gradle **8.4**, minSdk **24**, compileSdk **35**.
3. Sync аяқталған соң **Run** (жасыл үшбұрыш) немесе төмендегі Gradle тапсырмалары.
4. Sync қатесі болса: **File → Invalidate Caches → Invalidate and Restart**.

```bash
cd ReBuildKZ
./gradlew testDebugUnitTest
./gradlew assembleDebug
```

## Демо аккаунттар

| Рөл | Пошта | Құпиясөз |
| --- | --- | --- |
| ADMIN | `admin@rebuild.kz` | `admin123` |
| USER | `user@rebuild.kz` | `user123` |
| USER (сатушы) | `seller@rebuild.kz` | `seller123` |
| USER (бұғатталған) | `blocked@rebuild.kz` | `blocked123` |

Әкімші кіргенде **Әкімші панелі** ашылады. Қарапайым пайдаланушы әкімші экрандарына кіре алмайды.

## Негізгі мүмкіндіктер

- **Пайдаланушы:** Splash, онбординг, тіркелу/кіру, басты бет, санаттар, іздеу және сүзгілер (қала, баға, санат, күй, сатылады/тегін), хабарлама мәліметі, қосу (көп фото, саны+өлшем), өз хабарламаларын өңдеу/жою, таңдаулы, демо чат, профиль, менің хабарламаларым, шағым.
- **Әкімші:** статистика, пайдаланушыларды бұғаттау, барлық хабарлама, мақұлдау/қабылдамау, жою, санат/қала CRUD, шағымдар, әкімші қосу, рөл ауыстыру, әрекет журналы.
- Жаңа хабарлама **PENDING**, содан кейін **APPROVED** (басты бет) немесе **REJECTED** (себебі көрсетіледі). Мәртебелер: PENDING, APPROVED, REJECTED, SOLD, ARCHIVED. Тегін баға = 0. Бұғатталған пайдаланушы жаза/чаттай алмайды.
- Төменгі мәзір: Басты бет, Іздеу, Қосу, Таңдаулы, Профиль. Карточкаларда Тегін / Сатылады / Күтуде белгілері.

## APK жолы

Debug APK жиналғаннан кейін:

- `ReBuildKZ/app/build/outputs/apk/debug/app-debug.apk`
- Көшірме: `ReBuildKZ/outputs/rebuildkz-debug.apk`

applicationId: `com.example.rebuildkz.debug` (debug suffix).
