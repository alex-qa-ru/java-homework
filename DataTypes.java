import java.util.Scanner;

public class DataTypes {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskHandler taskHandler = new TaskHandler();

        while (true) {
            TaskPrinter.printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Введите число:");
                scanner.nextLine();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addTask(scanner, taskHandler);
                case 2 -> TaskPrinter.printTasks(taskHandler.getTasks());
                case 3 -> deleteTask(scanner, taskHandler);
                case 4 -> completeTask(scanner, taskHandler);
                case 0 -> {
                    System.out.println("Завершение работы.");
                    return;
                }
                default -> System.out.println("Неверный номер меню. Введите еще раз.");
            }
        }
    }

    private static void addTask(Scanner scanner, TaskHandler taskHandler) {
        if (taskHandler.isFull()) {
            System.out.println("Уже хранится " + taskHandler.getMaxTasks() + " задач.");
            return;
        }

        System.out.println("Введите наименование задачи:");
        String name = scanner.nextLine();

        System.out.println("Введите описание задачи:");
        String description = scanner.nextLine();

        System.out.println("Введите дедлайн задачи:");
        String deadline = scanner.nextLine();

        System.out.println("Введите приоритет задачи (от 1 до 3):");
        if (!scanner.hasNextInt()) {
            System.out.println("Введите приоритет числом.");
            scanner.nextLine();
            return;
        }

        int priority = scanner.nextInt();
        scanner.nextLine();

        try {
            taskHandler.addTask(name, description, deadline, priority);
            System.out.println("Задача добавлена");
        } catch (IllegalArgumentException ex) {
            System.out.println("Некорректный приоритет.");
        }
    }

    private static void completeTask(Scanner scanner, TaskHandler taskHandler) {
        System.out.println("Введите номер задачи для отметки:");
        if (!scanner.hasNextInt()) {
            System.out.println("Введите номер задачи числом.");
            scanner.nextLine();
            return;
        }

        int taskNumber = scanner.nextInt();
        scanner.nextLine();

        try {
            TaskHandler.CompletionResult result = taskHandler.completeTask(taskNumber);
            if (result.alreadyCompleted()) {
                System.out.println("Задача " + result.taskName() + " уже выполнена!");
            } else {
                System.out.println("Задача " + result.taskName() + " отмечена как выполненная!");
            }
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Некорректный номер задачи.");
        }
    }

    private static void deleteTask(Scanner scanner, TaskHandler taskHandler) {
        System.out.println("Введите номер задачи для удаления:");
        if (!scanner.hasNextInt()) {
            System.out.println("Введите номер задачи числом.");
            scanner.nextLine();
            return;
        }

        int taskNumber = scanner.nextInt();
        scanner.nextLine();

        try {
            Task task = taskHandler.deleteTask(taskNumber);
            System.out.println("Задача " + task.getName() + " удалена!");
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Некорректный номер задачи.");
        }
    }
}
