package com.wimdeblauwe.examples.laravelintermediatetasklist.task;

import com.wimdeblauwe.examples.laravelintermediatetasklist.user.User;
import com.wimdeblauwe.examples.laravelintermediatetasklist.user.UserNotFoundException;
import com.wimdeblauwe.examples.laravelintermediatetasklist.user.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TaskServiceImplTest {

    private TaskServiceImpl taskService;

    @Mock
    private TaskRepository repository;

    @Mock
    private UserService userService;

    @Mock
    private User user;

    @BeforeEach
    void setUp() {
        taskService = new TaskServiceImpl(repository, userService);
    }

    private void setId(Object obj, int id) throws Exception {
        Field f = obj.getClass().getDeclaredField("id");
        f.setAccessible(true);
        f.set(obj, id);
    }

    @Test
    void createTask_shouldSaveTaskWhenUserExists() {
        int userId = 1;
        String taskName = "Test task";

        when(userService.getUser(userId)).thenReturn(Optional.of(user));
        when(repository.save(any(Task.class))).thenAnswer(invocation -> {
            Task t = invocation.getArgument(0);
            setId(t, 42);
            return t;
        });

        Task result = taskService.createTask(userId, taskName);

        assertNotNull(result);
        assertEquals(taskName, result.getName());
        verify(repository).save(any(Task.class));
    }

    @Test
    void createTask_shouldThrowWhenUserNotFound() {
        when(userService.getUser(99)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> taskService.createTask(99, "task"));
    }

    @Test
    void getTasksByUser_shouldReturnTasksWhenUserExists() {
        int userId = 1;
        Task task = new Task(1, "task1", user);
        when(userService.getUser(userId)).thenReturn(Optional.of(user));
        when(repository.findByUser(user)).thenReturn(List.of(task));

        List<Task> result = taskService.getTasksByUser(userId);

        assertEquals(1, result.size());
        verify(repository).findByUser(user);
    }

    @Test
    void getTasksByUser_shouldThrowWhenUserNotFound() {
        when(userService.getUser(99)).thenReturn(Optional.empty());

        assertThrows(UserNotFoundException.class, () -> taskService.getTasksByUser(99));
    }

    @Test
    void getTask_shouldReturnTaskWhenExists() {
        Task task = new Task(1, "task", user);
        when(repository.findById(1)).thenReturn(Optional.of(task));

        Optional<Task> result = taskService.getTask(1);

        assertTrue(result.isPresent());
        assertEquals("task", result.get().getName());
    }

    @Test
    void getTask_shouldReturnEmptyWhenNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        Optional<Task> result = taskService.getTask(99);

        assertTrue(result.isEmpty());
    }

    @Test
    void deleteTask_shouldCallRepositoryDeleteById() {
        taskService.deleteTask(42);
        verify(repository).deleteById(42);
    }

    @Test
    void isTaskOwner_shouldReturnTrueWhenUserIsOwner() {
        Task task = new Task(1, "task", user);
        when(repository.findById(1)).thenReturn(Optional.of(task));
        when(user.getId()).thenReturn(1);

        assertTrue(taskService.isTaskOwner(1, 1));
    }

    @Test
    void isTaskOwner_shouldReturnFalseWhenUserIsNotOwner() {
        Task task = new Task(1, "task", user);
        when(repository.findById(1)).thenReturn(Optional.of(task));
        when(user.getId()).thenReturn(2);

        assertFalse(taskService.isTaskOwner(1, 1));
    }

    @Test
    void isTaskOwner_shouldReturnFalseWhenTaskNotFound() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertFalse(taskService.isTaskOwner(99, 1));
    }
}
