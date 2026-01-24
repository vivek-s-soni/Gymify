import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    static HashSet<Admin> adminData;

    static {
        try {
            adminData = new HashSet<>(new GymifyDB().getAllAdminsFromDB());
        } catch (Exception e) {
            e.printStackTrace();
            adminData = new HashSet<>();
        }
    }

    static HashSet<User> userData;

    static {
        try {
            userData = new HashSet<>(new GymifyDB().getAllUsersFromDB());
        } catch (Exception e) {
            e.printStackTrace();
            userData = new HashSet<>();
        }
    }

    public static void main(String[] args) throws Exception {
        GymifyDB gymifyDB = new GymifyDB();
        gymifyDB.getConnection();

        Scanner scanner = new Scanner(System.in);
        System.out.println("\n✨══════════════════════════════✨");
        System.out.println("        💪 WELCOME TO GYMIFY 💪");
        System.out.println("✨══════════════════════════════✨");
        System.out.println(" [1] 🔑 Login");
        System.out.println(" [2] 📝 Sign up");
        System.out.println("✨══════════════════════════════✨");
        System.out.print("👉 Enter your choice: ");

        try {
            int n = scanner.nextInt();
            scanner.nextLine();
            if (n == 1) {
                login();
            } else if (n == 2) {
                signup();
            } else {
                System.out.println("❌ Invalid choice!");
            }
        } catch (Exception e) {
            System.out.println("❌ Enter valid inputs");
        }
    }

    // ---------- VERIFY METHODS ----------
    static boolean adminEmailVerify(HashSet<Admin> admins, String emailToCheck) {
        for (Admin admin : admins) {
            if (emailToCheck.equalsIgnoreCase(admin.getEmail())) {
                return true;
            }
        }
        return false;
    }

    static boolean adminPasswordVerify(HashSet<Admin> admins, String passwordToCheck) {
        for (Admin admin : admins) {
            if (passwordToCheck.equalsIgnoreCase(admin.getPassword())) {
                return true;
            }
        }
        return false;
    }

    static boolean userEmailVerify(HashSet<User> users, String emailToCheck) {
        for (User user : users) {
            if (emailToCheck.equalsIgnoreCase(user.getEmail())) {
                return true;
            }
        }
        return false;
    }

    static boolean userPasswordVerify(HashSet<User> users, String passwordToCheck) {
        for (User user : users) {
            if (passwordToCheck.equalsIgnoreCase(user.getPassword())) {
                return true;
            }
        }
        return false;
    }

    // ---------- LOGIN ----------
    static void login() throws Exception {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("\n🎭════════════════════════════🎭");
            System.out.println("        SELECT YOUR ROLE");
            System.out.println("🎭════════════════════════════🎭");
            System.out.println(" [1] 👨‍💼 Admin");
            System.out.println(" [2] 🧑 User");
            System.out.println("🎭════════════════════════════🎭");
            System.out.print("👉 Enter your choice: ");

            int roleChoice = scanner.nextInt();
            scanner.nextLine();

            System.out.print("📧 Enter your email: ");
            String email = scanner.nextLine();
            System.out.print("🔒 Enter password: ");
            String password = scanner.nextLine();

            if (roleChoice == 1) { // Admin
                if (!adminEmailVerify(adminData, email)) {
                    System.out.println("❌ Login failed! Incorrect email.");
                    return;
                }
                if (!adminPasswordVerify(adminData, password)) {
                    System.out.println("❌ Login failed! Incorrect password.");
                    return;
                }
                Admin loggedInAdmin = null;
                for (Admin a : adminData) {
                    if (a.getEmail().equalsIgnoreCase(email) && a.getPassword().equalsIgnoreCase(password)) {
                        loggedInAdmin = a;
                        break;
                    }
                }
                if (loggedInAdmin != null) {
                    System.out.println("✅ Login successful!");
                    new AdminDashboard().Dashboard(loggedInAdmin);
                } else {
                    System.out.println("❌ Login failed! Admin not found.");
                }

            } else if (roleChoice == 2) { // User
                if (!userEmailVerify(userData, email)) {
                    System.out.println("❌ Login failed! Incorrect email.");
                    return;
                }
                if (!userPasswordVerify(userData, password)) {
                    System.out.println("❌ Login failed! Incorrect password.");
                    return;
                }
                User loggedInUser = null;
                for (User u : userData) {
                    if (u.getEmail().equalsIgnoreCase(email) && u.getPassword().equalsIgnoreCase(password)) {
                        loggedInUser = u;
                        break;
                    }
                }
                if (loggedInUser != null) {
                    System.out.println("✅ Login successful!");
                    new UserDashboard().dashboard(loggedInUser);
                } else {
                    System.out.println("❌ Login failed! User not found.");
                }
            } else {
                System.out.println("❌ Invalid role choice!");
            }
        } catch (Exception e) {
            System.out.println("❌ Enter valid input");
        }
    }

    // ---------- SIGNUP ----------
    static void signup() throws Exception {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("\n🎭════════════════════════════🎭");
            System.out.println("        SELECT YOUR ROLE");
            System.out.println("🎭════════════════════════════🎭");
            System.out.println(" [1] 👨‍💼 Admin");
            System.out.println(" [2] 🧑 User");
            System.out.println("🎭════════════════════════════🎭");
            System.out.print("👉 Enter your choice: ");

            int roleChoice = scanner.nextInt();
            scanner.nextLine();
            String role = (roleChoice == 1) ? "Admin" : (roleChoice == 2) ? "User" : "";
            if (role.isEmpty()) {
                System.out.println("❌ Invalid role!");
                return;
            }

            System.out.print("👤 Enter your name: ");
            String name = scanner.nextLine();
            if (name == null || !name.chars().allMatch(c -> Character.isAlphabetic(c) || Character.isSpaceChar(c))) {
                System.out.println("❌ Name is invalid");
                return;
            }

            System.out.print("📧 Enter your email: ");
            String email = scanner.nextLine();
            if (email == null || !(email.contains("@")
                    && email.contains(".")
                    && email.indexOf("@") > 0
                    && email.indexOf("@") < email.lastIndexOf("."))) {
                System.out.println("❌ Invalid email");
                return;
            }

            String password;
            while (true) {
                System.out.print("🔒 Enter your password (length must be 8): ");
                password = scanner.nextLine();
                if (password.length() == 8) {
                    break;
                }
                System.out.println("❌ Password must be exactly 8 characters.");
            }

            // =================== ADMIN ===================
            if (role.equals("Admin")) {
                if (adminEmailVerify(adminData, email)) {
                    System.out.println("❌ Signup failed! Email already exists.");
                    return;
                }
                Admin newAdmin = new Admin();
                newAdmin.setName(name);
                newAdmin.setEmail(email);
                newAdmin.setPassword(password);
                newAdmin.setGymId(adminData.size() + 1);

                System.out.print("🏢 Enter Gym Name: ");
                newAdmin.setGym(scanner.nextLine());

                System.out.print("📍 Enter Gym Address: ");
                String gymAddress = scanner.nextLine();
                if (gymAddress.length() < 3) {
                    System.out.println("❌ Invalid address!");
                    return;
                }
                newAdmin.setGymAddress(gymAddress);

                System.out.print("📞 Enter Phone number (10 digits): ");
                String phone = scanner.nextLine();
                if (phone.length() != 10 || !phone.chars().allMatch(Character::isDigit)) {
                    System.out.println("❌ Invalid phone number!");
                    return;
                }
                newAdmin.setPhoneNumber(phone);

                adminData.add(newAdmin);
                new GymifyDB().addToAdmin(newAdmin);
                System.out.println("✅ Admin signup successful!");
                new AdminDashboard().Dashboard(newAdmin);

                // =================== USER ===================
            } else {
                if (userEmailVerify(userData, email)) {
                    System.out.println("❌ Signup failed! Email already exists.");
                    return;
                }
                User newUser = new User();
                newUser.setUserId(userData.size() + 1);
                newUser.setName(name);
                newUser.setEmail(email);
                newUser.setPassword(password);

                System.out.print("📞 Enter phone number (10 digits): ");
                String phone = scanner.nextLine();
                if (phone.length() != 10 || !phone.chars().allMatch(Character::isDigit)) {
                    System.out.println("❌ Invalid phone!");
                    return;
                }
                newUser.setUphone(phone);

                System.out.print("🎂 Enter your age: ");
                int age = scanner.nextInt();
                scanner.nextLine();
                if (age < 1 || age > 100) {
                    System.out.println("❌ Invalid age!");
                    return;
                }
                newUser.setAge(age);

                // Gender
                System.out.println("\n🚻════════════════════════════🚻");
                System.out.println("        SELECT GENDER");
                System.out.println("🚻════════════════════════════🚻");
                System.out.println(" [1] 👨 Male");
                System.out.println(" [2] 👩 Female");
                System.out.println("🚻════════════════════════════🚻");
                System.out.print("👉 Enter your choice: ");
                int gchoice = scanner.nextInt();
                scanner.nextLine();
                if (gchoice == 1) newUser.setGender("Male");
                else if (gchoice == 2) newUser.setGender("Female");
                else {
                    System.out.println("❌ Invalid choice!");
                    return;
                }

                // Height & Weight
                System.out.print("📏 Enter height (cm): ");
                float height = scanner.nextFloat();
                System.out.print("⚖️ Enter weight (kg): ");
                float weight = scanner.nextFloat();
                scanner.nextLine();
                newUser.setHeight(height);
                newUser.setWeight(weight);

                // Address
                System.out.print("📍 Enter your address: ");
                newUser.setUserAddress(scanner.nextLine());

                // Goal
                System.out.println("\n🎯════════════════════════════🎯");
                System.out.println("     SELECT FITNESS GOAL");
                System.out.println("🎯════════════════════════════🎯");
                System.out.println(" [1] 📉 Lose Weight");
                System.out.println(" [2] 📈 Gain Weight");
                System.out.println(" [3] ⚖️ Maintain Weight");
                System.out.println("🎯════════════════════════════🎯");
                System.out.print("👉 Enter your choice: ");
                int goalChoice = scanner.nextInt();
                scanner.nextLine();
                if (goalChoice == 1) newUser.setGoal("Lose");
                else if (goalChoice == 2) newUser.setGoal("Gain");
                else if (goalChoice == 3) newUser.setGoal("Maintain");
                else {
                    System.out.println("❌ Invalid!");
                    return;
                }

                // Level
                System.out.println("\n💪════════════════════════════💪");
                System.out.println("    SELECT FITNESS LEVEL");
                System.out.println("💪════════════════════════════💪");
                System.out.println(" [1] 🟢 Beginner");
                System.out.println(" [2] 🟡 Intermediate");
                System.out.println(" [3] 🔴 Advanced");
                System.out.println("💪════════════════════════════💪");
                System.out.print("👉 Enter your choice: ");
                int lvlChoice = scanner.nextInt();
                scanner.nextLine();
                if (lvlChoice == 1) newUser.setLevel("Beginner");
                else if (lvlChoice == 2) newUser.setLevel("Intermediate");
                else if (lvlChoice == 3) newUser.setLevel("Advanced");
                else {
                    System.out.println("❌ Invalid!");
                    return;
                }

                // Disease
                System.out.println("\n❤️════════════════════════════❤️");
                System.out.println("     HEALTH ISSUES");
                System.out.println("❤️════════════════════════════❤️");
                System.out.println(" [1] ❤️ Heart");
                System.out.println(" [2] 💓 Blood Pressure");
                System.out.println(" [3] 🍬 Diabetic");
                System.out.println(" [4] 🦴 Arthritis");
                System.out.println(" [5] ✅ None");
                System.out.println("❤️════════════════════════════❤️");
                System.out.print("👉 Enter your choice: ");

                int dis = scanner.nextInt();
                scanner.nextLine();
                switch (dis) {
                    case 1: {
                        newUser.setDisease("yes");
                        newUser.setDiseaseType("heart");
                    }
                    break;
                    case 2: {
                        newUser.setDisease("yes");
                        newUser.setDiseaseType("bp");
                    }
                    break;
                    case 3: {
                        newUser.setDisease("yes");
                        newUser.setDiseaseType("diabetes");
                    }
                    break;
                    case 4: {
                        newUser.setDisease("no");
                        newUser.setDiseaseType("arthritis");
                    }
                    break;
                    case 5: {
                        newUser.setDisease("no");
                        newUser.setDiseaseType("general");
                    }
                    break;
                    default: {
                        System.out.println("❌ Invalid!");
                        return;
                    }
                }
                //Gyms
                System.out.println("\n🏋️════════════════════════════🏋️");
                System.out.println("       AVAILABLE GYMS");
                System.out.println("🏋️════════════════════════════🏋️");
                ArrayList<String> gyms = new ArrayList<>();
                for (Admin admin : adminData) {
                    gyms.add(admin.getGym());
                }
                for (int i = 0; i < gyms.size(); i++) {
                    System.out.println(" [" + (i + 1) + "] " + gyms.get(i));
                }
                System.out.print("👉 Select a gym: ");
                int gymChoice = scanner.nextInt();
                scanner.nextLine();
                if (gymChoice < 1 || gymChoice > gyms.size()) {
                    System.out.println("❌ Invalid gym!");
                    return;
                }
                newUser.setGymName(gyms.get(gymChoice - 1));
                // Membership
                System.out.println("\n💳════════════════════════💳");
                System.out.println("   MEMBERSHIP STATUS");
                System.out.println("💳════════════════════════💳");
                System.out.println(" [1] ✅ Active");
                System.out.println(" [2] ❌ Inactive");
                System.out.println("💳════════════════════════💳");
                System.out.print("👉 Select option: ");

                int choice = scanner.nextInt();
                String status;

                String type = "";
                double price = 0;
                String dateStr = "";

                if (choice == 1) {
                    status = "Active";
                    newUser.setMembershipStatus(status);
                    try {
                        System.out.println("\n💰═══════════════════════════════════💰");
                        System.out.println("         MEMBERSHIP PLANS");
                        System.out.println("💰═══════════════════════════════════💰");
                        System.out.println(" [1] Silver   | 3 months  | ₹3000");
                        System.out.println(" [2] Gold     | 6 months  | ₹6000");
                        System.out.println(" [3] Diamond  | 12 months | ₹12000");
                        System.out.println("💰═══════════════════════════════════💰");
                        System.out.print("👉 Select option (1/2/3): ");

                        int choice1 = scanner.nextInt();
                        scanner.nextLine();
                        if (choice1 == 1) {
                            price = 3000;
                            type = "Silver";
                        } else if (choice1 == 2) {
                            price = 6000;
                            type = "Gold";
                        } else if (choice1 == 3) {
                            price = 12000;
                            type = "Diamond";
                        } else {
                            System.out.println("❌ Invalid choice! Signup failed.");
                            return;
                        }
                        System.out.print("📅 Enter membership start date (yyyy-mm-dd): ");
                        dateStr = scanner.nextLine();
                        if (LocalDate.parse(dateStr).isAfter(LocalDate.now())) {
                            System.out.println("❌ Enter valid date!");
                            return;
                        }
                        newUser.setMembershipStartDate(LocalDate.parse(dateStr));
                        newUser.setPrice(price);
                        newUser.setMembershipType(type);
                    } catch (Exception e) {
                        System.out.println("❌ Enter valid inputs!");
                    }
                }

                if (choice == 2) {
                    status = "Inactive";
                    newUser.setMembershipStatus(status);
                    System.out.println("\n💰═══════════════════════════════════💰");
                    System.out.println("         MEMBERSHIP PLANS");
                    System.out.println("💰═══════════════════════════════════💰");
                    System.out.println(" [1] Silver   | 3 months  | ₹3000");
                    System.out.println(" [2] Gold     | 6 months  | ₹6000");
                    System.out.println(" [3] Diamond  | 12 months | ₹12000");
                    System.out.println("💰═══════════════════════════════════💰");
                    System.out.println("Would you like to purchase a membership?");
                    System.out.println(" [1] ✅ Yes");
                    System.out.println(" [2] ❌ No");
                    System.out.print("👉 Enter your choice: ");
                    int buy = scanner.nextInt();
                    if (buy == 1) {
                        try {
                            System.out.print("👉 Enter your choice (1/2/3) for membership plans: ");
                            int choice2 = scanner.nextInt();
                            scanner.nextLine();
                            if (choice2 == 1) {
                                price = 3000;
                                type = "Silver";
                            } else if (choice2 == 2) {
                                price = 6000;
                                type = "Gold";
                            } else if (choice2 == 3) {
                                price = 12000;
                                type = "Diamond";
                            } else {
                                System.out.println("❌ Invalid choice! Signup failed.");
                                return;
                            }

                            newUser.setPrice(price);
                            newUser.setMembershipType(type);
                            newUser.setMembershipStatus("Active");
                            newUser.setMembershipStartDate(LocalDate.now());
                            System.out.println("✅ Membership successfully purchased!");
                        } catch (Exception e) {
                            System.out.println("❌ Enter valid inputs!");
                        }
                    } else if (buy == 2) {
                        newUser.setMembershipEndDate(null);
                        newUser.setMembershipType("");
                        newUser.setMembershipStartDate(null);
                        newUser.setGymName("");
                        newUser.setPrice(0.0);
                    } else {
                        System.out.println("❌ Enter valid inputs!");
                        return;
                    }
                }
                if (newUser.getMembershipStartDate() != null && newUser.getMembershipType() != null) {
                    newUser.updateMembershipEndDate(newUser.getMembershipStartDate(), newUser.getMembershipStatus());
                }

                if (newUser.getMembershipStatus().equalsIgnoreCase("Active")
                        && newUser.getMembershipEndDate() != null
                        && newUser.getMembershipEndDate().isBefore(LocalDate.now())) {
                    newUser.setMembershipStatus("Inactive");
                    System.out.println("❌ Membership has expired. Status set to Inactive.");
                }

                newUser.setBMI(newUser.getbmi());
                userData.add(newUser);
                new GymifyDB().addToUser(newUser);
                System.out.println("✅ User signup successful!");
                new UserDashboard().dashboard(newUser);
            }
        } catch (Exception e) {
            System.out.println("❌ Enter valid inputs!");
        }
    }
}