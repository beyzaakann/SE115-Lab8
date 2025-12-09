public class Robot {
    private String modelName;
    private int batteryLevel;
    private String status;
    public Robot(String modelName, int batteryLevel, String status){
        this.modelName = modelName;
        this.batteryLevel = batteryLevel;
        this.status = status;
    }

    public String getModelName() {
        return modelName;
    }
    public void setModelName(String modelName){
        this.modelName = modelName;
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }

    public void setBatteryLevel(int batteryLevel) {
        this.batteryLevel = batteryLevel;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    public void displayRobotInfo(){
        System.out.println("Model name: " + modelName);
        System.out.println("Battery level: " + batteryLevel);
        System.out.println("Current status: " + status);
    }
    public boolean isBatteryEnough(int requiredAmount){
        if (this.batteryLevel >= requiredAmount){
            return true;
        }else{
            return false;
        }
    }
    public void consumeBattery(int amount){
        this.batteryLevel -= amount;
        if(batteryLevel <0){
            System.out.println("Failed!");
        }else{
            System.out.println(batteryLevel);
        }
    }
    public void chargeBattery(int amount){
         this.batteryLevel += amount;
        if (this.batteryLevel >= 100){
            setStatus("Active");
            System.out.println(getStatus());
        }else{
            setStatus("Charging");
            System.out.println(getStatus());;
        }

    }
    public void performTask(Task t){
        System.out.println("Robot is attempting the task...");
        if (status.equals("Charging")){
            System.out.println("Failed!");
            return;
        }
        else if(isBatteryEnough(t.getEnergyCost())){
            consumeBattery(t.getEnergyCost());
            System.out.println("Task completed.");
        }else{
            System.out.println("Failed! Low battery level");
        }
    }
    public void performTaskBatch(TaskBatch batch){
        Task [] arr = batch.getTasks();
        if (arr == null){
            System.out.println("There is no task.");
            return;
        }
        int totalCost= batch.getTotalEnergyCost();
        if (totalCost > batteryLevel) {
            System.out.println("Not enough battery!");
        }
        else {
            System.out.println("Robot is processing the batch.");
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == null) {
                    break;
                }
                performTask(arr[i]);
            }
        }
        System.out.println("Robot info: ");
        displayRobotInfo();
    }
}
