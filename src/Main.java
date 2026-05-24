import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        String taskNumberString;
        int taskIndex;

        while (true) {
            printMenu();

            //чтобы не получить ошибку при вводе не числа при ожидании числа, будем работать со строкой
            String selection = scanner.nextLine();

            switch (selection) {
                case "1":
                    System.out.println("Введите название задачи");
                    String task = scanner.nextLine();
                    taskManager.addTask(task);
                    break;
                case "2":
                    taskManager.printAllTasks();
                    break;
                case "3":
                    System.out.println("Введите номер задачи для удаления");
                    taskNumberString = scanner.nextLine();
                    taskIndex = Integer.parseInt(taskNumberString) - 1;
                    taskManager.deleteTask(taskIndex);
                    break;
                case "4":
                    System.out.println("Введите номер задачи для отметки выполнения");
                    taskNumberString = scanner.nextLine();
                    taskIndex = Integer.parseInt(taskNumberString) - 1;
                    taskManager.doneTask(taskIndex);
                    break;
                case "0":
                    System.out.println("Программа завершена.");
                    return;
                default:
                    System.out.println("Введена не верная команда");
                    break;
            }
        }
    }

    static void printMenu() {
        System.out.println();
        System.out.println("-".repeat(20));
        System.out.println();
        System.out.println("1. Добавить задачу");
        System.out.println("2. Показать все задачи");
        System.out.println("3. Удалить задачу (по номеру)");
        System.out.println("4. Отметить задачу как выполненную");
        System.out.println("0. Выход");
        System.out.println();
    }
}
