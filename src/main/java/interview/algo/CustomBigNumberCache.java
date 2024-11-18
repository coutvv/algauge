package interview.algo;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * Предыстория: на клиентской стороне часто вызываются вычисления
 * по одним и тем же данным (в данном случае int[] -- большие числа в десятиричной системе счисления)
 * и чтобы ускорить эти вычисления, Junior-разработчик написал вот такой класс для кэширования данных
 * </p>
 * На этапе тестирования выявились следующие проблемы:
 * - ускорения одного и того же запроса не произошло 
 * - приложение раздувало хип со временем и падало с OutOfMemoryError
 *
 * @param <T>
 */
public class CustomBigNumberCache<T> {
    private final Map<int[], T> bigNumberToText = new ConcurrentHashMap<>();
    private final Function<int[], T> computator;

    public CustomBigNumberCache(Function<int[], T> computator) {
        this.computator = computator;
    }

    public T getCache(int[] key) {
        var result = bigNumberToText.get(key);
        if (result == null) {
            result = computator.apply(key);
            bigNumberToText.put(key, result);
        }
        return result;
    }
}

@RestController("massive-number/text/calculator")
class MassiveNumbersTextCalculator {
    private final CustomBigNumberCache<String> cache;

    MassiveNumbersTextCalculator() {
        this.cache = new CustomBigNumberCache<>(this::computeText);
    }

    @PostMapping("/calculate")
    public String calculate(@RequestBody int[] id) {
        return cache.getCache(id);
    }

    private String computeText(int[] id) {
        StringBuilder result = new StringBuilder();
        // ...
        // some difficult logic about computing result
        return result.toString();
    }
}
