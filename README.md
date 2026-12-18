# UI Test Automation — Web & Android

Проект автоматизированного функционального тестирования
веб-приложения Books to Scrape и Android-приложения Wikipedia.

## Технологический стек

- Java 17
- Maven
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Appium Java Client 9.3.0
- WebDriverManager 5.9.2
- Appium Server 4.1.0
- UiAutomator2 10.8.7
- Page Object Model
- GitHub Actions

## Тестовое покрытие

### Web — Books to Scrape

https://books.toscrape.com/

| ID | Сценарий |
|---|---|
| WEB-01 | Проверка главной страницы |
| WEB-02 | Навигация по категориям |
| WEB-03 | Проверка карточки книги |
| WEB-04 | Переход на следующую страницу |
| WEB-05 | Возврат на предыдущую страницу |
| WEB-06 | Проверка корректности цен |

Категории параметризованы через DataProvider:
Travel, Mystery, Science.

Итого: 6 сценариев, 8 тестовых запусков.

### Mobile — Wikipedia

| ID | Сценарий |
|---|---|
| MOB-01 | Проверка главного экрана |
| MOB-02 | Поиск статьи по названию |
| MOB-03 | Открытие статьи и проверка названия вкладки |

Тестовые данные: Alan Turing, Albert Einstein.

При проверке открытой статьи проверяются отображение
WebView и фактическое название статьи в интерфейсе вкладок.

Итого: 3 сценария, 5 тестовых запусков.

## Структура проекта

```text
ui-test-automation/
├── .github/workflows/
│   └── web.yml
├── src/test/
│   ├── java/
│   │   ├── pages/web/
│   │   ├── pages/mobile/
│   │   ├── tests/web/
│   │   ├── tests/mobile/
│   │   └── utils/
│   └── resources/
│       ├── config.properties
│       ├── testng-web.xml
│       ├── testng-mobile.xml
│       └── testng-all.xml
├── apk/
├── pom.xml
├── .gitignore
└── README.md
```

Используется архитектура Page Object Model.
Локаторы и действия отделены от тестовых проверок.
Применяются явные ожидания WebDriverWait и DataProvider.

При падении тестов сохраняются скриншоты и XML/HTML
структура интерфейса, если сессия драйвера доступна.

## Требуемое окружение

- JDK 17
- Maven
- Google Chrome
- Node.js и npm
- Android Studio
- Android SDK
- Android Emulator
- Appium Server
- UiAutomator2

## Запуск веб-тестов

Установите Java, Maven и Google Chrome.

```bash
mvn clean test -Pweb
```

Запуск без открытия браузера:

```bash
mvn clean test -Pweb -Dweb.headless=true
```

## Подготовка мобильного окружения

Установите Android Studio и Android SDK.
Создайте виртуальное устройство Pixel 7:

- Android 15
- API 35
- ARM64
- English (US)

Настройте переменные окружения на macOS:

```bash
export ANDROID_HOME="$HOME/Library/Android/sdk"
export PATH="$ANDROID_HOME/platform-tools:$ANDROID_HOME/emulator:$PATH"
```

Установите Appium и драйвер:

```bash
npm install -g appium@4.1.0
appium driver install uiautomator2@10.8.7
appium driver doctor uiautomator2
```

Запустите эмулятор и проверьте подключение:

```bash
adb devices
```

## Установка Wikipedia

Скачайте официальный APK Wikimedia:

```bash
mkdir -p apk
curl -fL "https://releases.wikimedia.org/mobile/android/wikipedia/stable/wikipedia-50625-r-2026-12-14.apk" -o apk/wikipedia.apk
adb -s emulator-5554 install -r apk/wikipedia.apk
```

Один раз запустите приложение вручную, завершите
приветствие и пропустите необязательную персонализацию.
Убедитесь, что выбран английский язык.

Мобильные тесты используют noReset=true,
forceAppLaunch=true и shouldTerminateApp=true.
Приложение перезапускается между тестовыми сессиями
без удаления первоначальных настроек.

Используйте отдельный тестовый эмулятор.
Перед запуском закройте лишние вкладки Wikipedia.

## Запуск мобильных тестов

В отдельном терминале запустите Appium:

```bash
appium --address 127.0.0.1 --port 4723
```

В терминале проекта:

```bash
mvn clean test -Pmobile -Dmobile.udid=emulator-5554 -Dmobile.timeout=60
```

## Запуск всех тестов

При работающем эмуляторе и Appium Server:

```bash
mvn clean test -Dmobile.udid=emulator-5554 -Dmobile.timeout=60
```

Настройки проекта находятся в
src/test/resources/config.properties.

## Результаты тестирования

Фактический итоговый запуск: 18 декабря 2026 года, 13:23.

| Набор | Пройдено | Ошибки | Пропущено |
|---|---:|---:|---:|
| Web | 8 | 0 | 0 |
| Mobile | 5 | 0 | 0 |
| Всего | 13 | 0 | 0 |

Результат итогового прогона:

```text
Tests run: 13, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
Total time: 01:58 min
```

Успешность: 100%.

Проверенное окружение:

- macOS ARM64, MacBook M1
- Java 17.0.17
- Google Chrome
- Node.js 26.15.0
- npm 11.21.3
- Appium 4.1.0
- UiAutomator2 10.8.7
- Android Emulator Pixel 7, Android 15, API 35
- Wikipedia, сборка 50625-r от 14.12.2026

## Отчёты

Результаты Maven и TestNG сохраняются в:

```text
target/surefire-reports/
target/failure-artifacts/
```

## CI/CD

Файл .github/workflows/web.yml содержит конфигурацию
GitHub Actions для автоматического запуска веб-тестов
на Ubuntu при push и pull request.

Мобильные тесты выполняются локально на Android-эмуляторе.

Итоговый результат 13/13 получен локально.
Статус GitHub Actions проверяется отдельно после публикации.
