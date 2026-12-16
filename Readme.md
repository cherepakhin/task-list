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
Открыть в браузере: [http://127.0.0.1:8080/tasks](http://127.0.0.1:8080/tasks)

**Запуск на другом порту** — через `SERVER_PORT`:

```bash
export JAVA_HOME=/usr/lib/jvm/java-11-openjdk
export DB_USER=vasi
export DB_PASSWORD=pass
export DB_HOST=v
export DB_PORT=5432
export DB_NAME=taskdb
export SERVER_PORT=9090 
java -jar target/laravel-intermediate-task-list-0.0.1.jar
```

Открыть в браузере: [http://127.0.0.1:9090/tasks](http://127.0.0.1:9090/tasks)

**Запуск на другом хосте** — `SERVER_ADDRESS` + `SERVER_PORT`:

```bash
SERVER_ADDRESS=0.0.0.0 SERVER_PORT=9090 java -jar target/laravel-intermediate-task-list-0.0.1.jar
```

`SERVER_ADDRESS=0.0.0.0` — слушать все сетевые интерфейсы; `SERVER_ADDRESS=192.168.1.10` — привязаться к конкретному интерфейсу.

**Запуск на другом базовом пути** — `SERVER_SERVLET_CONTEXT_PATH`:

```bash
SERVER_ADDRESS=0.0.0.0 SERVER_PORT=9090 SERVER_SERVLET_CONTEXT_PATH=/tasklist java -jar target/laravel-intermediate-task-list-0.0.1.jar
```

Все эндпоинты станут доступны по пути `/tasklist/...`: `/tasklist/login`, `/tasklist/tasks`, `/tasklist/validation`.

User/pass для входа в приложение: `user/pass`.

[http://vasi-note:9090](http://vasi-note:9090)

