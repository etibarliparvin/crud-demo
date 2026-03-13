package guru.springframework.cruddemo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties("amazon")
public class AmazonData {

    private String url;
    private Integer timeout;
    private AmazonImage image;

    @Data
    public static class AmazonImage {
        private String url;
    }

}
