## Проверка связки OpenCode + GigaCode

Был взят сырой проект и сделан code review с помощью OpenCode.

Java 11.

Результаты смотреть в истории коммитов и в файле [protocol.txt](protocol.txt).

### Скриншоты приложения

**Логин**
![Логин](doc/screen1.png)

**Welcome-страница**
![Welcome](doc/screen2.png)

**Список задач**
![Tasks](doc/screen3.png)

### Сборка fat JAR для сервера

Проект использует `spring-boot-maven-plugin`, который при `mvn package` собирает **fat JAR** (self-contained executable archive со всеми зависимостями).

```bash
# Сборка
mvn package -DskipTests

# Запуск
java -jar target/laravel-intermediate-task-list-0.0.1-SNAPSHOT.jar
```
