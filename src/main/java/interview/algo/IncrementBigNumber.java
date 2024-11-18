package interview.algo;

import jakarta.annotation.Nullable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.IntStream;

public class IncrementBigNumber {

    /**
     * @param source - массив с числами от 0 до 9, представляющий собой целое число
     *               например 1234: [1, 2, 3, 4]
     * @return - массив представляющий число на 1 больше оригинал:
     * например для [1, 2, 3, 4] возвращается [1, 2, 3, 5]
     */
    public static int[] increment(int[] source) {
        // TODO: implement it
        throw new IllegalStateException("not implemented");
    }


}

/**
 * Шаги собеседования:
 * 1. реализуйте алгоритм
 * 2. проверить граничные случаи, что если передать значение:
 * - [2, 3, 9, 9]
 * - [9, 9, 9, 9, 9]
 * - null
 * - [0, 1, 3, 4]
 * 3. оценить асимптотическую сложность алгоритма по скорости / по памяти
 * 4. что будет если метод будет исполняться в многопоточной среде -- как адаптировать?
 * </p>
 * 5. Переписать этот метод так, чтобы он был потокобезопасный и неблокирующий
 */
class Solution {
    @Nullable
    public static int[] increment(int[] source) {
        if (source == null) {
            return null;
        }
        var last = source.length - 1;
        for (int i = last; i >= 0; i--) {
            if (source[i] < 9) {
                source[i]++;
                break;
            } else {
                if (i == 0) {
                    var result = new int[source.length + 1];
                    result[0] = 1;
                    return result;
                } else {
                    source[i] = 0;
                    continue;
                }
            }
        }
        return source;
    }

    public static void main(String[] args) {
        check(new int[]{1, 2, 4}, increment(new int[]{1, 2, 3}));
        check(new int[]{9, 2, 0}, increment(new int[]{9, 1, 9}));
        check(new int[]{1, 0, 0, 0}, increment(new int[]{9, 9, 9}));
        check(new int[]{0, 1, 0, 0, 0}, increment(new int[]{0, 0, 9, 9, 9}));
        check(null, increment(null));

        System.out.println("EVERYTHING IS FINE!");
    }

    public static void check(int[] expected, int[] actual) {
        if (!Arrays.equals(expected, actual)) {
            System.err.println("### there is a problem sir!!!!" + fromArray(expected) + " " + fromArray(actual));
        }
    }
    
    private static long fromArray(int[] original) {
        long result = 0;
        long dec = 1;
        for (int i = original.length-1; i >= 0; i--) {
            result = result + original[i] * dec;
            dec *= 10;
        }
        return result;
    }
}

/**
 *
 * Представим, что например есть web-сервис, которое крутится где-то и у которой есть только одна ручка: 
 *          POST: /increment
 *          отдающая массив интов, и увеличивающая в синглтоне биг намбер начиная со значения [0]
 * </p>
 *     Есть ли тут какие-то проблемы?
 *     Подсказка: поддержка с нуля подняла сервис -- пульнула 100 запросов на инкремент в 2 потока 
 *     но получила в ответ только [5, 5]
 */
@RestController("increment")
class IncrementController {
    private final AtomicReference<int[]> value = new AtomicReference<>(new int[]{0});
    
    @PostMapping
    public ResponseEntity<Void> increment() {
        value.set(IncrementBigNumber.increment(value.get()));
        return ResponseEntity.ok().build();
    }
    
    @GetMapping
    public ResponseEntity<List<Integer>> get() {
        return ResponseEntity.ok(IntStream.of(value.get()).boxed().toList());
    }
}
