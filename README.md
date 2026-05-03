# BulgarianHeritageGuide

Мобилно приложение за Android за културно-историческото наследство на България. Представя 100 национални туристически обекта с описания, снимки, категории, четене на глас и личен дневник на посетените места.

Достъпно в Google Play: [`com.bulgarianheritageguide`](https://play.google.com/store/apps/details?id=com.bulgarianheritageguide)

## Технологии

- Kotlin, Android (`minSdk` 24, `targetSdk` 35)
- MVVM архитектура с `StateFlow` / `Flow`
- Room (SQLite) за локална база
- Material Components, ViewBinding
- Glide за изображения
- TextToSpeech за четене на глас

## Сглобяване

```bash
./gradlew :app:assembleDebug      # debug APK
./gradlew :app:bundleRelease      # release AAB за Google Play
```

За release сглобяване с истински подпис копирай `keystore.properties.example` като `keystore.properties` в корена на проекта и попълни данните.
