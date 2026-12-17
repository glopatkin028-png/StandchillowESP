# Standchillow Offline ESP Demo

Это самостоятельный демонстрационный Android-проект с искусственной сценой и переключателями Box ESP / Name ESP / Line ESP.

ВАЖНО:
- Приложение не подключается к Standchillow и не читает/изменяет память игры.
- Позиции трёх ботов нарисованы внутри тестовой сцены.
- Это исходный проект, не готовый APK.

## Сборка
Откройте папку проекта в Android Studio и дождитесь синхронизации Gradle.
Затем выберите Build -> Build APK(s). APK появится в `app/build/outputs/apk/debug/`.

## Подтверждённые строки из предоставленных метаданных
В `global-metadata.dat` обнаружены строки:
- `BotAimComponent`
- `BotMovementComponent`
- `BotGameLogic`
- `BotPlayerBotPositionCheckingComponent`
- `BotVisiblityObstructorBotVisionComponent`
- `OfflineModeGameMode`
- `OfflineGameRunner`
- `MainCamera`
- `_wallHackToggle`
- `_wallShotEnabled`

Это названия классов/полей/методов, встречающиеся в метаданных. Они сами по себе не доказывают назначение поля в конкретном игровом режиме и не являются готовыми адресами/оффсетами.

## Технические сведения о загруженных файлах
- `global-metadata.dat`: 22,988,364 bytes; metadata version field = 31.
- `libil2cpp.so`: ELF64, little-endian, machine 183 (AArch64).
- `libunity.so`: ELF64, little-endian, machine 183 (AArch64).

Точные смещения полей и адреса функций этим быстрым осмотром не извлекались.

## Облачная сборка без AndroidIDE (через GitHub Actions)
1. Создайте бесплатный аккаунт GitHub и новый пустой репозиторий.
2. Загрузите содержимое этой папки в репозиторий (не сам ZIP-файл).
3. Откройте вкладку Actions, выберите `Build demo APK` и нажмите `Run workflow`.
4. После завершения сборки откройте запуск workflow и скачайте артефакт `offline-esp-demo-debug-apk`.

Сборка создаёт только демонстрационное приложение с нарисованными тестовыми ботами. Оно не внедряется в игру и не взаимодействует с процессом Standchillow.
