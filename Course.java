public class CampusLifeApp {

    public static void main(String[] args) {

        Course oop = new Course("OOP", "Dr. Lee", 6);
        Course math = new Course("Discrete Math", "Dr. Smith", 3);

        PlanItem[] items = new PlanItem[] {
                new Assignment("Lab 2", oop, 3, 1),
                new Assignment("Project", oop, 10, 5),
                new ExamPreparation("Midterm Prep", math, 8, 2),
                new ClubEvent("Chess Club Meeting", 0, 1)
        };

        System.out.println("=== ALL PLAN ITEMS ===");
        for (PlanItem item : items) {
            System.out.println(item + (item.isUrgent() ? "  <-- URGENT" : ""));
        }

        double remainingHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                remainingHours += item.getEstimatedHours();
            }
        }

        System.out.println("\nTotal remaining hours: " + remainingHours);

        System.out.println("\n=== MARK ONE AS COMPLETED ===");
        items[0].markCompleted();
        System.out.println(items[0]);

        remainingHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                remainingHours += item.getEstimatedHours();
            }
        }

        System.out.println("New remaining hours: " + remainingHours);
    }
}

abstract class PlanItem {

    protected String title;
    protected int estimatedHours;
    protected int daysUntil;
    protected boolean completed;

    public PlanItem(String title, int estimatedHours, int daysUntil) {
        this.title = title;
        this.estimatedHours = estimatedHours;
        this.daysUntil = daysUntil;
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public int getDaysUntil() {
        return daysUntil;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void markCompleted() {
        completed = true;
    }

    public boolean isUrgent() {
        return daysUntil <= 2 && !completed;
    }

    public String toString() {
        return getClass().getSimpleName() +
                "{title='" + title +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntil +
                ", completed=" + completed + "}";
    }
}

class Assignment extends PlanItem {

    private Course course;

    public Assignment(String title, Course course, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
        this.course = course;
    }

    @Override
    public boolean isUrgent() {
        return super.isUrgent();
    }

    @Override
    public String toString() {
        return "Assignment{title='" + title +
                "', course='" + course.getName() +
                "', estHours=" + estimatedHours +
                ", dueIn=" + daysUntil +
                ", completed=" + completed + "}";
    }
}

class ExamPreparation extends PlanItem {

    private Course course;

    public ExamPreparation(String title, Course course, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
        this.course = course;
    }

    @Override
    public boolean isUrgent() {
        // Экзамен считаем срочным раньше (≤3 дня)
        return daysUntil <= 3 && !completed;
    }

    @Override
    public String toString() {
        return "ExamPrep{title='" + title +
                "', course='" + course.getName() +
                "', hours=" + estimatedHours +
                ", examIn=" + daysUntil +
                ", completed=" + completed + "}";
    }
}

class ClubEvent extends PlanItem {

    public ClubEvent(String title, int estimatedHours, int daysUntil) {
        super(title, estimatedHours, daysUntil);
    }

    @Override
    public boolean isUrgent() {
        // Клубное событие срочно только если сегодня
        return daysUntil == 0 && !completed;
    }

    @Override
    public String toString() {
        return "ClubEvent{title='" + title +
                "', happensIn=" + daysUntil +
                ", completed=" + completed + "}";
    }
}

class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() {
        return name;
    }
}