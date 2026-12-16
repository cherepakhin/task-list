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

---

### Скриншоты приложения для мобилы

![login](doc/screen1_mobile.png)

![tasklist](doc/screen2_tasklist.png)

## Развёртывание на Apache2

Приложение размещается по базовому пути `/tasklist`.

### 1. Сборка fat JAR

```bash
mvn package -DskipTests
```

На выходе: `target/task_list-0.0.1.jar`

### 2. Запуск приложения

Создать сервис-файл `/etc/systemd/system/tasklist.service`:

```ini
[Unit]
Description=Task List Application
After=network.target

[Service]
User=vasi
Group=vasi
ExecStart=/usr/bin/java \
    -Dserver.servlet.context-path=/tasklist \
    -Dserver.port=8080 \
    -DDB_HOST=v \
    -DDB_PORT=5432 \
    -DDB_NAME=taskdb \
    -DDB_USER=vasi \
    -DDB_PASSWORD=pass \
    -jar /home/vasi/prog/java/spring_mvc/task-list/target/task_list-0.0.1.jar
SuccessRestartExitStatus=1
Type=simple
Restart=on-failure

[Install]
WantedBy=multi-user.target
```

Включить и запустить:

```bash
sudo systemctl daemon-reload
sudo systemctl enable tasklist
sudo systemctl start tasklist
```

Проверить статус:

```bash
sudo systemctl status tasklist
```

Открыть в браузере: [http://localhost:9090/login](http://localhost:9090/login)
### 3. Настройка Apache2

Установить модули проксирования:

```bash
sudo a2enmod proxy proxy_http
```

Создать конфигурацию виртуального хоста `/etc/apache2/sites-available/tasklist.conf`:

```apache
<VirtualHost *:80>
    ServerName your-domain.example.com

    ProxyPreserveHost On
    ProxyPass /tasklist http://127.0.0.1:8080/tasklist
    ProxyPassReverse /tasklist http://127.0.0.1:8080/tasklist

    ErrorLog ${APACHE_LOG_DIR}/tasklist-error.log
    CustomLog ${APACHE_LOG_DIR}/tasklist-access.log combined
</VirtualHost>
```

Включить и перезапустить:

```bash
sudo a2ensite tasklist
sudo systemctl reload apache2
```

Приложение будет доступно по адресу: `http://your-domain.example.com/tasklist`

### Переменные окружения

| Переменная | По умолчанию | Описание |
|---|---|---|
| `DB_HOST` | localhost | Адрес PostgreSQL |
| `DB_PORT` | 5432 | Порт PostgreSQL |
| `DB_NAME` | taskdb | Имя базы данных |
| `DB_USER` | vasi | Имя пользователя БД |
| `DB_PASSWORD` | pass | Пароль БД |

Credentials для входа в приложение: `user/pass`.
