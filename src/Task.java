import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Task {
    private int id;
    private int taskTypeID;
    private String requirementName;
    private String date;
    private double planFrom;
    private double planTo;
    private String assignee;
    private String reviewer;

    public Task() {
    }

    public Task(int id, int taskTypeID, String requirementName, String date, 
                double planFrom, double planTo, String assignee, String reviewer) throws Exception {
        this.id = id;
        setTaskTypeID(taskTypeID);
        setRequirementName(requirementName);
        setDate(date); // Validate and set Date
        setPlanFrom(planFrom);
        setPlanTo(planTo); // Validate logical time
        setAssignee(assignee);
        setReviewer(reviewer);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id >= 1) {
            this.id = id;
        } else {
            throw new IllegalArgumentException("Age must be between 18 and 50.");
        }
    }

    public int getTaskTypeID() {
        return taskTypeID;
    }

    public void setTaskTypeID(int taskTypeID) throws Exception {
        if (taskTypeID < 1 || taskTypeID > 4) throw new Exception("Type must be 1-4");
        this.taskTypeID = taskTypeID;
    }

    public String getRequirementName() {
        return requirementName;
    }

    public void setRequirementName(String requirementName) throws Exception {
         ValidationUtils.checkEmpty(requirementName, "Name");
        this.requirementName = requirementName.trim();
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) throws Exception {
        String valid = ValidationUtils.validateDate(date, "dd-MM-yyyy");
        ValidationUtils.checkNotFutureDate(valid, "dd-MM-yyyy");
        this.date = valid;
    }

    public double getPlanFrom() {
        return planFrom;
    }

    public void setPlanFrom(double planFrom) throws Exception {
        ValidationUtils.checkRange(planFrom, 8, 17.5, "From");
        ValidationUtils.checkHalfHour(planFrom, "From");

        if (this.planTo != 0 && planFrom >= this.planTo) {
            throw new Exception("From must < To");
        }
        this.planFrom = planFrom;
    }

    public double getPlanTo() {
        return planTo;
    }

    public void setPlanTo(double planTo) throws Exception {
        ValidationUtils.checkRange(planTo, 8, 17.5, "To");
        ValidationUtils.checkHalfHour(planTo, "To");

        if (this.planFrom != 0 && planTo <= this.planFrom) {
            throw new Exception("To must > From");
        }
        this.planTo = planTo;
    }

    public String getAssignee() {
        return assignee;
    }

    public void setAssignee(String assignee) throws Exception {
       ValidationUtils.checkEmpty(assignee, "Assignee");
        this.assignee = assignee.trim();
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) throws Exception {
        ValidationUtils.checkEmpty(reviewer, "Reviewer");
        this.reviewer = reviewer.trim();
    }

    public String getTaskTypeName() {
        switch (taskTypeID) {
            case 1: return "Code";
            case 2: return "Test";
            case 3: return "Design";
            case 4: return "Review";
            default: return "Unknown";
        }
    }

    @Override
    public String toString() {
        double time = planTo - planFrom;
        return String.format("%-5d %-15s %-10s %-15s %-5.1f %-15s %-15s",
                id, requirementName, getTaskTypeName(), date, time, assignee, reviewer);
    }
}