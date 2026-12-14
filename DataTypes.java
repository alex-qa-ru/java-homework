import java.util.Scanner;

public class DataTypes {

    private static int counterTasks = 0;
    private static int nextId = 1;
    private static final int MAX_TASKS = 100;
    private static Task[] tasks = new Task[MAX_TASKS];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            showMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Введите число:");
                scanner.nextLine();
                continue;
            }
            int choise = scanner.nextInt();
            scanner.nextLine(); // Enter убираем оставшийся

            switch (choise) {
                case 1 -> addTask();
                case 2 -> showTasks();
                case 3 -> deleteTask();
                case 4 -> completeTask();
                case 0 -> {
                    System.out.println("Завершение работы.");
                    return;
                }
                default -> System.out.println("Неверный номер меню. Введите еще раз.");
            }

        }
    }

    private static void showMenu() {
        System.out.println(">>> Меню:\n" +
                "1. Добавить задачу\n" +
                "2. Показать все задачи\n" +
                "3. Удалить задачу (по номеру)\n" +
                "4. Отметить задачу как выполненную\n" +
                "0. Выход\n" +
                "\n" +
                "Выберите пункт меню:\n");
    }

    private static void showTasks() {
        if (counterTasks == 0) {
            System.out.println("Список задач пуст");
            return;
        }
        System.out.println("Список задач:");
        for (int i = 0; i < counterTasks; i++) {
            Task task = tasks[i];
            String statusTasksOne;

            if (task.getStatus()) {
                statusTasksOne = "[X]";
            } else {
                statusTasksOne = "[ ]";
            }

            System.out.println("Номер: " + (i + 1));
            System.out.println("ID: " + task.getId());
            System.out.println("Наименование: " + task.getName());
            System.out.println("Описание: " + task.getDescription());
            System.out.println("Дедлайн: " + task.getDeadline());
            System.out.println("Приоритет: " + task.getPriority());
            System.out.println("Статус: " + statusTasksOne);
            System.out.println("--------------------");
        }
    }

    private static void addTask() {
        if (counterTasks >= MAX_TASKS) {
            System.out.println("Уже хранится " + MAX_TASKS + " задач.");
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

        if (priority < 1 || priority > 3) {
            System.out.println("Некорректный приоритет.");
            return;
        }

        boolean status = false;
        int id = nextId;

        Task task = new Task(priority, deadline, description, name, id, status);
        tasks[counterTasks] = task;

        counterTasks++;
        nextId++;
        System.out.println("Задача добавлена");
    }

    private static void completeTask() {
        System.out.println("Введите номер задачи для отметки:");

        if (!scanner.hasNextInt()) {
            System.out.println("Введите номер задачи числом.");
            scanner.nextLine();
            return;
        }

        int taskNumber = scanner.nextInt();
        scanner.nextLine();

        if (taskNumber < 1 || taskNumber > counterTasks) {
            System.out.println("Некорректный номер задачи.");
            return;
        }

        Task task = tasks[taskNumber - 1];

        if (task.getStatus()) {
            System.out.println("Задача " + task.getName() + " уже выполнена!");
        } else {
            task.setStatus(true);
            System.out.println("Задача " + task.getName() + " отмечена как выполненная!");
        }
    }

    private static void deleteTask() {
        System.out.println("Введите номер задачи для удаления:");
        if (!scanner.hasNextInt()) {
            System.out.println("Введите номер задачи числом.");
            scanner.nextLine();
            return;
        }
        int taskNumber = scanner.nextInt();
        scanner.nextLine();
        if (taskNumber < 1 || taskNumber > counterTasks) {
            System.out.println("Некорректный номер задачи.");
            return;
        }

        Task task = tasks[taskNumber - 1];

        counterTasks--;
        System.out.println("Задача " + task.getName() + " удалена!");

        for (int i = (taskNumber - 1); i < counterTasks; i++) {
            tasks[i] = tasks[i + 1];
        }
        tasks[counterTasks] = null;
    }
}

