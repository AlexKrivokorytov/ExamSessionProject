# Учёт экзаменационной сессии

Настольное приложение на Java (Swing): группы, студенты, предметы, оценки и список должников.

- слои `model` / `repository` / `service` / `ui`;
- проверка вводимых данных и собственное исключение `UniException`;
- сохранение данных сериализацией и фоновое автосохранение (`ScheduledExecutorService`);
- настройки в `config.properties`.

```bash
javac -encoding utf-8 -d out $(find src -name '*.java')
java -cp out Main
```
