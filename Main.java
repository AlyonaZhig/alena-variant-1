public class Main {
    public static void main(String[] args) {
        // Массив посещаемости за 7 дней (1 - был, 0 - пропустил)
        int[] attendance = {1, 0, 1, 0, 0, 1, 0}; 
        int absences = 0;

        // Подсчет пропусков с помощью цикла
        for (int i = 0; i < attendance.length; i++) {
            if (attendance[i] == 0) {
                absences++;
            }
        }

        // Проверка количества пропусков.
        if (absences > 3) {
            System.out.println("Студент не допущен к зачету автоматически!");
        } else {
            System.out.println("Количество пропусков: " + absences + ". Допуск разрешен.");
        }

        System.out.println("Модуль успешно инициализирован в Git!");
    }
}
