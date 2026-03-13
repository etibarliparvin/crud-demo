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
        Object object1 = context.getBean("car");
        Car car1 = (Car) object1;
        System.out.println(System.identityHashCode(car1));

        Object object2 = context.getBean("car");
        Car car2 = (Car) object2;
        System.out.println(System.identityHashCode(car2));
//        System.out.println(student);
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
