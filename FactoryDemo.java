import java.util.Scanner;

public class FactoryDemo {
    public static void main(String[] args) {
        Robot robot1 = new Robot("rbt",100, "Active" );
        Robot robot2 = new Robot("rbt2", 93, "Charging");
        robot1.displayRobotInfo();
        robot2.displayRobotInfo();
        System.out.println("Enter amount of battery to consume robot1. ");
        Scanner input = new Scanner(System.in);
        int amount = input.nextInt();
        robot1.consumeBattery(amount);
        System.out.println("Enter amount of battery to charge robot2. ");
        int amount2 = input.nextInt();
        robot2.chargeBattery(amount2);
        Task task1 = new Task("Task-1", 25);
        Task task2 = new Task("Task-2",48 );
        Task task3 = new Task("Task-3",17 );
        robot1.displayRobotInfo();
        robot1.performTask(task1);
        robot1.displayRobotInfo();
        TaskBatch batch = new TaskBatch();
        batch.addTask(task1);
        batch.addTask(task2);
        batch.addTask(task3);
        System.out.println("Batch info: " );
        batch.printBatchInfo();
        System.out.println( "Total energy: " + batch.getTotalEnergyCost());
        System.out.println("Robot1 battery: " + robot1.getBatteryLevel());
        robot1.performTaskBatch(batch);
    }
}
