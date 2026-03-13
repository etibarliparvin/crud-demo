package guru.springframework.cruddemo;

import guru.springframework.cruddemo.test.Car;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class CrudDemoApplication implements CommandLineRunner {

    @Autowired
    private ApplicationContext context;

    public static void main(String[] args) {
        SpringApplication.run(CrudDemoApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Object student = context.getBean("student");
        System.out.println(student);
//        foo1();
//        foo2();
    }

    public void foo1() {
        Object obj = context.getBean("car");
        Car car = (Car) obj;
        car.setModel("Model1");
        System.out.println(car);
        System.out.println(System.identityHashCode(car));
    }

    public void foo2() {
        Object obj = context.getBean("car");
        Car car = (Car) obj;
        car.setModel("Model2");
        System.out.println(car);
        System.out.println(System.identityHashCode(car));
    }

}
