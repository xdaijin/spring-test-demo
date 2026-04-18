package kyoo.todo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {

    @Mock
    private TodoRepository todoRepository;

    @InjectMocks
    private TodoService todoService;

    @Test
    void findAll_ShouldReturnAllTodos() {
        // Given
        List<Todo> todos = Collections.singletonList(new Todo("Test Title", "Test Description"));
        when(todoRepository.findAll()).thenReturn(todos);

        // When
        List<Todo> result = todoService.findAll();

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getTitle()).isEqualTo("Test Title");
        verify(todoRepository).findAll();
    }

    @Test
    void findById_WhenTodoExists_ShouldReturnTodo() {
        // Given
        Todo todo = new Todo("Test Title", "Test Description");
        when(todoRepository.findById(1L)).thenReturn(Optional.of(todo));

        // When
        Optional<Todo> result = todoService.findById(1L);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getTitle()).isEqualTo("Test Title");
        verify(todoRepository).findById(1L);
    }

    @Test
    void findById_WhenTodoDoesNotExist_ShouldReturnEmpty() {
        // Given
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        // When
        Optional<Todo> result = todoService.findById(1L);

        // Then
        assertThat(result).isEmpty();
        verify(todoRepository).findById(1L);
    }

    @Test
    void create_ShouldSaveAndReturnTodo() {
        // Given
        Todo todo = new Todo("Test Title", "Test Description");
        when(todoRepository.save(any(Todo.class))).thenReturn(todo);

        // When
        Todo result = todoService.create(todo);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getTitle()).isEqualTo("Test Title");
        verify(todoRepository).save(todo);
    }

    @Test
    void update_WhenTodoExists_ShouldUpdateAndReturnTodo() {
        // Given
        Todo existingTodo = new Todo("Old Title", "Old Description");
        existingTodo.setId(1L);
        Todo updatedTodo = new Todo("New Title", "New Description");
        updatedTodo.setCompleted(true);

        when(todoRepository.findById(1L)).thenReturn(Optional.of(existingTodo));
        when(todoRepository.save(any(Todo.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        Todo result = todoService.update(1L, updatedTodo);

        // Then
        assertThat(result.getTitle()).isEqualTo("New Title");
        assertThat(result.getDescription()).isEqualTo("New Description");
        assertThat(result.isCompleted()).isTrue();
        verify(todoRepository).findById(1L);
        verify(todoRepository).save(existingTodo);
    }

    @Test
    void update_WhenTodoDoesNotExist_ShouldThrowException() {
        // Given
        Todo updatedTodo = new Todo("New Title", "New Description");
        when(todoRepository.findById(1L)).thenReturn(Optional.empty());

        // When / Then
        assertThatThrownBy(() -> todoService.update(1L, updatedTodo))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Todo not found");
        verify(todoRepository).findById(1L);
        verify(todoRepository, never()).save(any());
    }

    @Test
    void deleteById_ShouldCallRepositoryDelete() {
        // When
        todoService.deleteById(1L);

        // Then
        verify(todoRepository).deleteById(1L);
    }
}
