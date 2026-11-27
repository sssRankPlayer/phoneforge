# PhoneForge

PhoneForge — Android-приложение для кастомизации телефона **без root** в стиле Material You.

## Возможности

- Динамические цвета Material You из системных обоев
- Светлая, тёмная и системная темы
- Выбор акцентного цвета и стиля оформления
- Профили тем: «Минимализм», «Пастель», «Неон», «Тёмный гейминг»
- Выбор обоев из галереи
- Экспорт и импорт темы в JSON
- Полностью No-Root: приложение не требует root-прав и не изменяет системные разделы

## Требования

- Android 8.0+
- Для динамических цветов Material You рекомендуется Android 12+
- Android Studio Ladybug или новее

## Сборка

```bash
./gradlew assembleDebug
```

APK будет создан в:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Архитектура

- Kotlin
- Jetpack Compose
- Material 3 / Material You
- MVVM
- DataStore для настроек
- Coil для изображений
- kotlinx.serialization для экспорта и импорта тем

## Безопасность

PhoneForge работает только через публичные Android API и настройки устройства. Приложение не получает root-доступ, не модифицирует системные файлы и не отключает защиту Android.
