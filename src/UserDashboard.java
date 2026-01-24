
import java.io.*;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;
import java.util.Scanner;

public class UserDashboard {
    static void dashboard(User user) throws Exception {
        try {
            Scanner scanner = new Scanner(System.in);
            System.out.println("╔══════════════════════╗");
            System.out.println("║    WELCOME TO        ║");
            System.out.println("║       GYMIFY         ║");
            System.out.println("╚══════════════════════╝\n\n");
            boolean flag = true;
            while (flag) {
                System.out.println("\nChoose an option:");
                System.out.println("1. Your Profile");
                System.out.println("2. Renew Membership");
                System.out.println("3. Progress Tracker");
                System.out.println("4. Muscle Mode");
                System.out.println("5. Fitness Tracker");
                System.out.println("6. Protein Calculator");
                System.out.println("7. Daily Tasks");
                System.out.println("8. View Diet Plans");
                System.out.println("9. View Workout Plans");
                System.out.println("10. Download Invoice");
                System.out.println("11. Logout");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        yourProfile(user);
                        break;
                    case 2:
                        renewMembership(user);
                        break;
                    case 3:
                        new GymifyDB().showProgressTracker(user);
                        break;
                    case 4:
                        new GymifyDB().MuscleMapFetch();

                        break;
                    case 5:
                        FitnessTracker(user);

                        break;
                    case 6:
                        ProteinCalculator(user);

                        break;
                    case 7:
                        new GymifyDB().logDailyTask(user);
                        break;
                    case 8:
                        DietPlan(user);
                        break;
                    case 9:
                        WorkoutPlan(user);
                        break;
                    case 10:
                        downloadInvoice(user);
                        break;
                    case 11:
                        System.out.println("Logging out...");
                        flag = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }

    static void yourProfile(User user) throws Exception {
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("\n═════════ YOUR PROFILE ═════════");
                System.out.println(user.toString());
                System.out.println("════════════════════════════════");

                System.out.println("\nWhat would you like to do?");
                System.out.println("1. Update Name");
                System.out.println("2. Update Age");
                System.out.println("3. Update Gender");
                System.out.println("4. Update Height");
                System.out.println("5. Update Weight");
                System.out.println("6. Update Phone Number");
                System.out.println("7. Update Address");
                System.out.println("8. Back to Dashboard");

                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter new name: ");
                        String name = scanner.nextLine().trim();
                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                        } else {
                            user.setName(name);
                        }
                        break;

                    case 2:
                        System.out.print("Enter new age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        if (age < 0) {
                            System.out.println("Age cannot be negative.");
                        } else {
                            user.setAge(age);
                        }
                        break;

                    case 3:
                        System.out.print("Enter new gender (Male/Female/Other): ");
                        String gender = scanner.nextLine().trim().toLowerCase();
                        if (!gender.equals("male") && !gender.equals("female") && !gender.equals("other")) {
                            System.out.println("Invalid gender. Please enter Male, Female, or Other.");
                        } else {
                            user.setGender(gender);
                        }
                        break;

                    case 4:
                        System.out.print("Enter new height (in cm): ");
                        float height = scanner.nextFloat();
                        scanner.nextLine();
                        if (height <= 0) {
                            System.out.println("Height must be greater than zero.");
                        } else {
                            user.setHeight(height);
                            System.out.println("BMI updated: " + user.getbmi());
                        }
                        break;

                    case 5:
                        System.out.print("Enter new weight (in kg): ");
                        float weight = scanner.nextFloat();
                        scanner.nextLine();
                        if (weight <= 0) {
                            System.out.println("Weight must be greater than zero.");
                        } else {
                            user.setWeight(weight);
                            System.out.println("BMI updated: " + user.getbmi());
                        }
                        break;

                    case 6:
                        System.out.print("Enter new phone number (10 digits): ");
                        String phone = scanner.nextLine().trim();
                        if (phone.length() != 10 || !phone.chars().allMatch(Character::isDigit)) {
                            System.out.println("Phone number must be exactly 10 digits and numeric.");
                        } else {
                            user.setUphone(phone);
                        }
                        break;

                    case 7:
                        System.out.print("Enter new address: ");
                        String address = scanner.nextLine().trim();
                        if (address.isEmpty()) {
                            System.out.println("Address cannot be empty.");
                        } else {
                            user.setUserAddress(address);
                        }
                        break;

                    case 8:
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }

                new GymifyDB().updateUserProfileInDB(user);
                System.out.println("Profile updated successfully.");
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }

