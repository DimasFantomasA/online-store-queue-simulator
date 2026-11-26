
import java.util.Locale;

public final class ResultsPresenter {

    public void showResults(SimulationSnapshot snapshot) {
        int generated = 0;
        int rejected = 0;
        int completed = 0;
        int started = 0;

        double totalWaitingTime = 0.0;
        double totalServiceTime = 0.0;
        double totalTimeInSystem = 0.0;

        for (SourceStatistics statistics : snapshot.getSourceStatistics()) {
            generated += statistics.getGeneratedCount();
            rejected += statistics.getRejectedCount();
            completed += statistics.getCompletedCount();
            started += statistics.getStartedCount();

            totalWaitingTime += statistics.getMeanWaitingTime()
                    * statistics.getStartedCount();

            totalServiceTime += statistics.getMeanServiceTime()
                    * statistics.getCompletedCount();

            totalTimeInSystem += statistics.getMeanTimeInSystem()
                    * statistics.getCompletedCount();
        }

        double rejectionPercent = generated == 0
                ? 0.0 : 100.0 * rejected / generated;

        double meanWaitingTime = started == 0
                ? 0.0 : totalWaitingTime / started;

        double meanServiceTime = completed == 0
                ? 0.0 : totalServiceTime / completed;

        double meanTimeInSystem = completed == 0
                ? 0.0 : totalTimeInSystem / completed;

        System.out.println();
        System.out.println("========================================");
        System.out.println("     РЕЗУЛЬТАТЫ МОДЕЛИРОВАНИЯ");
        System.out.println("========================================");

        System.out.printf(Locale.US,
                "Время моделирования: %.3f%n",
                snapshot.getCurrentTime());

        System.out.println("Количество событий: "
                + snapshot.getStepNumber());

        System.out.println("Сгенерировано заказов: " + generated);
        System.out.println("Обработано заказов: " + completed);
        System.out.println("Отказов: " + rejected);

        System.out.printf(Locale.US,
                "Вероятность отказа: %.2f%%%n",
                rejectionPercent);

        System.out.println();
        System.out.println("СРЕДНИЕ ПОКАЗАТЕЛИ");

        System.out.printf(Locale.US,
                "Время ожидания: %.3f%n",
                meanWaitingTime);

        System.out.printf(Locale.US,
                "Время обслуживания: %.3f%n",
                meanServiceTime);

        System.out.printf(Locale.US,
                "Время в системе: %.3f%n",
                meanTimeInSystem);

        System.out.println();
        System.out.println("СТАТИСТИКА ПО ИСТОЧНИКАМ");

        for (SourceStatistics statistics : snapshot.getSourceStatistics()) {
            System.out.println();
            System.out.println("Источник И" + statistics.getSourceId());

            System.out.println("  Создано: "
                    + statistics.getGeneratedCount());

            System.out.println("  Обработано: "
                    + statistics.getCompletedCount());

            System.out.println("  Отказов: "
                    + statistics.getRejectedCount());

            System.out.printf(Locale.US,
                    "  Доля отказов: %.2f%%%n",
                    statistics.getRejectionPercent());

            System.out.printf(Locale.US,
                    "  Tож = %.3f, Dож = %.3f%n",
                    statistics.getMeanWaitingTime(),
                    statistics.getWaitingVariance());

            System.out.printf(Locale.US,
                    "  Tобсл = %.3f, Dобсл = %.3f%n",
                    statistics.getMeanServiceTime(),
                    statistics.getServiceVariance());

            System.out.printf(Locale.US,
                    "  Tсист = %.3f%n",
                    statistics.getMeanTimeInSystem());
        }

        System.out.println();
        System.out.println("ЗАГРУЗКА ПРИБОРОВ");

        for (Server server : snapshot.getServers()) {
            System.out.printf(Locale.US,
                    "Прибор П%d: %.2f%%%n",
                    server.getId(),
                    server.getUtilization(snapshot.getCurrentTime()) * 100.0);
        }

        System.out.println();
        System.out.println("========================================");
    }
}
