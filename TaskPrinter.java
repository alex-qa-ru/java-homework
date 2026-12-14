import java.util.List;

public final class TaskPrinter {

    private TaskPrinter() {
    }

    public static void printMenu() {
        System.out.println(">>> Меню:\n" +
                "1. Добавить задачу\n" +
                "2. Показать все задачи\n" +
                "3. Удалить задачу (по номеру)\n" +
                "4. Отметить задачу как выполненную\n" +
                "0. Выход\n" +
                "\n" +
                "Выберите пункт меню:\n");
    }

    public static void printTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("Список задач пуст");
            return;
        }

        System.out.println("Список задач:");
        int taskNumber = 1;
        for (Task task : tasks) {
            System.out.println("Номер: " + taskNumber);
            System.out.println("ID: " + task.getId());
            System.out.println("Наименование: " + task.getName());
            System.out.println("Описание: " + task.getDescription());
            System.out.println("Дедлайн: " + task.getDeadline());
            System.out.println("Приоритет: " + task.getPriority());
            System.out.println("Статус: " + (task.getStatus() ? "[X]" : "[ ]"));
            System.out.println("--------------------");
            taskNumber++;
        }
    }
}
