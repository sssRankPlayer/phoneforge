# PhoneForge

PhoneForge — Android-приложение для кастомизации телефона **без root** в стиле Material You.

## Возможности

- Динамические цвета Material You из системных обоев
- Светлая, тёмная и системная темы
- Цветовые палитры: Material You, Океан, Закат, Лес, Кибер
- Профили тем: «Минимализм», «Пастель», «Неон», «Тёмный гейминг»
- Выбор обоев из галереи
- Икон-паки и системные значки
- Быстрые переключатели: фонарик, звук, Wi-Fi, Bluetooth, Не беспокоить
- Экспорт и импорт темы в JSON
- Полностью No-Root

## Запуск в Android Studio

1. Открой Android Studio.
2. Выбери **File → Open**.
3. Открой папку `phoneforge`.
4. Дождись завершения Gradle Sync.
5. Нажми **Run ‘app’**.

Если Android Studio предложит установить Gradle Wrapper, согласись — проект использует Gradle 8.9.

## Сборка APK

```bash
gradle assembleDebug
```

APK появится в:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Автоматические релизы

```bash
git tag v1.0.0
git push origin v1.0.0
```

GitHub Actions соберёт APK и создаст Release с файлом `PhoneForge.apk`.

## Безопасность

PhoneForge работает только через публичные Android API. Приложение не получает root-доступ и не изменяет системные файлы.
