package interview.spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DependencyConfig {

    @Bean
    SimpleBean simpleBean(DependencyBean dependencyBean) {
        return new SimpleBean(dependencyBean);
    }
}

class SimpleBean {
    final DependencyBean dependencyBean;

    public SimpleBean(DependencyBean dependencyBean) {
        this.dependencyBean = dependencyBean;
    }
}

class DependencyBean {

}