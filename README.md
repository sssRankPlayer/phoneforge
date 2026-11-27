# PhoneForge

PhoneForge — Android-приложение для кастомизации телефона **без root** в стиле **Material You / Material 3**.

## Возможности

- Динамические цвета Material You из системных обоев
- Светлая, тёмная и системная темы
- Выбор акцентного цвета и стиля оформления
- Профили тем: минимализм, пастель, неон, тёмный гейминг
- Выбор обоев из галереи
- Быстрые виджеты и настройки рабочего стола
- Экспорт и импорт пользовательских тем в JSON
- Поддержка Android 8+; полный Material You на Android 12+

## Технологии

- Kotlin
- Jetpack Compose
- Material 3
- ViewModel + StateFlow
- DataStore
- Coil

## Сборка

```bash
./gradlew assembleDebug
```

Открой проект в Android Studio и запусти на устройстве или эмуляторе.

## Структура

```text
app/src/main/java/com/phoneforge/
├── MainActivity.kt
├── ui/
│   ├── theme/
│   └── screens/
├── data/
└── util/
```

## Лицензия

MIT
