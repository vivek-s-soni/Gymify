import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WorkoutPlanQueue {
    private WorkoutPlan[] queue;
    private int rear;
    private int front;
    private int capacity;

    public WorkoutPlanQueue(int capacity) {
        this.capacity = capacity;
        this.queue = new WorkoutPlan[capacity];
        this.rear = -1;
        this.front=-1;
    }

    public void enqueue(WorkoutPlan plan) {
        if (isFull()) {
            System.out.println("Workout queue is full. Cannot add more plans.");
            return;
        }
        checkFrontRear();
        queue[rear] = plan;
        rear++;
    }

    public void displayByDay(String day) {
        if (isEmpty()) {
            System.out.println("ℹ️ No workout plans to display.");
            return;
        }

        boolean found = false;
        System.out.println("\n════════ Workout Plan for " + day + " ════════");

        for (int i = front; i < rear; i++) {
            if (queue[i].getDay().equalsIgnoreCase(day)) {
                WorkoutPlan plan = queue[i];
                System.out.println("🏋️ " + plan.getExerciseName());
                System.out.println("   • Sets: " + plan.getSets());
                System.out.println("   • Reps: " + plan.getReps());
                System.out.println("   • Time: " + plan.getTime() + " min");
                System.out.println("   • Description: " + plan.getDescription());
                System.out.println("----------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println(" No workout plan found for " + day);
        }
    }

    public void saveToFile(String filename) {
        if (isEmpty()) {
            System.out.println("⚠️ No workout plans to save.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("══════════ Workout Plans ══════════\n\n");

            for (int i = front; i < rear; i++) {
                WorkoutPlan plan = queue[i];
                writer.write("Day: " + plan.getDay() + "\n");
                writer.write("🏋️ Exercise: " + plan.getExerciseName() + "\n");
                writer.write("   • Sets: " + plan.getSets() + "\n");
                writer.write("   • Reps: " + plan.getReps() + "\n");
                writer.write("   • Time: " + plan.getTime() + " min\n");
                writer.write("   • Description: " + plan.getDescription() + "\n");
                writer.write("----------------------------------\n");
            }

            System.out.println("✅ Workout plans saved successfully to " + filename);
            File file = new File(filename);
            System.out.println("📂 Path where Workout plan is saved: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Error saving workout plans: " + e.getMessage());
        }
    }

    public boolean isFull() {
        return rear == capacity;
    }
    public boolean isEmpty() {
        return rear == -1;
    }
    public void checkFrontRear(){
        if (front==-1&&rear==-1){
            front=0;
            rear=0;
        }
    }
}