    static void renewMembership(User user) throws Exception {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("\nYour Current Membership:");
            System.out.println("Type: " + user.getMembershipType());
            System.out.println("Status: " + user.getMembershipStatus());
            System.out.println("Ends on: " + user.getMembershipEndDate());

            System.out.println("\nChoose new membership type:");
            System.out.println("1. Silver (3 months) - ₹3000");
            System.out.println("2. Gold (6 months)   - ₹6000");
            System.out.println("3. Diamond (12 months) - ₹12000");
            System.out.println("4. Return to dashboard");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            String newType;
            double newPrice;

            switch (choice) {
                case 1:
                    newType = "Silver";
                    newPrice = 3000.0;
                    break;
                case 2:
                    newType = "Gold";
                    newPrice = 6000.0;
                    break;
                case 3:
                    newType = "Diamond";
                    newPrice = 12000.0;
                    break;
                case 4:
                    return;
                default:
                    System.out.println(" Invalid choice.");
                    return;
            }

            LocalDate startDate = LocalDate.now();
            user.setMembershipType(newType);
            user.setPrice(newPrice);
            user.setMembershipStartDate(startDate);
            user.setMembershipStatus("Active");
            user.updateMembershipEndDate(startDate, newType);
            new GymifyDB().updateMembershipInDB(user);
            System.out.println("\nMembership Renewed Successfully!");
            System.out.println("New Plan: " + newType);
            System.out.println("Start Date: " + startDate);
            System.out.println("End Date: " + user.getMembershipEndDate());
            System.out.println("Price: ₹" + newPrice);
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }

