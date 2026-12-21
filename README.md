# Основные тестовые классы

**AgileTest** - тест-кейс создания новой карточки Agile

**BaseTest** - абстрактный тест, сделанный, чтобы выделить формирование и очистку тестовой среды (создание и отключение драйвера для реализации параллельного выполнения)

**DashboardTest** - тест-кей создания нового dashboard

**IssueTest** - тест-кейсы, связанные с задачами - создание и редактирование

**LoginTest** - тест-кейсы успешной и неудачной авторизации

Суммарно 5 тест-кейсов

# Основные компоненты

## Pages
(ru.vydrin.work.youtrack.pages.)**AgilePage** - POM Agile Boards

(ru.vydrin.work.youtrack.pages.)**BasePage** - абстрактная страница YouTrack, содержащая боковое меню 

(ru.vydrin.work.youtrack.pages.)**DashboardPage** - POM страницы dashboard-ов, стартовая страница при включении гостевого входа

(ru.vydrin.work.youtrack.pages.)**IssuesPage** - POM страницы Issue

## Component

### Common

(ru.vydrin.work.youtrack.components.common.)**LoginDialog** - диалог авторизации, включающий в себя поля ввода логина и пароля, кнопку авторизации и сообщение об ошибке

(ru.vydrin.work.youtrack.components.common.)**SideMenu** - POM бокового меню, для 5 тест-кейсов пришлось реализовать только 3 кнопки - login и issue + динамически определяемая кнопка пользователя (UserMenu)

(ru.vydrin.work.youtrack.components.common.)**UserMenu** - используется только для проверки авторизации через наличие кнопки logout

### Dashboard

(ru.vydrin.work.youtrack.components.dashboard.)**NewDashboardDialog** - диалог создания dashboard

(ru.vydrin.work.youtrack.components.dashboard.)**DashboardOptionsMenu** - выпадающие меню с действиями над Dashboard

(ru.vydrin.work.youtrack.components.dashboard.)**DeleteDashboardDialog** - диалог при удалении dashboard

### Issue
(ru.vydrin.work.youtrack.components.issue.)**CreateIssue** - POM меню создания задачи

(ru.vydrin.work.youtrack.components.common.)**IssueDetails** - POM всплывающего окна с подробным описанием задачи, поскольку есть 2 варианта появления (после создания задачи) и при нажатии на задачу в таблице, используется фабричные методы, которые определяют создание в этих условиях (в зависимости от причины создания - разный локатор контейнера)

(ru.vydrin.work.youtrack.components.common.)**IssueStateMenu** - POM меню, появляющегося при нажатии на State для изменения

# Утилитарные (Дополнительные) компоненты

## Api

(ru.vydrin.work.youtrack.api.)**TestIssue** - DTO тестовой задачи для создания через API в тестах с редактурой задач

(ru.vydrin.work.youtrack.util.api.)**YouTrackApiClient** - маленький ApiClient для создания и удаления задачи перед редактированием в рамках теста. Признаю, тут докручивал реализацию с нейронкой, так как никогда раньше не реализовал ApiClient без Spring

## Util

(ru.vydrin.work.youtrack.util.)**PropertiesManager** - утилитарный класс для получения данных из файлов properties, в данном случае только файл test.properties

## Extension

(ru.vydrin.work.youtrack.extensions.)**ScreenshotOnFailureExtension** - класс для реализации требования о скриншоте в случае ошибки

# Дополнительные тесты

(ru.vydrin.work.youtrack.tests.api.)**YouTrackApiClientTest** - дополнительный тест для проверки корректности работы API-клиента

(ru.vydrin.work.youtrack.tests.screenshot.)**ScreenshotTest** - дополнительный тест для проверки корректности работы расширения по созданию скриншотов

# Ресурсы

incorrect-login-data.csv - некорректные данные для теста авторизации. Не придумал, где ещё можно воткнуть параметризованные тесты, разве что корректной авторизации - могу сделать, но было лень делать аккаунты для проверки

junit-platform.properties - файл со свойствами для распараллеливания выполнения тестов (взят полностью из учебных материалов)

test.properties - значения вроде token или url, которые мне показалось удобнее сохранить в файл (особенно token.) В обычных обстоятельствах я бы исключил этот файл из отслеживания в репозитории, оставив шаблон, но так как это учебная задача - оставил