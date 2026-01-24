import java.sql.SQLException;
import java.util.Scanner;

public class AdminDashboard {

   static Scanner scanner=new Scanner(System.in);

    public void Dashboard(Admin admin) throws Exception {


        try {
            while (true){
                System.out.println("\n===== Admin Dashboard =====");
                System.out.println("1. View All Users");
                System.out.println("2. Manage Workout Plan");
                System.out.println("3. Manage Diet Plan");
                System.out.println("4. Manage User");
                System.out.println("5. Manage Staff");
                System.out.println("6. Manage Equipments");
                System.out.println("7. View profile");
                System.out.println("8. Exit");
                System.out.print("Enter your choice: ");
                int choice;
                choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1:
                       new GymifyDB().viewAllUsers();
                        break;
                    case 2:
                        new GymifyDB().manageWorkout(new WorkoutPlan());
                        break;
                    case 3:
                        new GymifyDB().manageDietPlan(new DietPlan());
                        break;
                    case 4:
                       new GymifyDB().manageUser(new User());
                        break;
                    case 5:
                        new GymifyDB().manageStaff(new Staff());
                        break;
                    case 6:
                        new GymifyDB().manageEquipments(new Equipment());
                        break;
                    case 7: yourProfile(admin);

                        break;
                    case 8:
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }
    static void yourProfile(Admin admin) throws Exception {
        try {
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("\n═════════ ADMIN PROFILE ═════════");
                System.out.println(admin.toString());
                System.out.println("════════════════════════════════");

                System.out.println("\nWhat would you like to do?");
                System.out.println("1. Update Name");
                System.out.println("2. Update Email");
                System.out.println("3. Update Password");
                System.out.println("4. Update Phone Number");
                System.out.println("5. Update Address");
                System.out.println("6. Back to Dashboard");

                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        System.out.print("Enter new name: ");
                        String name = scanner.nextLine().trim();
                        if (name.isEmpty()) {
                            System.out.println("Name cannot be empty.");
                        } else {
                            admin.setName(name);
                        }
                        break;

                    case 2:
                        System.out.print("Enter new email: ");
                        String email = scanner.nextLine().trim();
                        if (!email.contains("@") || !email.contains(".")) {
                            System.out.println("Invalid email format.");
                        } else {
                            admin.setEmail(email);
                        }
                        break;

                    case 3:
                        System.out.print("Enter new password (min 6 characters): ");
                        String password = scanner.nextLine().trim();
                        if (password.length() < 6) {
                            System.out.println("Password must be at least 6 characters.");
                        } else {
                            admin.setPassword(password);
                        }
                        break;

                    case 4:
                        System.out.print("Enter new phone number (10 digits): ");
                        String phone = scanner.nextLine().trim();
                        if (phone.length() != 10 || !phone.chars().allMatch(Character::isDigit)) {
                            System.out.println("Phone number must be exactly 10 digits and numeric.");
                        } else {
                            admin.setPhoneNumber(phone);
                        }
                        break;

                    case 5:
                        System.out.print("Enter new address: ");
                        String address = scanner.nextLine().trim();
                        if (address.isEmpty()) {
                            System.out.println("Address cannot be empty.");
                        } else {
                            admin.setGymAddress(address);
                        }
                        break;

                    case 6:
                        return;

                    default:
                        System.out.println("Invalid option. Try again.");
                }

                new GymifyDB().updateAdminProfileInDB(admin);
                System.out.println("Profile updated successfully.");
            }
        } catch (SQLException e) {
            System.out.println("Enter valid inputs!");
        }
    }

}
