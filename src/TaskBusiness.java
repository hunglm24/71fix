
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class TaskBusiness {

    private final ArrayList<Task> taskList;
    private int lastId = 0;

    public TaskBusiness() {
        taskList = new ArrayList<>();
    }

    // ===== Generate ID chuẩn =====
    public int getNextId() {
        return ++lastId;
    }

    // ===== Check overlap =====
   private boolean isDuplicate(Task newTask) {
        for (Task t : taskList) {
            if (t.getDate().equals(newTask.getDate()) &&
                t.getAssignee().equalsIgnoreCase(newTask.getAssignee())) {

                if (newTask.getPlanFrom()< t.getPlanTo()&&
                    newTask.getPlanTo() > t.getPlanFrom()) {
                    return true;
                }
            }
        }
        return false;
    }

    // ===== Add Task =====
    public int addTask(String taskTypeID, String requirementName, String date,
            String planFrom, String planTo,
            String assignee, String reviewer) throws Exception {

        try {
            int typeID = Integer.parseInt(taskTypeID);
            double from = Double.parseDouble(planFrom);
            double to = Double.parseDouble(planTo);

            ValidationUtils.checkEmpty(taskTypeID, "Type");
            ValidationUtils.checkEmpty(requirementName, "Name");
            ValidationUtils.checkEmpty(date, "Date");
            ValidationUtils.checkEmpty(planFrom, "From");
            ValidationUtils.checkEmpty(planTo, "To");
            ValidationUtils.checkEmpty(assignee, "Assignee");
            ValidationUtils.checkEmpty(reviewer, "Reviewer");

            // Check overlap
           

            // Create Task (FIX truyền Date)
            Task t = new Task(getNextId(), typeID, requirementName, date, from, to, assignee, reviewer);
             if (isDuplicate(t)) {
            throw new Exception("Task overlap!");
        }
            
            taskList.add(t);

            return t.getId();

        } catch (NumberFormatException e) {
            throw new Exception("Number format error: " + e.getMessage());
        }
    }

    // ===== Delete =====
    public void deleteTask(int id) throws Exception {
        if (taskList.isEmpty()) {
            throw new Exception("List is empty.");
        }

        boolean removed = taskList.removeIf(t -> t.getId() == id);

        if (!removed) {
            throw new Exception("Task ID not found.");
        }
    }

    // ===== Get Data =====
    public ArrayList<Task> getDataTasks() {
        return new ArrayList<>(taskList);
    }

    public boolean isEmpty() {
        return taskList.isEmpty();
    }

}
