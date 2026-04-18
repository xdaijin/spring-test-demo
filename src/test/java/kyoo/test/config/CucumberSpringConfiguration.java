package kyoo.test.config;

import io.cucumber.spring.CucumberContextConfiguration;
import kyoo.todo.CucumberDemoApplication;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest(classes = CucumberDemoApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfiguration {
}
