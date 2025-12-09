public class TaskBatch {
    private Task[] tasks;
    private int taskCount;
    public TaskBatch(){
      tasks = new Task[5];
      taskCount=0;
    }
    public void addTask(Task t){
        if (taskCount<5){
            tasks[taskCount] = t;
            taskCount++;
        }
        else {
            System.out.println("Batch is full! You cannot add more.");
        }
    }
    public int getTotalEnergyCost(){
        if(taskCount==0){
            System.out.println("Failed!");
            return 0;
        }
        else{
            int sum =0;
            for(int i =0; i<taskCount; i++){
                sum +=tasks[i].getEnergyCost();
            }
            return sum;
        }
    }
    public Task[] getTasks(){
        if(taskCount==0){
            System.out.println("There is no task.");
            return null ;
        }
        return tasks;
    }
    public void printBatchInfo(){
        if(taskCount==0){
            System.out.println("There is no task.");
        }
        else{
            for(int i = 0; i<taskCount; i++){
                tasks[i].describeTask();
            }
        }
    }
}
