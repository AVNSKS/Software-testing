package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

/** Page Object: locators and user interactions for the TodoMVC demo. */
public class TodoPage {
    private static final String APP_URL = "https://demo.playwright.dev/todomvc/#/";
    private final Page page;
    private final Locator newTodoInput;
    private final Locator todoItems;

    public TodoPage(Page page) {
        this.page = page;
        newTodoInput = page.getByPlaceholder("What needs to be done?");
        todoItems = page.locator(".todo-list li");
    }

    public void open() { page.navigate(APP_URL); }
    public boolean isHomePageVisible() { return page.getByRole(com.microsoft.playwright.options.AriaRole.HEADING, new Page.GetByRoleOptions().setName("todos")).isVisible(); }

    public void addTodo(String task) {
        newTodoInput.fill(task);
        newTodoInput.press("Enter");
    }

    public int taskCount() { return todoItems.count(); }
    public Locator taskNamed(String task) { return todoItems.filter(new Locator.FilterOptions().setHasText(task)); }
    public boolean hasTask(String task) { return taskNamed(task).count() > 0; }

    public void completeTask(String task) {
        taskNamed(task).locator("input.toggle").check();
    }

    public boolean isTaskCompleted(String task) {
        String classes = taskNamed(task).getAttribute("class");
        return classes != null && classes.contains("completed");
    }

    public void editTask(String oldTask, String newTask) {
        Locator item = taskNamed(oldTask);
        item.getByText(oldTask).dblclick();
        Locator editInput = item.locator("input.edit");
        editInput.fill(newTask);
        editInput.press("Enter");
    }

    public void deleteTask(String task) {
        Locator item = taskNamed(task);
        item.hover();
        item.locator("button.destroy").click();
    }

    public void refresh() { page.reload(); }
}
