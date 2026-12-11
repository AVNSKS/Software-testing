package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

/** Independent user-facing scenarios for the TodoMVC demo. */
public class TodoTests extends BaseTest {
    @Test public void homepageLoads() {
        Assert.assertTrue(todoPage.isHomePageVisible(), "TodoMVC heading should be visible");
    }

    @Test public void addOneTodo() {
        todoPage.addTodo("Buy groceries");
        Assert.assertTrue(todoPage.hasTask("Buy groceries"));
    }

    @Test public void addMultipleTodos() {
        todoPage.addTodo("Read a book");
        todoPage.addTodo("Walk outside");
        Assert.assertEquals(todoPage.taskCount(), 2);
        Assert.assertTrue(todoPage.hasTask("Read a book") && todoPage.hasTask("Walk outside"));
    }

    @Test public void completeTodo() {
        todoPage.addTodo("Finish lesson");
        todoPage.completeTask("Finish lesson");
        Assert.assertTrue(todoPage.isTaskCompleted("Finish lesson"));
    }

    @Test public void editTodo() {
        todoPage.addTodo("Old title");
        todoPage.editTask("Old title", "Updated title");
        Assert.assertTrue(todoPage.hasTask("Updated title"));
        Assert.assertFalse(todoPage.hasTask("Old title"));
    }

    @Test public void deleteTodo() {
        todoPage.addTodo("Remove this task");
        todoPage.deleteTask("Remove this task");
        Assert.assertEquals(todoPage.taskCount(), 0);
    }

    @Test public void emptySubmissionDoesNotCreateTask() {
        todoPage.addTodo("");
        Assert.assertEquals(todoPage.taskCount(), 0, "An empty task should not be added");
    }

    @Test public void taskPersistsAfterRefresh() {
        todoPage.addTodo("Persist after refresh");
        todoPage.refresh();
        Assert.assertTrue(todoPage.hasTask("Persist after refresh"));
    }
}
