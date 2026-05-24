public class TaskManager {
    int tasksMaxQuantity = 4;
    int tasksCount;
    String[] tasks;

    public TaskManager() {
        tasks = new String[tasksMaxQuantity];
        tasksCount = 0;
    }

    public void addTask(String task) {
        if (tasksCount == tasksMaxQuantity) {
            System.out.println("Список задач переполнен!");
            return;
        }

        tasks[tasksCount] = "[ ] " + task;
        tasksCount++;
        System.out.println("Задача добавлена: " + task);
    }

    public void printAllTasks() {
        if (tasksCount == 0) {
            System.out.println("Список задач пуст");
            return;
        }

        System.out.println("Список задач:");
        for (int i = 0; i < tasksCount; i++) {
            System.out.println((i + 1) + ". " + tasks[i]);
        }
    }

    public void deleteTask(int taskIndex) {
        if (tasksCount == 0) {
            System.out.println("Список задач пуст");
            return;
        }

        if ((taskIndex < 0) || (taskIndex >= tasksCount)) {
            System.out.println("Введен неверный номер задачи");
            return;
        }

        String deletedTask = tasks[taskIndex].substring(4);
        // двигаем часть массива влево, чтобы заместить удаляемый индекс
        for (int i = taskIndex; i < (tasksCount - 1); i++) {
            tasks[i] = tasks[i + 1];
        }

        // очищаем последнюю запись, которая из-за сдвига задублировалась с предпоследней
        tasks[tasksCount - 1] = null;
        tasksCount--;
        System.out.println("Удалена задача: " + deletedTask);
    }

    public void doneTask(int taskIndex) {
        if (tasksCount == 0) {
            System.out.println("Список задач пуст");
            return;
        }

        if ((taskIndex < 0) || (taskIndex >= tasksCount)) {
            System.out.println("Введен неверный номер задачи");
            return;
        }

        String taskPrefix = tasks[taskIndex].substring(0, 3);
        String task = tasks[taskIndex].substring(4);

        if (taskPrefix.equals("[X]")) {
            System.out.println("Задача раннее уже отмечена как выполненная: " + task);
        } else {
            tasks[taskIndex] = "[X] " + task;
            System.out.println("Задача отмечена как выполненная: " + task);
        }
    }
}
