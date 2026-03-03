import java.util.*;

class Course {
    private String name;
    private String instructor;
    private int credits;

    public Course(String name, String instructor, int credits) {
        this.name = name;
        this.instructor = instructor;
        this.credits = credits;
    }

    public String getName() { return name; }
    public String getInstructor() { return instructor; }
    public int getCredits() { return credits; }

    public String toString() {
        return "Course{name='" + name + "', instructor='" + instructor + "', credits=" + credits + "}";
    }
}

abstract class PlanItem {
    protected String title;
    protected Course course;
    protected int estimatedHours;
    protected int daysUntilDue;
    protected boolean completed;

    public PlanItem(String title, Course course, int estimatedHours, int daysUntilDue) {
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.completed = false;
    }

    public String getTitle() { return title; }
    public Course getCourse() { return course; }
    public int getEstimatedHours() { return estimatedHours; }
    public int getDaysUntilDue() { return daysUntilDue; }
    public boolean isCompleted() { return completed; }

    public void markCompleted() {
        this.completed = true;
    }

    public boolean isUrgent() {
        return daysUntilDue <= 2 && !completed;
    }

    public abstract String getType();
    public abstract String getDetails();

    public String toString() {
        return getType() + "{title='" + title + "', course='" + course.getName() +
                "', estHours=" + estimatedHours + ", dueIn=" + daysUntilDue +
                ", completed=" + completed + getDetails() + "}";
    }
}

class AssignmentTask extends PlanItem {
    public AssignmentTask(String title, Course course, int estimatedHours, int daysUntilDue) {
        super(title, course, estimatedHours, daysUntilDue);
    }

    public String getType() {
        return "AssignmentTask";
    }

    public String getDetails() {
        return "";
    }
}

class ExamPreparation extends PlanItem {
    private int difficulty;

    public ExamPreparation(String title, Course course, int estimatedHours, int daysUntilDue, int difficulty) {
        super(title, course, estimatedHours, daysUntilDue);
        this.difficulty = difficulty;
    }

    public String getType() {
        return "ExamPreparation";
    }

    public boolean isUrgent() {
        if (completed) return false;
        // Для экзаменов своя логика срочности
        return daysUntilDue <= 3 && !completed;
    }

    public String getDetails() {
        return ", difficulty=" + difficulty;
    }
}

class ClubEvent extends PlanItem {
    private String location;

    public ClubEvent(String title, Course course, int estimatedHours, int daysUntilDue, String location) {
        super(title, course, estimatedHours, daysUntilDue);
        this.location = location;
    }

    public String getType() {
        return "ClubEvent";
    }

    public boolean isUrgent() {
        if (completed) return false;
        // Для мероприятий своя логика
        return daysUntilDue <= 1 && !completed;
    }

    public String getDetails() {
        return ", location='" + location + "'";
    }
}

class StudySession {
    private Course course;
    private int minutes;

    public StudySession(Course course, int minutes) {
        this.course = course;
        this.minutes = minutes;
    }

    public Course getCourse() { return course; }
    public int getMinutes() { return minutes; }

    public double hours() {
        return minutes / 60.0;
    }

    public String toString() {
        return "StudySession{course='" + course.getName() + "', minutes=" + minutes + "}";
    }
}

