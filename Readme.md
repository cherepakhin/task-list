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
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk
export DB_USER=vasi
export DB_PASSWORD=pass
export DB_HOST=v
export DB_PORT=5432
export DB_NAME=taskdb
java -jar target/laravel-intermediate-task-list-0.0.1-SNAPSHOT.jar
```

**Запуск на другом порту** — через `SERVER_PORT`:

```bash
SERVER_PORT=9090 java -jar target/laravel-intermediate-task-list-0.0.1-SNAPSHOT.jar
```

Открыть в браузере: [http://127.0.0.1:8080/tasks](http://127.0.0.1:8080/tasks)

User/pass для входа в приложение: `user/pass`.

