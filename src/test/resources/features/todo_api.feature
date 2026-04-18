Feature: Todo API CRUD Operations
  As a client
  I want to perform CRUD operations on Todo items via the REST API
  So that I can manage my todo list

  Background:
    Given the todo database is empty

  Scenario: Create a new todo
    When I create a new todo with title "Buy groceries" and description "Milk, eggs, and bread"
    Then the response status should be 201
    And the todo should be saved in the database with title "Buy groceries"

  Scenario: Get an existing todo by ID
    Given a todo exists with title "Write tests" and description "Write BDD tests with Cucumber"
    When I request the last created todo by ID
    Then the response status should be 200
    And the response should contain title "Write tests"

  Scenario: Get all todos
    Given a todo exists with title "First todo"
    And a todo exists with title "Second todo"
    When I request all todos
    Then the response status should be 200
    And the response should contain 2 todos

  Scenario: Update an existing todo
    Given a todo exists with title "Old title" and description "Old description"
    When I update the last todo with title "New title" and description "New description" and mark it completed
    Then the response status should be 200
    And the last todo should have title "New title"
    And the last todo should be marked as completed

  Scenario: Delete an existing todo
    Given a todo exists with title "To be deleted"
    When I delete the last todo by ID
    Then the response status should be 204
    And the last todo should not exist in the database

  Scenario: Get non-existent todo
    When I request the todo with ID 999
    Then the response status should be 404
