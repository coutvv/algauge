package interview.spring;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Properties;

@Configuration
public class ProfiledConfig {

    @Profile("kafka")
    Sender kafkaSender(@Qualifier("kafkaProperties") Properties kafkaProperties) {
        return new KafkaSender(kafkaProperties);
    }

    @Profile("!kafka")
    Sender sampleSender() {
        return new SampleSender();
    }
}
class SampleSender implements Sender {

    @Override
    public void send(String message) {
        // code for sample sending
    }
}
class KafkaSender implements Sender {

    final Properties properties;

    KafkaSender(Properties properties) {
        this.properties = properties;
    }

    @Override
    public void send(String message) {
        // code for sending in kafka....
    }
}

interface Sender {
    void send(String message);
}
