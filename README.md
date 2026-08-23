## Подготовка

Для Яндекс.Браузера скачайте yandexdriver
   под свою версию браузера и положите в папку `drivers` в корне проекта:
   `drivers/yandexdriver`

## Запуск

Один прогон — один браузер:


mvn test -Dbrowser=chrome

mvn test -Dbrowser=yandex


Без параметра тесты запускаются в Chrome.
