package guru.springframework.cruddemo.test;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Data
@Component
@Scope(scopeName = "prototype")
public class Car {

    private String model;
    private String make;
    private Double distance;

    @PostConstruct
    public void build() {
        System.out.println("PostConstruct is activated");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("PreDestroy is activated");
    }

}
