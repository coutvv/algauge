package interview.review;

import jakarta.annotation.Nullable;
import org.apache.log4j.Logger;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExternalServiceMockController {

    private static final Logger logger = Logger.getLogger(ExternalServiceMockController.class);
    private final RemoteQueue someKindOfQueue;

    public ExternalServiceMockController(RemoteQueue someKindOfQueue) {
        this.someKindOfQueue = someKindOfQueue;
    }

    @GetMapping("/recieve")
    public ResponseEntity<String> receiveMessage() {
        String message = someKindOfQueue.receiveMessage();
        if (message == null) {
            return ResponseEntity.noContent().build();
        } else {
            logger.debug("return not null message");
            return ResponseEntity.ok(message);
        }
    }

}

interface RemoteQueue {
    @Nullable
    String receiveMessage();
}


/**
 * Предыстория: у нас есть на проде внешний сервис ExternalService из которого мы достаём некие сообщения запросом GET.
 * Интерфейс у него такой GET: http://localhost:8080/recieve
 * А либо строку с 200 OK, либо ничего и 204 No Content
 * Эта штука работает молниеносно, никогда не валится (суперустойчива) и выдерживает высокую нагрузку.
 * <p>
 * Завязка: Нам понадобилось на тестовом окружении создать заглушку на этот сервис.
 * Тестерам, которые его будут использовать удобнее всего класть сообщения на него через кафку.
 * Мы дали джуну написать простое приложение-заглушку этого сервиса с чтением из кафка
 * <p>
 * Проблема: При нагрузочном тестировании всей системы с заглушкой скорость обработки бизнес процессов заметно просела.
 * Команда тестировщиков по логам определила, что узким местом является наша заглушка
 * <p>
 * Задача: Найти причину почему тормозит, предложить решение проблемы.
 * <p>
 * Подсказки:
 * - Кафка находится в другом датацентре и запрос до неё по сети идёт долго
 * - Предпологается, что заглушка не должна валиться (у неё бесконечные ресурсы)
 * - Данные из кафки не супер критичные и если пропадут -- не страшно
 * <p>
 * Решение:
 * - Можно из кафки доставать пачку сообщений (поменять интерфейс RemoteQueue) и кэшировать тут (обязательно
 * подумать про thread-safe кэша)
 * - Можно создать отдельную джобу которая будет периодически кэшировать пачку сообщений из кафки
 */