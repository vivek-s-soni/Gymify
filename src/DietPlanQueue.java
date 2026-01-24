
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class DietPlanQueue {
    private DietPlan[] queue;
    private int rear;
    private int front;
    private int capacity;

    public DietPlanQueue(int capacity) {
        this.capacity = capacity;
        queue = new DietPlan[capacity];
        rear = -1;
        front=-1;
    }

    // Enqueue a diet plan
    public void enqueue(DietPlan plan) {
        if (isFull()) {
            System.out.println(" Queue is full. Cannot add more diet plans.");
            return;
        }
        checkFrontRear();
        queue[rear] = plan;
        rear++;

    }


    public void displayByDay(String day) {
        if (isEmpty()) {
            System.out.println("ℹ️ No diet plans to display.");
            return;
        }

        boolean found = false;
        System.out.println("\n════════ Diet Plans for " + day + " ════════");

        for (int i = front; i < rear; i++) {
            if (queue[i].getDay().equalsIgnoreCase(day)) {
                DietPlan plan = queue[i];
                System.out.println("🍽 " + plan.getMeal());
                System.out.println("   • Dish: " + plan.getDishName());
                System.out.println("   • Calories: " + plan.getCalories() + " kcal");
                System.out.println("   • Protein: " + plan.getProtein() + "g");
                System.out.println("   • Recipe: " + plan.getRecipe());
                System.out.println("----------------------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println(" No diet plan found for " + day);
        }
    }


    public boolean isFull() {
        return rear == capacity;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return rear == -1;
    }
    public void checkFrontRear(){
        if (front==-1&&rear==-1){
            front=0;
            rear=0;
        }
    }


    public void saveToFile(String fileName) {
        if (isEmpty()) {
            System.out.println("ℹ️ No diet plans to save.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("══════════ Diet Plans ══════════\n\n");

            for (int i = front; i < rear; i++) {
                DietPlan plan = queue[i];
                writer.write("📅 Day: " + plan.getDay() + "\n");
                writer.write("🍽 Meal: " + plan.getMeal() + "\n");
                writer.write("   • Dish: " + plan.getDishName() + "\n");
                writer.write("   • Calories: " + plan.getCalories() + " kcal\n");
                writer.write("   • Protein: " + plan.getProtein() + " g\n");
                writer.write("   • Recipe: " + plan.getRecipe() + "\n");
                writer.write("----------------------------------\n");
            }

            System.out.println("✅ Diet plans saved successfully into " + fileName);
            File file = new File(fileName);
            System.out.println("📂 Path where diet plan is saved: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Error writing to file: " + e.getMessage());
        }
    }


}