    static void DietPlan(User user) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Ask user for diet preference
        try {
            System.out.println("\nEnter your diet preference:");
            System.out.println("1. Vegetarian");
            System.out.println("2. Non-Vegetarian");
            System.out.println("3. Vegan");
            System.out.println("4. Return to dashboard");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            String dietType;
            switch (choice) {
                case 1:
                    dietType = "Vegetarian";
                    break;
                case 2:
                    dietType = "Non-vegetarian";
                    break;
                case 3:
                    dietType = "Vegan";
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice! Defaulting to 'vegetarian'.");
                    dietType = "Vegetarian";
            }

            // Get disease and goal from user object
            String disease = user.getDisease().equalsIgnoreCase("yes") ? user.getDiseaseType() : "General";
            String goal = user.getGoal().toLowerCase();  // lose/gain/maintain

            System.out.println("\nFetching diet plan for:");
            System.out.println("Diet: " + dietType);
            System.out.println("Disease: " + disease);
            System.out.println("Goal: " + goal);

            DietPlanQueue queue = new GymifyDB().loadDietPlans(dietType, disease, goal);

            if (queue.isEmpty()) {
                System.out.println(" No diet plan found for your profile.");
            } else {
                queue.displayByDay("Monday");
                queue.displayByDay("Tuesday");
                queue.displayByDay("Wednesday");
                queue.displayByDay("Thursday");
                queue.displayByDay("Friday");
                queue.displayByDay("Saturday");
                queue.displayByDay("Sunday");

                System.out.println("Do you want to download dietplan\n1.yes\n2.no");
                int choice_ = scanner.nextInt();
                if (choice_ == 1) {
                    queue.saveToFile("DietPlan_for_" + user.getName() + user.getUserId() + ".txt");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");

        }
    }

    static void WorkoutPlan(User user) throws Exception {
        String goal = user.getGoal().toLowerCase();
        String level = user.getLevel().toLowerCase();
        String disease = user.getDisease().equalsIgnoreCase("yes") ? user.getDiseaseType() : "general";

        try {
            System.out.println("\nFetching workout plan for:");
            System.out.println("Goal: " + goal);
            System.out.println("Level: " + level);
            System.out.println("Disease: " + disease);


            WorkoutPlanQueue queue = new GymifyDB().loadWorkoutPlans(goal, level, disease);
            Scanner scanner = new Scanner(System.in);
            if (queue.isEmpty()) {
                System.out.println("No workout plan found for your profile.");
            } else {
                queue.displayByDay("Monday");
                queue.displayByDay("Tuesday");
                queue.displayByDay("Wednesday");
                queue.displayByDay("Thursday");
                queue.displayByDay("Friday");
                queue.displayByDay("Saturday");
                queue.displayByDay("Sunday");
                System.out.println("Do you want to download dietplan\n1.yes\n2.no");
                int choice_ = scanner.nextInt();
                if (choice_ == 1) {
                    queue.saveToFile("WorkoutPlan_for_" + user.getName() + user.getUserId() + ".txt");
                }
            }
        } catch (SQLException e) {
            System.out.println("Enter valid inputs!");
        }
    }

    static void FitnessTracker(User user) throws Exception {
        float weight = user.getWeight(); // kg
        float height = user.getHeight(); // cm
        int age = user.getAge();
        String gender = user.getGender().toLowerCase();

        double bmi = user.getbmi();

        // Lean Body Mass (Boer formula)
        double lbm = gender.equals("male")
                ? (0.407 * weight) + (0.267 * height) - 19.2
                : (0.252 * weight) + (0.473 * height) - 48.3;

        // Body fat percentage (Deurenberg formula)
        int genderFlag = gender.equals("male") ? 1 : 0;
        double bfPercent = (1.20 * bmi) + (0.23 * age) - (10.8 * genderFlag) - 5.4;
        double fatMass = (bfPercent / 100.0) * weight;

        // Bone Mass (approx. 4% of weight)
        double boneMass = weight * 0.04;

        // Water weight estimate
        double waterWeight = gender.equals("male") ? (0.6 * weight) : (0.5 * weight);

        // Muscle mass approx
        double muscleMass = lbm - boneMass;

        System.out.println("\n═════ Fitness Tracker ═════");

        // BMI (Ideal ~22)
        String bmiMsg = (bmi < 18.5) ? "(Low, Ideal ~22)" :
                (bmi > 25) ? "(High, Ideal ~22)" :
                        "(Perfect)";
        System.out.printf("BMI: %.2f %s\n", bmi, bmiMsg);

        // Body Fat % (Ideal ~15% male, ~22% female)
        double idealBF = gender.equals("male") ? 15 : 22;
        String bfMsg = (bfPercent < idealBF - 5) ? "(Low, Ideal ~" + idealBF + "%)" :
                (bfPercent > idealBF + 5) ? "(High, Ideal ~" + idealBF + "%)" :
                        "(Perfect)";
        System.out.printf("Body Fat%%: %.2f%% %s\n", bfPercent, bfMsg);

        // Fat Mass (Ideal based on BF%)
        double idealFatMass = (idealBF / 100.0) * weight;
        String fatMassMsg = (fatMass < idealFatMass - 2) ? "(Low, Ideal ~" + String.format("%.1f", idealFatMass) + " kg)" :
                (fatMass > idealFatMass + 2) ? "(High, Ideal ~" + String.format("%.1f", idealFatMass) + " kg)" :
                        "(Perfect)";
        System.out.printf("Fat Mass: %.2f kg %s\n", fatMass, fatMassMsg);

        // Lean Body Mass (Ideal = Weight - Ideal Fat Mass)
        double idealLBM = weight - idealFatMass;
        String lbmMsg = (lbm < idealLBM - 2) ? "(Low, Ideal ~" + String.format("%.1f", idealLBM) + " kg)" :
                (lbm > idealLBM + 2) ? "(High, Ideal ~" + String.format("%.1f", idealLBM) + " kg)" :
                        "(Perfect)";
        System.out.printf("Lean Body Mass: %.2f kg %s\n", lbm, lbmMsg);

        // Muscle Mass (Ideal ~50% male, ~42% female of weight)
        double idealMuscle = gender.equals("male") ? weight * 0.50 : weight * 0.42;
        String muscleMsg = (muscleMass < idealMuscle - 2) ? "(Low, Ideal ~" + String.format("%.1f", idealMuscle) + " kg)" :
                (muscleMass > idealMuscle + 2) ? "(High, Ideal ~" + String.format("%.1f", idealMuscle) + " kg)" :
                        "(Perfect)";
        System.out.printf("Muscle Mass: %.2f kg %s\n", muscleMass, muscleMsg);

        // Bone Mass (Ideal ~4% male, ~3.5% female of weight)
        double idealBone = gender.equals("male") ? weight * 0.04 : weight * 0.035;
        String boneMsg = (boneMass < idealBone - 0.5) ? "(Low, Ideal ~" + String.format("%.1f", idealBone) + " kg)" :
                (boneMass > idealBone + 0.5) ? "(High, Ideal ~" + String.format("%.1f", idealBone) + " kg)" :
                        "(Perfect)";
        System.out.printf("Bone Mass: %.2f kg %s\n", boneMass, boneMsg);

        // Water Weight (Ideal ~60% male, ~50% female of weight)
        double idealWater = gender.equals("male") ? weight * 0.6 : weight * 0.5;
        String waterMsg = (waterWeight < idealWater - 2) ? "(Low, Ideal ~" + String.format("%.1f", idealWater) + " kg)" :
                (waterWeight > idealWater + 2) ? "(High, Ideal ~" + String.format("%.1f", idealWater) + " kg)" :
                        "(Perfect)";
        System.out.printf("Water Weight: %.2f kg %s\n", waterWeight, waterMsg);

        System.out.println("═══════════════════════════\n");

        new GymifyDB().insertFitnessTracking(user, bmi, bfPercent, fatMass, lbm, muscleMass, boneMass, waterWeight);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Would you like to download this report?\n1.yes\n2.no: ");
        int input = scanner.nextInt();

        if (input==1) {
            try {
                FileWriter writer = new FileWriter("FitnessReport_" + user.getUserId() + ".txt");
                writer.write("===== Fitness Report =====\n");
                writer.write("Name: " + user.getName() + "\n");
                writer.write("Age: " + user.getAge() + "\n");
                writer.write("Gender: " + user.getGender() + "\n");
                writer.write("Height: " + user.getHeight() + " cm\n");
                writer.write("Weight: " + user.getWeight() + " kg\n\n");
                writer.write(String.format("BMI: %.2f %s\n", bmi, bmiMsg));
                writer.write(String.format("Body Fat%%: %.2f%% %s\n", bfPercent, bfMsg));
                writer.write(String.format("Fat Mass: %.2f kg %s\n", fatMass, fatMassMsg));
                writer.write(String.format("Lean Body Mass: %.2f kg %s\n", lbm, lbmMsg));
                writer.write(String.format("Muscle Mass: %.2f kg %s\n", muscleMass, muscleMsg));
                writer.write(String.format("Bone Mass: %.2f kg %s\n", boneMass, boneMsg));
                writer.write(String.format("Water Weight: %.2f kg %s\n", waterWeight, waterMsg));
                writer.write("===========================\n");
                writer.close();
                System.out.println(" Report downloaded successfully as FitnessReport_" + user.getUserId() + ".txt");
                File file = new File("FitnessReport_" + user.getUserId() + ".txt");
                System.out.println("📂 Path where invoice is saved: " + file.getAbsolutePath());
            } catch (IOException e) {
                System.out.println(" Failed to generate report: " + e.getMessage());
            }
        }
    }


    public static void ProteinCalculator(User user) {
        try {
            Scanner sc = new Scanner(System.in);
            double weight = user.getWeight();

            // Choose goal
            System.out.println("Select your goal:");
            System.out.println("1. Bulking");
            System.out.println("2. Cutting");
            System.out.println("3. Maintenance");
            System.out.println("4. Return to dashboard");
            int goal = sc.nextInt();
            if (goal == 4) {
                return;
            }

            System.out.println("Select your activity level:");
            System.out.println("1. Low (sedentary)");
            System.out.println("2. Medium (active 3-5 days/week)");
            System.out.println("3. High (intense training 6-7 days/week)");
            int activity = sc.nextInt();


            double multiplier = 1.6;


            switch (goal) {
                case 1:
                    multiplier += 0.4;
                    break;
                case 2:
                    multiplier += 0.2;
                    break;
                case 3:
                    multiplier += 0.0;
                    break;
                default:
                    System.out.println("Invalid goal selected. Using maintenance.");
            }


            switch (activity) {
                case 1:
                    multiplier += 0.0;
                    break;
                case 2:
                    multiplier += 0.1;
                    break;
                case 3:
                    multiplier += 0.2;
                    break;
                default:
                    System.out.println("Invalid activity selected. Using medium.");
                    multiplier += 0.1;
            }


            double proteinGrams = weight * multiplier;

            System.out.printf("Recommended daily protein intake: %.1f grams%n", proteinGrams);
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");

        }
    }

    static void downloadInvoice(User user) {
        String filename = "Invoice_" + user.getName() + user.getUserId() + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("══════════════ GYMIFY INVOICE ══════════════\n");
            writer.write("Invoice Date: " + LocalDate.now() + "\n\n");

            writer.write("Member Details:\n");
            writer.write(" • Name: " + user.getName() + "\n");
            writer.write(" • User ID: " + user.getUserId() + "\n");
            writer.write(" • Phone: " + user.getUphone() + "\n");
            writer.write(" • Address: " + user.getUserAddress() + "\n\n");

            writer.write("Membership Details:\n");
            writer.write(" • Plan: " + user.getMembershipType() + "\n");
            writer.write(" • Start Date: " + user.getMembershipStartDate() + "\n");
            writer.write(" • End Date: " + user.getMembershipEndDate() + "\n");
            writer.write(" • Status: " + user.getMembershipStatus() + "\n\n");

            writer.write("Payment Details:\n");
            writer.write(" • Amount Paid: ₹" + user.getPrice() + "\n");
            writer.write(" • Payment Mode: Online/Cash (assumed)\n");
            writer.write("═══════════════════════════════════════════\n");
            writer.write("Thank you for choosing Gymify! Stay Fit 💪\n");

            System.out.println("✅ Invoice downloaded successfully: " + filename);
            File file = new File(filename);
            System.out.println("📂 Path where invoice is saved: " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("❌ Failed to generate invoice: " + e.getMessage());
        }
    }
}



