# Diplom_1
## Юнит-тесты для Stellar Burgers
Проект содержит автотесты для методов класса Burger.
### Описание проекта
- Тестируются методы класса Burger.
- Используемые технологии:
    - Java 11
    - Maven 4.0.0
    - Junit 4.13.2
    - Mockito 5.19.0
    - Jacoco 0.8.13
- Структура проекта:
    - ```src/test/java/praktikum``` - пакеты с тестами
    - ```src/main/java/praktikum``` - вспомогательные пакеты для тестов с классом Burger и его базовыми методами
    - ```pom.xml``` - зависимости, настройки запуска тестов
    - ```target/site/jacoco``` - отчет Jacoco
### Запуск тестов
Для запуска всех тестов:
```
mvn clean test
```
Для просмотра отчета о результатах в Jacoco:
```
mvn verify
```
Затем в папке target/site/jacoco/ смотри файл index.html