package interview.spring;

import lombok.NonNull;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MainTest {
    
    record Meh(
            @NonNull Object object
    ) {}
    
    public static void main(String[] args) {
       setup();
    }
    
    static void setup() {
        var s = new Meh(null);
        System.out.println(s);
        
    }
}
