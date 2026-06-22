package main.java;

import main.java.config.SimulationConfig;
import main.java.model.Island;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;

public class SimulatorEngine {
    private static final String FILENAME_PROPERTIES = "application.properties";
    SimulationConfig config;
    Island island;

    private final ScheduledExecutorService simulationExecutor;
    private final ExecutorService tasksExecutor;
    private final AtomicBoolean isRunning = new AtomicBoolean(false);
    private final AtomicBoolean isPaused = new AtomicBoolean(false);
    private ScheduledFuture<?> simulationTask;
    int simulationCounter;

    public SimulatorEngine() {
        config = new SimulationConfig(FILENAME_PROPERTIES);
        simulationExecutor = Executors.newSingleThreadScheduledExecutor();
        tasksExecutor = Executors.newFixedThreadPool(3);
    }

    private void initialize() {
        island = new Island(config.getIslandConfig());
    }

    private void runSimulationThread() {
        if (isRunning.compareAndSet(false, true)) {
            simulationCounter = 0;
            isPaused.set(false);
            System.out.println("🚀 Запуск симуляции...");

            simulationTask = simulationExecutor.scheduleAtFixedRate(
                    this::simulationCycle,
                    0,
                    config.getSimulationInterval(),
                    TimeUnit.MILLISECONDS
            );
        } else {
            System.out.println("Симуляция уже запущена");
        }
    }

    public void startSimulation() {
        initialize();
        populateIsland();
        runSimulationThread();
    }

    public void pauseSimulation() {
        if (isRunning.get() && isPaused.compareAndSet(false, true)) {
            System.out.println("⏸️ Симуляция приостановлена");
            System.out.println(island.toString());
        } else {
            System.out.println("Симуляция уже на паузе или не запущена");
        }
    }

    public void resumeSimulation() {
        if (isRunning.get() && isPaused.compareAndSet(true, false)) {
            System.out.println("▶️ Симуляция возобновлена");
        } else {
            System.out.println("Симуляция не на паузе или не запущена");
        }
    }

    public void stopSimulation() {
        if (isRunning.compareAndSet(true, false)) {
            isPaused.set(false);
            if (simulationTask != null) {
                simulationTask.cancel(false);
            }
            System.out.println("🛑 Симуляция остановлена");
            System.out.println(island.toString());
        } else {
            System.out.println("Симуляция не запущена");
        }
    }

    private void simulationCycle() {
        if (isPaused.get()) {
            return; // Пропускаем цикл если на паузе
        }

        try {
            simulationCounter++;
            System.out.println("\n=== Цикл симуляции " + simulationCounter + " ===");

            // Запускаем процессы в отдельных потоках
            List<Future<?>> futures = new ArrayList<>();

            // Процесс перемещения
            futures.add(tasksExecutor.submit(this::processMovement));

            // Процесс питания
            futures.add(tasksExecutor.submit(this::processFeeding));

            // Процесс размножения
            futures.add(tasksExecutor.submit(this::processReproduction));

            // Ожидаем завершения всех процессов
            for (Future<?> future : futures) {
                try {
                    future.get(1, TimeUnit.SECONDS); // Таймаут 5 секунд
                } catch (TimeoutException e) {
                    System.err.println("Процесс превысил время выполнения");
                    future.cancel(true);
                }
            }

            System.out.println("✅ Цикл симуляции завершен");

        } catch (Exception e) {
            System.err.println("Ошибка в цикле симуляции: " + e.getMessage());
        }
    }

    public void shutdown() {
        stopSimulation();
        simulationExecutor.shutdown();
        tasksExecutor.shutdown();

        try {
            if (!simulationExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                simulationExecutor.shutdownNow();
            }
            if (!tasksExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                tasksExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            simulationExecutor.shutdownNow();
            tasksExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        System.out.println("📴 Симулятор завершил работу");
    }

    public void showStatus() {
        System.out.println("📊 Статус симуляции:");
        System.out.println("  Запущена: " + (isRunning() ? "✅" : "❌"));
        System.out.println("  На паузе: " + (isPaused() ? "✅" : "❌"));
    }

    public boolean isRunning() {
        return isRunning.get();
    }

    public boolean isPaused() {
        return isPaused.get();
    }

    private void populateIsland() {
        island.populateWithAnimals(config.getCreatureProperties());
        System.out.println(island.toString());
    }

    private void processMovement() {
        System.out.println(Thread.currentThread().getName() + " - Начало процесса перемещения");
        island.getAllLocationsAsList()
                .forEach(location -> location.getCreatures().stream()
                        .filter(creature -> creature.isAlive() && creature.canMove())
                        .forEach(creature -> creature.move(island)));
        System.out.println(Thread.currentThread().getName() + " - Перемещение завершено");
    }

    private void processFeeding() {
        System.out.println(Thread.currentThread().getName() + " - Начало процесса питания");
        island.getAllLocationsAsList()
                .forEach(location -> location.getCreatures().stream()
                        .filter(creature -> creature.isAlive())
                        .forEach(creature -> creature.eat(location, config.getCreatureProperties().get(creature.getCreatureType()))));
        System.out.println(Thread.currentThread().getName() + " - Питание завершено");
    }

    private void processReproduction() {
        try {
            System.out.println(Thread.currentThread().getName() + " - Начало процесса размножения");
            // Имитация работы
            Thread.sleep(ThreadLocalRandom.current().nextInt(300, 800));
            System.out.println(Thread.currentThread().getName() + " - Размножение завершено");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
