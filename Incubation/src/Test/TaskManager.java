package Test;

import java.util.*;

class TaskManager {
    HashMap<Integer, Task> mapOfTaskId ;
    PriorityQueue<Task> pq;
    public TaskManager(List<List<Integer>> tasks) {
    mapOfTaskId = new HashMap<>();
    pq = new PriorityQueue<>((a,b) -> b.priority - a.priority);
    for(int i =0;i<tasks.size();i++){
        List<Integer> task = tasks.get(i);
        Task globalTask =  new Task(task.get(0),task.get(1),task.get(2));
        mapOfTaskId.put(task.get(1), globalTask);
        pq.add(globalTask);
    }
    }

    public void add(int userId, int taskId, int priority) {
        Task task = new Task(userId, taskId , priority);
     mapOfTaskId.put(taskId , task);
     pq.add(task);
        System.out.println("added the task : "+task);
    }

    public void edit(int taskId, int newPriority) {
        if(mapOfTaskId.containsKey(taskId)){
            Task task = mapOfTaskId.get(taskId);
            task.priority = newPriority;
            System.out.println("edited the task");
        } else {
          System.out.println("Task is not present ");
        }
    }

    public void remove(int taskId) {
     if(mapOfTaskId.containsKey(taskId)){
         Task task = mapOfTaskId.get(taskId);
         mapOfTaskId.remove(taskId);
         pq.remove(task);
         System.out.println("removed the task");
     } else {
         System.out.println("task id is not present in our system");
     }
    }

    public int execTop() {
     Task task = pq.poll();
     System.out.println("get the top user with high priority : "+task.user);
     return task.user;
    }

    public static void main(String[] args) {
        List<List<Integer>> listOfTask = new ArrayList<>();
      int arr[][] =  {{1, 101, 10}, {2, 102, 20}, {3, 103, 15}};
        for(int i = 0; i<arr.length;i++){
            List<Integer> list = new ArrayList<>();
            list.add(arr[i][0]);
            list.add(arr[i][1]);
            list.add(arr[i][2]);
            listOfTask.add(list);
        }
        TaskManager taskManager = new TaskManager(listOfTask);
        taskManager.add(4, 104, 5); // Adds task 104 with priority 5 for User 4.
        taskManager.edit(102, 8); // Updates priority of task 102 to 8.
        taskManager.execTop(); // return 3. Executes task 103 for User 3.
        taskManager.remove(101); // Removes task 101 from the system.
        taskManager.add(5, 105, 15); // Adds task 105 with priority 15 for User 5.
        taskManager.execTop(); // return 5. Executes task 105 for User 5.
    }
}

class Task {
    int user;
    int task;
    int priority;
    Task(int user, int task, int priority){
        this.task = task;
        this.user = user;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Task{" +
                "user=" + user +
                ", task=" + task +
                ", priority=" + priority +
                '}';
    }
}




//Design Task Manager
//
//There is a task management system that allows users to manage their tasks, each associated with a priority.
//The system should efficiently handle adding, modifying, executing, and removing tasks.
//
//Implement the TaskManager class:
//
//        `TaskManager(List<List<Integer>> tasks)` initializes the task manager with a list of user-task-priority triples. Each element in the input list is of the form [userId, taskId, priority], which adds a task to the specified user with the given priority.
//
//        `void add(int userId, int taskId, int priority)` adds a task with the specified taskId and priority to the user with userId. It is guaranteed that taskId does not exist in the system.
//
//`void edit(int taskId, int newPriority)` updates the priority of the existing taskId to newPriority. It is guaranteed that taskId exists in the system.
//
//`void remove(int taskId)` removes the task identified by taskId from the system. It is guaranteed that taskId exists in the system.
//
//`int execTop()` executes the task with the highest priority across all users.
//If there are multiple tasks with the same highest priority, execute the one with the highest taskId.
//        After executing, the taskId is removed from the system.
//Return the userId associated with the executed task.
//If no tasks are available, return -1.
//
//Note that a user may be assigned multiple tasks.
//
//100000
//
//        []
//Explanation
//
//TaskManager taskManager = new TaskManager([[1, 101, 10], [2, 102, 20], [3, 103, 15]]); // Initializes with three tasks for Users 1, 2, and 3.
//        taskManager.add(4, 104, 5); // Adds task 104 with priority 5 for User 4.
//taskManager.edit(102, 8); // Updates priority of task 102 to 8.
//taskManager.execTop(); // return 3. Executes task 103 for User 3.
//taskManager.rmv(101); // Removes task 101 from the system.
//taskManager.add(5, 105, 15); // Adds task 105 with priority 15 for User 5.
//taskManager.execTop(); // return 5. Executes task 105 for User 5.
//
//
//Hashmap<>. taskId , int[]{userId, priority}
//
//
//

