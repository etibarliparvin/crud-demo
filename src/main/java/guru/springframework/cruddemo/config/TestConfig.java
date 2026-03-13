//package guru.springframework.cruddemo.config;
//
//import org.springframework.boot.ApplicationRunner;
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.util.Arrays;
//
//@Configuration
//public class TestConfig {
//
//    @Bean
//    ApplicationRunner runner(ApplicationContext ctx) {
//        return args -> {
//            String[] names = ctx.getBeanDefinitionNames();
//            Arrays.sort(names);
//            for (String name : names) {
//                System.out.println(name);
//            }
//        };
//    }
//
//}
