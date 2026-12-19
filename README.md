# Wikipedia UI Tests

Учебный проект автоматизированного тестирования сайта Wikipedia и Android-приложения Wikipedia.

## Стек

- Java 17+ (проект компилируется с release 17)
- Maven 3.9+
- Selenium WebDriver 4.44.0, Chrome, Selenium Manager
- Appium Server 3, UiAutomator2, Appium Java Client 10.1.1
- TestNG 7.11.0
- Page Object Model, GitHub Actions для веб-тестов

## Покрытие

### Веб (5 методов, 6 запусков)

| Тест | Ожидаемый результат |
|---|---|
| portalElementsAreVisible | На портале есть поисковая строка и ссылка на английскую Wikipedia |
| englishNavigation | Переход по ссылке ведёт на en.wikipedia.org, страница содержит контент |
| spanishNavigation | Переход по ссылке ведёт на es.wikipedia.org, страница содержит контент |
| articleSearch | Поиск Earth и Moon открывает статью с соответствующим заголовком и содержимым |
| internalArticleNavigation | Переход из статьи Moon по ссылке Earth открывает правильную статью |

### Android (4 метода, 5 запусков)

| Тест | Ожидаемый результат |
|---|---|
| homeScreen | На главном экране видны Home, Saved, Search |
| searchArticle | По запросам Earth и Moon отображаются результаты с точными названиями |
| openArticle | Нажатие на результат Earth открывает статью с заголовком Earth и WebView |
| replaceSearchQuery | После замены Earth на Moon отображается соответствующий результат |

## Структура

```text
src/test/java/key/project/
  config/            # Чтение настроек
  driver/            # ChromeDriver и AndroidDriver
  pages/web/         # Page Objects для веба
  pages/mobile/      # Page Objects для Android
  tests/web/         # Selenium + TestNG
  tests/mobile/      # Appium + TestNG
  utils/             # Артефакты диагностик
src/test/resources/config.properties
.github/workflows/web-tests.yml
pom.xml
```

## Веб-тесты

1. Установить JDK 17+ и Maven, проверить `java -version` и `mvn -version`.
2. Установить Google Chrome. Selenium Manager автоматически подбирает драйвер; нужен доступ в интернет.
3. Открыть терминал в корне проекта:

```powershell
mvn -Pweb clean test
```

Для запуска без графического окна:

```powershell
mvn -Pweb -Dweb.headless=true test
```

## Android-тесты (Windows)

1. Установить Android Studio, Android SDK Platform-Tools и Android Emulator.
2. Создать и запустить AVD (например, Medium_Phone_API_36.1 с Android 16).
3. Установить Node.js и npm. Настроить пути в PowerShell. Пример для локальных путей; при другом расположении заменить значения:

```powershell
$env:ANDROID_HOME = "D:\SDK"
$env:JAVA_HOME = "E:\Program Files\Eclipse Adoptium\jdk-25.0.1.8-hotspot"
$env:Path += ";$env:ANDROID_HOME\platform-tools;$env:ANDROID_HOME\emulator;$env:JAVA_HOME\bin"
java -version
adb devices
npm install -g appium
appium driver install uiautomator2
appium driver doctor uiautomator2
```

4. Скачать стабильный APK с официального сайта Wikimedia:
   https://releases.wikimedia.org/mobile/android/wikipedia/stable/

```powershell
adb install "E:\Downloads\wikipedia.apk"
adb shell monkey -p org.wikipedia 1
adb shell cmd package resolve-activity --brief org.wikipedia
```

5. Один раз пройти первоначальную настройку Wikipedia, оставить английский язык интерфейса/поиска и перейти на Home. Тесты сохраняют состояние приложения (noReset=true); не очищать данные между запусками.
6. В отдельном окне PowerShell с настроенными ANDROID_HOME и JAVA_HOME запустить Appium:

```powershell
appium --address 127.0.0.1 --port 4723
```

7. В другом терминале из корня Maven-проекта запустить тесты:

```powershell
mvn -Pmobile clean test
```

Если ADB показывает другой идентификатор устройства:

```powershell
mvn -Pmobile "-Dmobile.udid=emulator-5556" test
```

Все параметры приложения, адрес сервера и тайм-ауты находятся в src/test/resources/config.properties. Системные свойства -D имеют приоритет.

## Все тесты

При работающем Appium, подключенном эмуляторе и установленном Chrome:

```powershell
mvn clean test
```

Отчёты TestNG / Maven Surefire: `target/surefire-reports/`.
При упавшем тесте сохраняются скриншот и исходное представление UI в `target/failure-artifacts/` (если сессия драйвера доступна).

GitHub Actions выполняет веб-тесты на push и pull request в headless-режиме. Android-тесты запускаются локально на эмуляторе.