public class CampusLifeApp {
    public static void main(String[] args) {
        Course oop = new Course("OOP", "Dr. OOP", 6);
        Course discreteMath = new Course("Discrete Math", "Ms. BallerinoCappuccino", 3);
        Course english = new Course("English", "Mr. Skibidi", 3);

        List<PlanItem> items = new ArrayList<>();

        items.add(new AssignmentTask("Lab 2", oop, 3, 1));
        items.add(new AssignmentTask("Final Project", oop, 10, 5));
        items.add(new AssignmentTask("Homework 3", discreteMath, 4, 0));
        items.add(new AssignmentTask("Proof Assignment", discreteMath, 5, 2));
        items.add(new AssignmentTask("HW 1", english, 6, 3));
        items.add(new AssignmentTask("Group Project", english, 2, 1));

        items.add(new ExamPreparation("Midterm Exam", oop, 15, 14, 4));
        items.add(new ExamPreparation("Final Exam", discreteMath, 20, 30, 5));
        items.add(new ExamPreparation("Quiz", english, 3, 3, 2));

        items.add(new ClubEvent("Hackathon", oop, 8, 7, "Main Hall"));
        items.add(new ClubEvent("Chess Tournament", discreteMath, 4, 1, "Room 101"));
        items.add(new ClubEvent("Movie Night", english, 3, 2, "Auditorium"));

        List<StudySession> sessions = new ArrayList<>();
        sessions.add(new StudySession(oop, 90));
        sessions.add(new StudySession(oop, 120));
        sessions.add(new StudySession(discreteMath, 60));
        sessions.add(new StudySession(discreteMath, 75));
        sessions.add(new StudySession(english, 45));

        System.out.println("CAMPUSLIFE PLANNER");

        System.out.println("\ncourses:");
        System.out.println("____________________________________________");
        System.out.println("  " + oop);
        System.out.println("  " + discreteMath);
        System.out.println("  " + english);

        System.out.println("\nall items (urgent marked with *):");
        System.out.println("____________________________________________");
        for (PlanItem item : items) {
            System.out.print("  " + item);
            if (item.isUrgent()) {
                System.out.print(" * (due in " + item.getDaysUntilDue() + " days)");
            }
            System.out.println();
        }

        System.out.println("\ntotal remaining hours:");
        System.out.println("____________________________________________");
        int totalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                totalHours += item.getEstimatedHours();
            }
        }
        System.out.println("  Total: " + totalHours + " hours");

        System.out.println("\nstudy time per course:");
        System.out.println("____________________________________________");
        Map<String, Double> studyTime = new HashMap<>();
        for (StudySession s : sessions) {
            String courseName = s.getCourse().getName();
            studyTime.put(courseName, studyTime.getOrDefault(courseName, 0.0) + s.hours());
        }
        for (Map.Entry<String, Double> entry : studyTime.entrySet()) {
            System.out.printf("  %-15s: %.1f hours\n", entry.getKey(), entry.getValue());
        }

        System.out.println("\nmarking completed item:");
        System.out.println("____________________________________________");
        PlanItem completed = items.get(2); // Homework 3
        System.out.println("  Before: " + completed.getTitle() + " (" + completed.getEstimatedHours() + " hours)");
        completed.markCompleted();
        System.out.println("  After: COMPLETED");

        System.out.println("\nrecalculating remaining houres:" );
        System.out.println("____________________________________________");
        int newTotalHours = 0;
        for (PlanItem item : items) {
            if (!item.isCompleted()) {
                newTotalHours += item.getEstimatedHours();
            }
        }
        System.out.println("  Before: " + totalHours + " hours");
        System.out.println("  After: " + newTotalHours + " hours");
        System.out.println("  Saved: " + (totalHours - newTotalHours) + " hours");

        System.out.println("\nmost urgent item:");
        System.out.println("____________________________________________");
        PlanItem mostUrgent = null;
        int minDays = 666;
        for (PlanItem item : items) {
            if (!item.isCompleted() && item.isUrgent() && item.getDaysUntilDue() < minDays) {
                minDays = item.getDaysUntilDue();
                mostUrgent = item;
            }
        }
        if (mostUrgent != null) {
            System.out.println("  " + mostUrgent);
        }

        System.out.println("\nstatistics by type:");
        System.out.println("____________________________________________");
        int assignments = 0, exams = 0, events = 0;
        int assignHours = 0, examHours = 0, eventHours = 0;

        for (PlanItem item : items) {
            if (item instanceof AssignmentTask) {
                assignments++;
                if (!item.isCompleted()) assignHours += item.getEstimatedHours();
            } else if (item instanceof ExamPreparation) {
                exams++;
                if (!item.isCompleted()) examHours += item.getEstimatedHours();
            } else if (item instanceof ClubEvent) {
                events++;
                if (!item.isCompleted()) eventHours += item.getEstimatedHours();
            }
        }

        System.out.println("  Assignments    : " + assignments + " items, " + assignHours + " hours left");
        System.out.println("  Exam Prep      : " + exams + " items, " + examHours + " hours left");
        System.out.println("  Club Events    : " + events + " items, " + eventHours + " hours left");

        System.out.println("\nsummary:");
        System.out.println("____________________________________________");
        System.out.println("  Total courses: 3");
        System.out.println("  Total items: " + items.size());
        System.out.println("  Completed: " + countCompleted(items));
        System.out.println("  Urgent: " + countUrgent(items));
        System.out.println("  Study sessions: " + sessions.size());
    }

    private static int countCompleted(List<PlanItem> items) {
        int count = 0;
        for (PlanItem item : items) {
            if (item.isCompleted()) count++;
        }
        return count;
    }

    private static int countUrgent(List<PlanItem> items) {
        int count = 0;
        for (PlanItem item : items) {
            if (item.isUrgent()) count++;
        }
        return count;
    }
}