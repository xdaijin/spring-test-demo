package kyoo.test.steps;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import kyoo.todo.Todo;
import kyoo.todo.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.List;

public class TodoSteps {

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private TodoRepository todoRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private ResponseEntity<String> response;
    private Long lastSavedTodoId;

    @Given("the todo database is empty")
    public void theTodoDatabaseIsEmpty() {
        todoRepository.deleteAll();
        assertThat(todoRepository.count()).isZero();
        lastSavedTodoId = null;
    }

    @Given("a todo exists with title {string}")
    public void aTodoExistsWithTitle(String title) {
        aTodoExistsWithTitleAndDescription(title, "");
    }

    @Given("a todo exists with title {string} and description {string}")
    public void aTodoExistsWithTitleAndDescription(String title, String description) {
        Todo todo = new Todo(title, description);
        todo = todoRepository.save(todo);
        lastSavedTodoId = todo.getId();
        assertThat(todoRepository.count()).isPositive();
    }

    @When("I create a new todo with title {string} and description {string}")
    public void iCreateANewTodoWithTitleAndDescription(String title, String description) {
        Todo todo = new Todo(title, description);
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<Todo> request = new HttpEntity<>(todo, headers);
        response = restTemplate.postForEntity("/api/todos", request, String.class);
    }

    @When("I request the todo with ID {int}")
    public void iRequestTheTodoWithID(int id) {
        response = restTemplate.getForEntity("/api/todos/" + id, String.class);
    }

    @When("I request the last created todo by ID")
    public void iRequestTheLastCreatedTodoByID() {
        response = restTemplate.getForEntity("/api/todos/" + lastSavedTodoId, String.class);
    }

    @When("I request all todos")
    public void iRequestAllTodos() {
        response = restTemplate.getForEntity("/api/todos", String.class);
    }

    @When("I update the last todo with title {string} and description {string} and mark it completed")
    public void iUpdateLastTodoWithTitleAndDescriptionAndMarkItCompleted(String title, String description) {
        Todo todo = new Todo(title, description);
        todo.setCompleted(true);
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<Todo> request = new HttpEntity<>(todo, headers);
        response = restTemplate.exchange(
                "/api/todos/" + lastSavedTodoId,
                HttpMethod.PUT,
                request,
                String.class
        );
    }

    @When("I delete the last todo by ID")
    public void iDeleteLastTodoByID() {
        response = restTemplate.exchange(
                "/api/todos/" + lastSavedTodoId,
                HttpMethod.DELETE,
                null,
                String.class
        );
    }

    @Then("the response status should be {int}")
    public void theResponseStatusShouldBe(int statusCode) {
        assertThat(response.getStatusCode().value()).isEqualTo(statusCode);
    }

    @Then("the todo should be saved in the database with title {string}")
    public void theTodoShouldBeSavedInTheDatabaseWithTitle(String title) {
        List<Todo> todos = todoRepository.findAll();
        assertThat(todos).hasSize(1);
        assertThat(todos.get(0).getTitle()).isEqualTo(title);
        lastSavedTodoId = todos.get(0).getId();
    }

    @Then("the response should contain title {string}")
    public void theResponseShouldContainTitle(String title) throws IOException {
        Todo todo = objectMapper.readValue(response.getBody(), Todo.class);
        assertThat(todo.getTitle()).isEqualTo(title);
    }

    @Then("the response should contain {int} todos")
    public void theResponseShouldContainTodos(int count) throws IOException {
        Todo[] todos = objectMapper.readValue(response.getBody(), Todo[].class);
        assertThat(todos).hasSize(count);
    }

    @Then("the last todo should have title {string}")
    public void theLastTodoShouldHaveTitle(String title) {
        Todo todo = todoRepository.findById(lastSavedTodoId).orElseThrow();
        assertThat(todo.getTitle()).isEqualTo(title);
    }

    @Then("the last todo should be marked as completed")
    public void theLastTodoShouldBeMarkedAsCompleted() {
        Todo todo = todoRepository.findById(lastSavedTodoId).orElseThrow();
        assertThat(todo.isCompleted()).isTrue();
    }

    @Then("the last todo should not exist in the database")
    public void theLastTodoShouldNotExistInTheDatabase() {
        assertThat(todoRepository.findById(lastSavedTodoId)).isEmpty();
    }
}
