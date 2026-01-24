import java.sql.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.*;

public class GymifyDB{
    static final String URL = "jdbc:mysql://localhost:3306/gymify";
    static final String USER = "root";
    static final String PASSWORD = "";

    static Connection connection = null;

    static {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
     void getConnection() {
        if(connection==null){
            System.out.println("Connection to database is failed");
        }
    }

    void addToAdmin(Admin admin) throws Exception{
        String call="{call addToAdmin(?,?,?,?,?,?,?)}";
        CallableStatement cst=connection.prepareCall(call);
        cst.setInt(1,admin.getGymId());
        cst.setString(2,admin.getName());
        cst.setString(3,admin.getEmail());
        cst.setString(4,admin.getPassword());
        cst.setString(5,admin.getGymAddress());
        cst.setString(6,admin.getGym());
        long L=Long.parseLong(admin.getPhoneNumber());
        cst.setLong(7,L);
        ResultSet rs= cst.executeQuery();
    }
    void addToUser(User user)throws Exception{
        String call="{call addToUser(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}";
        CallableStatement cst=connection.prepareCall(call);

        cst.setString(1, user.getName());
        cst.setString(2, user.getEmail());
        cst.setString(3, user.getPassword());
        cst.setInt(4,user.getAge());
        cst.setString(5, user.getGender());
        cst.setFloat(6,user.getHeight());
        cst.setFloat(7,user.getWeight());
        cst.setString(8, user.getGoal());
        cst.setString(9,user.getUphone());
        cst.setString(10,user.getGymName());
        cst.setString(11,user.getUserAddress());
        cst.setString(12, user.getMembershipStatus());
        cst.setString(13, user.getMembershipType());
        if (user.getMembershipStartDate() != null)
            cst.setDate(14, Date.valueOf(user.getMembershipStartDate()));
        else
            cst.setNull(14, java.sql.Types.DATE);

        if (user.getMembershipEndDate() != null)
            cst.setDate(15, Date.valueOf(user.getMembershipEndDate()));
        else
            cst.setNull(15, java.sql.Types.DATE);
        cst.setFloat(16,user.getbmi());
        cst.setDouble(17,user.getPrice());
        cst.setString(18,user.getDisease());
        cst.setString(19,user.getDiseaseType());
        cst.setString(20,user.getLevel());
        ResultSet rs=cst.executeQuery();
    }
    public HashSet<Admin> getAllAdminsFromDB() throws Exception {
        HashSet<Admin> adminSet = new HashSet<>();
        String query = "SELECT * FROM admin";

        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            int gymId = rs.getInt(1);
            String name = rs.getString(2);
            String email = rs.getString(3);
            String password = rs.getString(4);
            String gymAddress = rs.getString(5);
            String gym = rs.getString(6);
            String phone= rs.getString(7);
            Admin admin = new Admin();
            admin.setName(name);
            admin.setGym(gym);
            admin.setGymId(gymId);
            admin.setEmail(email);
            admin.setPassword(password);
            admin.setGymAddress(gymAddress);
            admin.setPhoneNumber(phone);
            adminSet.add(admin);
        }

        return adminSet;
    }
    public HashSet<User> getAllUsersFromDB() throws Exception {
        HashSet<User> userSet = new HashSet<>();
        String query = "SELECT * FROM user";

        Statement st = connection.createStatement();
        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            User user = new User();

            user.setUserId(rs.getInt("uid"));
            user.setName(rs.getString("uname"));
            user.setEmail(rs.getString("uemail"));
            user.setPassword(rs.getString("upass"));
            user.setAge(rs.getInt("uage"));
            user.setGender(rs.getString("ugender"));
            user.setHeight(rs.getFloat("uheight"));
            user.setWeight(rs.getFloat("uweight"));
            user.setGoal(rs.getString("ugoal"));
            user.setUphone(rs.getString("uphone"));
            user.setGymName(rs.getString("gname"));
            user.setUserAddress(rs.getString("uAdd"));
            user.setMembershipStatus(rs.getString("membershipstatus"));
            user.setMembershipType(rs.getString("membershiptype"));
            Date startDate = rs.getDate("membershipstart");
            if (startDate != null) {
                user.setMembershipStartDate(startDate.toLocalDate());
            } else {
                user.setMembershipStartDate(null); // or handle default
            }

            Date endDate = rs.getDate("membershipend");
            if (endDate != null) {
                user.setMembershipEndDate(endDate.toLocalDate());
            } else {
                user.setMembershipEndDate(null); // means no active plan
            }

            user.setBMI(rs.getFloat("ubmi"));
            user.setPrice(rs.getDouble("price"));
            user.setDisease(rs.getString("udisease"));
            user.setDiseaseType(rs.getString("udiseaseName"));
            user.setLevel(rs.getString("ulevel"));
            userSet.add(user);
        }

        return userSet;
    }
    public void updateUserProfileInDB(User user) throws Exception {
        String query = "UPDATE user SET uname = ?, uage = ?, ugender = ?, uheight = ?, uweight = ?, uphone = ?, " +
                "uAdd = ?, ubmi = ? WHERE uId = ?";

        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setString(1, user.getName());
        pstmt.setInt(2, user.getAge());
        pstmt.setString(3, user.getGender());
        pstmt.setFloat(4, user.getHeight());
        pstmt.setFloat(5, user.getWeight());
        pstmt.setString(6, user.getUphone());
        pstmt.setString(7, user.getUserAddress());
        pstmt.setFloat(8, user.getbmi()); // auto-calculated BMI
        pstmt.setInt(9, user.getUserId());

        int rowsUpdated = pstmt.executeUpdate();

    }

    public void updateMembershipInDB(User user) throws Exception {
        String query = "UPDATE user SET membershipType = ?, membershipStatus = ?, " +
                "membershipStart = ?, membershipEnd = ?, price = ? WHERE uId = ?";

        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setString(1, user.getMembershipType());
        pstmt.setString(2, user.getMembershipStatus());
        pstmt.setDate(3, java.sql.Date.valueOf(user.getMembershipStartDate()));
        pstmt.setDate(4, java.sql.Date.valueOf(user.getMembershipEndDate()));
        pstmt.setDouble(5, user.getPrice());
        pstmt.setInt(6, user.getUserId());

        int rowsUpdated = pstmt.executeUpdate();

        if (rowsUpdated  <= 0) {
            System.out.println(" No user found with ID: " + user.getUserId());
        }
    }
    public DietPlanQueue loadDietPlans(String dietType, String disease, String goal) throws Exception {
        String query = "SELECT * FROM diet_plan " +
                "WHERE diet = ? AND disease = ? AND goal = ? " +
                "ORDER BY FIELD(day, 'Monday', 'Tuesday', 'Wednesday', 'Thursday', 'Friday', 'Saturday', 'Sunday'), " +
                "FIELD(meal,'breakfast','lunch','snack','dinner')";

        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, dietType);
        stmt.setString(2, disease);
        stmt.setString(3, goal);

        ResultSet rs = stmt.executeQuery();

        // Check if result is empty
        if (!rs.isBeforeFirst()) {  // true if ResultSet has no rows
            stmt = connection.prepareStatement(query);
            stmt.setString(1, dietType);
            stmt.setString(2, "general");  // fallback
            stmt.setString(3, goal);
            rs = stmt.executeQuery();
        }

        DietPlanQueue queue = new DietPlanQueue(100);

        while (rs.next()) {
            DietPlan plan = new DietPlan();
            plan.setPlanId(rs.getInt("dietId"));
            plan.setDay(rs.getString("day"));
            plan.setMeal(rs.getString("meal"));
            plan.setDishName(rs.getString("dish_name"));
            plan.setCalories(rs.getInt("calories"));
            plan.setProtein((float) rs.getDouble("protein"));
            plan.setRecipe(rs.getString("recipe"));

            queue.enqueue(plan);
        }

        return queue;
    }

    public WorkoutPlanQueue loadWorkoutPlans(String goal, String level, String disease) throws SQLException {
        String query = "SELECT * FROM workout_plan WHERE goal = ? AND level = ? AND disease = ? " +
                "ORDER BY FIELD(day, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sunday')";

        PreparedStatement stmt = connection.prepareStatement(query);
        stmt.setString(1, goal);
        stmt.setString(2, level);
        stmt.setString(3, disease);

        ResultSet rs = stmt.executeQuery();
if(rs==null){
    query = "SELECT * FROM workout_plan WHERE goal = ? AND level = ? AND disease = ? " +
            "ORDER BY FIELD(day, 'Monday','Tuesday','Wednesday','Thursday','Friday','Saturday','Sunday')";

     stmt = connection.prepareStatement(query);
    stmt.setString(1, goal);
    stmt.setString(2, level);
    stmt.setString(3, "general");

    rs = stmt.executeQuery();
}
        WorkoutPlanQueue queue = new WorkoutPlanQueue(100); // adjust capacity if needed

        while (rs.next()) {
            WorkoutPlan plan = new WorkoutPlan();
            plan.setPlanId(rs.getInt("planId"));
            plan.setGoal(rs.getString("goal"));
            plan.setLevel(rs.getString("level"));
            plan.setDisease(rs.getString("disease"));
            plan.setDay(rs.getString("day"));
            plan.setExerciseName(rs.getString("exerciseName"));
            plan.setSets(rs.getInt("sets"));
            plan.setReps(rs.getInt("reps"));
            plan.setTime(rs.getDouble("time"));
            plan.setDescription(rs.getString("description"));

            queue.enqueue(plan);
        }

        return queue;
    }
    public void insertFitnessTracking(User user, double bmi, double bfPercent, double fatMass, double lbm, double muscleMass, double boneMass, double waterWeight) throws Exception {
        String query = "INSERT INTO fitness_tracker (user_id, name, age, gender, height, weight, bmi, body_fat_percent, fat_mass, lean_body_mass, muscle_mass, bone_mass, water_weight) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        PreparedStatement pstmt = connection.prepareStatement(query);
        pstmt.setInt(1, user.getUserId());
        pstmt.setString(2, user.getName());
        pstmt.setInt(3, user.getAge());
        pstmt.setString(4, user.getGender());
        pstmt.setFloat(5, user.getHeight());
        pstmt.setFloat(6, user.getWeight());
        pstmt.setDouble(7, bmi);
        pstmt.setDouble(8, bfPercent);
        pstmt.setDouble(9, fatMass);
        pstmt.setDouble(10, lbm);
        pstmt.setDouble(11, muscleMass);
        pstmt.setDouble(12, boneMass);
        pstmt.setDouble(13, waterWeight);

        pstmt.executeUpdate();
        pstmt.close();
    }
    public void MuscleMapFetch() {
        Scanner sc = new Scanner(System.in);

        try {

            String muscleQuery = "SELECT DISTINCT emuscle FROM exercise";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(muscleQuery);

            List<String> muscles = new ArrayList<>();
            int index = 1;
            System.out.println("Available Muscles:");
            while (rs.next()) {
                muscles.add(rs.getString("emuscle"));
                System.out.println(index + ". " + rs.getString("emuscle"));
                index++;
            }
            System.out.println("13.Back to dashboard");

            if (muscles.isEmpty()) {
                System.out.println("No muscles found in database.");
                return;
            }

            // Step 2: Ask user to choose
            System.out.print("Select a muscle by number: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline
if (choice==13){
    return;
}
            if (choice < 1 || choice > muscles.size()) {
                System.out.println("Invalid choice.");
                return;
            }

            String selectedMuscle = muscles.get(choice - 1);

            // Step 3: Fetch exercise names & descriptions for selected muscle
            String exerciseQuery = "SELECT ename, edescription FROM exercise WHERE emuscle = ?";
            PreparedStatement pstmt = connection.prepareStatement(exerciseQuery);
            pstmt.setString(1, selectedMuscle);
            ResultSet exerciseRS = pstmt.executeQuery();

            System.out.println("\nExercises for muscle: " + selectedMuscle);
            while (exerciseRS.next()) {
                System.out.println("Name: " + exerciseRS.getString("ename"));
                System.out.println("Description: " + exerciseRS.getString("edescription"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void showProgressTracker(User user) {
        String query = " SELECT weight, bmi, body_fat_percent, entry_time FROM fitness_tracker WHERE user_id = ? ORDER BY entry_time DESC LIMIT 2";

        try {
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, user.getUserId());
            ResultSet rs = ps.executeQuery();

            double latestWeight = 0, prevWeight = 0;
            double latestBMI = 0, prevBMI = 0;
            double latestBF = 0, prevBF = 0;
            String latestDate = "", prevDate = "";

            int count = 0;
            while (rs.next()) {
                if (count == 0) { // latest record
                    latestWeight = rs.getDouble(1);
                    latestBMI = rs.getDouble(2);
                    latestBF = rs.getDouble(3);
                    latestDate = rs.getString(4);
                } else { // previous record
                    prevWeight = rs.getDouble(1);
                    prevBMI = rs.getDouble(2);
                    prevBF = rs.getDouble(3);
                    prevDate = rs.getString(4);
                }
                count++;
            }

            if (count < 2) {
                System.out.println("Not enough data to calculate progress for user: " + user.getName());
                return;
            }

            System.out.println("===== Progress Tracker =====");
            System.out.println("User ID: " + user.getUserId());
            System.out.println("Latest Report Date: " + latestDate);
            System.out.println("Previous Report Date: " + prevDate);
            System.out.println("Weight: "+latestWeight+" kg (Change:"+(latestWeight-prevWeight)+" kg)");
            System.out.println("BMI: "+ latestBMI+" (Change: "+(latestBMI - prevBMI)+")");
            System.out.println("Body Fat: "+latestBF+"% (Change:"+(latestBF - prevBF)+"%)");


        } catch (SQLException e) {
            System.out.println("Not enough data entered to track progress");
        }
    }
    public void logDailyTask(User user) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter steps taken today: ");
        int steps = sc.nextInt();

        System.out.print("Enter water intake (liters): ");
        double water = sc.nextDouble();

        System.out.print("Enter calorie intake: ");
        int calories = sc.nextInt();

        System.out.print("Enter sleep hours: ");
        double sleep = sc.nextDouble();

        System.out.print("Enter workout minutes: ");
        int workoutMinutes = sc.nextInt();

        LocalDate today = LocalDate.now(); // current date auto

        String query = "INSERT INTO daily_tasks (user_id, date, steps, water_intake, calorie_intake, sleep_hours, workout_minutes) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setInt(1, user.getUserId());
            pstmt.setDate(2, java.sql.Date.valueOf(today)); // auto date
            pstmt.setInt(3, steps);
            pstmt.setDouble(4, water);
            pstmt.setInt(5, calories);
            pstmt.setDouble(6, sleep);
            pstmt.setInt(7, workoutMinutes);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Daily task logged successfully for " + today);
            } else {
                System.out.println("⚠ Failed to log daily task.");
            }
            System.out.println("Do you want to track your progress of this week?(yes/no)");
            sc.nextLine();
            String ans=sc.nextLine();
            if (ans.equalsIgnoreCase("yes")){
                printCurrentWeekDailyTasks(user.getUserId());
            }
        } catch (SQLException e) {
            System.out.println("Duplicate entry for this date is not allowed");
        }
    }
    public void printCurrentWeekDailyTasks(int userId) {
        // If your date column is named differently, see the alternatives below.
        final String sql =
                "SELECT date, steps, water_intake, calorie_intake, sleep_hours, workout_minutes " +
                        "FROM daily_tasks " +
                        "WHERE user_id = ? AND YEARWEEK(date, 1) = YEARWEEK(CURDATE(), 1) " +
                        "ORDER BY date ASC";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, userId);

            List<java.time.LocalDate> dates = new ArrayList<>();
            List<Integer> stepsL = new ArrayList<>();
            List<Double> waterL = new ArrayList<>();
            List<Integer> calsL  = new ArrayList<>();
            List<Double> sleepL = new ArrayList<>();
            List<Integer> workoutL = new ArrayList<>();

            try (ResultSet rs = ps.executeQuery()) {
                int maxSteps = 1;
                int maxCals  = 1;

                while (rs.next()) {
                    java.time.LocalDate d = rs.getDate("date").toLocalDate();
                    int steps = rs.getInt("steps");
                    double water = rs.getDouble("water_intake");
                    int cals = rs.getInt("calorie_intake");
                    double sleep = rs.getDouble("sleep_hours");
                    int workout = rs.getInt("workout_minutes");

                    dates.add(d);
                    stepsL.add(steps);
                    waterL.add(water);
                    calsL.add(cals);
                    sleepL.add(sleep);
                    workoutL.add(workout);

                    if (steps > maxSteps) maxSteps = steps;
                    if (cals  > maxCals)  maxCals  = cals;
                }

                if (dates.isEmpty()) {
                    System.out.println("\nNo daily logs for the current week.");
                    return;
                }

                System.out.println("\n===== Current Week Logs (Mon–Sun) =====");
                System.out.printf("%-12s | %8s | %6s | %8s | %5s | %7s%n",
                        "Date", "Steps", "Water", "Calories", "Sleep", "Workout");
                System.out.println("--------------------------------------------------------------------");

                for (int i = 0; i < dates.size(); i++) {
                    System.out.printf("%-12s | %8d | %6.1f | %8d | %5.1f | %7d%n",
                            dates.get(i),
                            stepsL.get(i),
                            waterL.get(i),
                            calsL.get(i),
                            sleepL.get(i),
                            workoutL.get(i));
                }


                System.out.println("\nSteps (relative bars):");
                for (int i = 0; i < dates.size(); i++) {
                    int len = (int) Math.round((stepsL.get(i) / (double) maxSteps) * 40.0); // up to 40 blocks
                    String bar = "█".repeat(Math.max(0, len));
                    System.out.printf("%-12s | %-40s %d%n", dates.get(i), bar, stepsL.get(i));
                }

                System.out.println("\nCalories (relative bars):");
                for (int i = 0; i < dates.size(); i++) {
                    int len = (int) Math.round((calsL.get(i) / (double) maxCals) * 40.0);
                    String bar = "▓".repeat(Math.max(0, len));
                    System.out.printf("%-12s | %-40s %d%n", dates.get(i), bar, calsL.get(i));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void viewAllUsers() {
        String query = "SELECT uname, uemail, uage, ugender, uheight, uweight, ugoal, uphone, gname, uAdd, membershipstatus, membershiptype, membershipstart, membershipend, ubmi, price, udisease, udiseaseName, ulevel FROM user";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            System.out.println("══════════ ALL USERS ══════════");
            while (rs.next()) {
                System.out.println("Name: " + rs.getString("uname"));
                System.out.println("Email: " + rs.getString("uemail"));
                System.out.println("Age: " + rs.getInt("uage"));
                System.out.println("Gender: " + rs.getString("ugender"));
                System.out.println("Height: " + rs.getFloat("uheight"));
                System.out.println("Weight: " + rs.getFloat("uweight"));
                System.out.println("Goal: " + rs.getString("ugoal"));
                System.out.println("Phone: " + rs.getString("uphone"));
                System.out.println("Gym Name: " + rs.getString("gname"));
                System.out.println("Address: " + rs.getString("uAdd"));
                System.out.println("Membership Status: " + rs.getString("membershipstatus"));
                System.out.println("Membership Type: " + rs.getString("membershiptype"));
                System.out.println("Membership Start: " + rs.getDate("membershipstart"));
                System.out.println("Membership End: " + rs.getDate("membershipend"));
                System.out.println("BMI: " + rs.getFloat("ubmi"));
                System.out.println("Price: " + rs.getDouble("price"));
                System.out.println("Disease: " + rs.getString("udisease"));
                System.out.println("Disease Name: " + rs.getString("udiseaseName"));
                System.out.println("Level: " + rs.getString("ulevel"));
                System.out.println("---------------------------------");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void manageWorkout(WorkoutPlan workoutPlan) throws Exception {

        try {
            System.out.println("\n--- Workout Plan Management Menu ---");
            System.out.println("1. View Workout Plans");
            System.out.println("2. Add New Workout Plan");
            System.out.println("3. Update Existing Workout Plan");
            System.out.println("4. Delete Workout Plan");
            System.out.println("5. Back to Dashboard");
            System.out.print("Enter your choice: ");
            Scanner scanner = new Scanner(System.in);
            int action = scanner.nextInt();
            while (true) {
                switch (action) {
                    case 1:      System.out.println("\n--- View Workout Plans ---");
                        System.out.print("Enter Goal to view(e.g., lose, gain, maintain): ");
                        scanner.nextLine();
                        String goal = scanner.nextLine();
                        System.out.print("Enter Level to view(e.g., beginner, intermediate, advanced): ");
                        String level = scanner.nextLine();
                        System.out.print("Enter Disease to view(e.g., diabetics, general,bp,heart arthritis): ");
                        String disease = scanner.nextLine();

                        String query = "SELECT planId, goal, level, disease, day, exerciseName, sets, reps, time, description " +
                            "FROM workout_plan " +
                            "WHERE goal = ? AND level = ? AND disease = ? ";
                        System.out.printf("%-8s | %-10s | %-12s | %-12s | %-10s | %-25s | %-5s | %-5s | %-8s | %-30s%n",
                                "planID", "Goal", "Level", "Disease", "Day", "Exercise", "Sets", "Reps", "Time", "Description");
                        System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

                        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                            preparedStatement.setString(1, goal);
                            preparedStatement.setString(2, level);
                            preparedStatement.setString(3, disease);

                            try  {ResultSet resultSet = preparedStatement.executeQuery();
                                if (resultSet==null){
                                    System.out.println("No data found!");
                                    return;
                                }
                                while (resultSet.next()) {
                                    int planId = resultSet.getInt("planId");
                                    String Goal = resultSet.getString("goal");
                                    String Level = resultSet.getString("level");
                                    String Disease = resultSet.getString("disease");
                                    String Day = resultSet.getString("day");
                                    String Exercise = resultSet.getString("exerciseName");
                                    Integer Sets = resultSet.getObject("sets", Integer.class); // Use getObject for nullable integers
                                    Integer Reps = resultSet.getObject("reps", Integer.class); // Use getObject for nullable integers
                                    Double Time = resultSet.getObject("time", Double.class);   // Use getObject for nullable doubles
                                    String Description = resultSet.getString("description");
                                    System.out.printf("%-8s | %-10s | %-12s | %-12s | %-10s | %-25s | %-5s | %-5s | %-8s | %-30s%n",
                                            planId, Goal, Level, Disease,Day,Exercise,Sets, Reps, Time,Description);
                                }
                                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                                return;
                            }catch (Exception e){
                                e.printStackTrace();
                            }
                            }catch (Exception e){
                            e.printStackTrace();
                        }
                                    break;
                    case 2:
                        addWorkoutPlan(workoutPlan);
                        break;
                    case 3:
                        updateWorkoutPlan(workoutPlan);
                        break;
                    case 4:
                        System.out.print("Enter Plan ID to update: ");
                        workoutPlan.setPlanId(scanner.nextInt());
                        deleteWorkoutPlan(workoutPlan.getPlanId());
                        break;
                    case 5:
                        return;
                    default:
                        System.out.println("Invalid action specified. Supported actions are 'add', 'update', 'delete'.");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }

    private boolean addWorkoutPlan(WorkoutPlan workoutPlan) throws Exception {
        String query = "INSERT INTO workout_plan (goal, level, disease, day, exerciseName, sets, reps, time, description) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter Goal (e.g., lose, gain, maintain): ");
        workoutPlan.setGoal(scanner.nextLine());
        System.out.print("Enter Level (e.g., beginner, intermediate, advanced): ");
        workoutPlan.setLevel(scanner.nextLine());
        System.out.print("Enter Disease (e.g., diabetics, general): ");
        workoutPlan.setDisease(scanner.nextLine());
        System.out.print("Enter Day (e.g., Monday, Tuesday): ");
        workoutPlan.setDay(scanner.nextLine());
        System.out.print("Enter Exercise Name: ");
        workoutPlan.setExerciseName(scanner.nextLine());

        try {
            System.out.print("Enter Sets (number or leave blank for none): ");
            String setsStr = scanner.nextLine();
            workoutPlan.setSets(setsStr.isEmpty() ? null : Integer.parseInt(setsStr)); // Set to null if empty

            System.out.print("Enter Reps (number or leave blank for none): ");
            String repsStr = scanner.nextLine();
            workoutPlan.setReps(repsStr.isEmpty() ? null : Integer.parseInt(repsStr)); // Set to null if empty

            System.out.print("Enter Time in minutes (number or leave blank for none): ");
            String timeStr = scanner.nextLine();
            workoutPlan.setTime(timeStr.isEmpty() ? null : Double.parseDouble(timeStr)); // Set to null if empty
        } catch (NumberFormatException e) {
            System.out.println("Enter valid inputs!");
        }

        System.out.print("Enter Description: ");
        workoutPlan.setDescription(scanner.nextLine());

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, workoutPlan.getGoal());
            preparedStatement.setString(2, workoutPlan.getLevel());
            preparedStatement.setString(3, workoutPlan.getDisease());
            preparedStatement.setString(4, workoutPlan.getDay());
            preparedStatement.setString(5,workoutPlan.getExerciseName());
            // Handle nullable Integer and Double types
            if (workoutPlan.getSets() != 0 ){
                preparedStatement.setInt(6, workoutPlan.getSets());
            }
            else {
                preparedStatement.setNull(6, java.sql.Types.INTEGER);
            }
            if (workoutPlan.getReps() != 0) {
                preparedStatement.setInt(7, workoutPlan.getReps());
            } else {
                preparedStatement.setNull(7, java.sql.Types.INTEGER);
            }
            if (workoutPlan.getTime() != 0) {
                preparedStatement.setDouble(8, workoutPlan.getTime());
            } else {
                preparedStatement.setNull(8, java.sql.Types.DOUBLE);
            }
            preparedStatement.setString(9, workoutPlan.getDescription());

            int rowsAffected = preparedStatement.executeUpdate();
            return rowsAffected > 0;
        }
    }

    /**
     * Updates an existing workout plan in the database. (Private helper method)
     */
    private void updateWorkoutPlan(WorkoutPlan workoutPlan) throws SQLException {

        int updateChoice;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("\nSelect field to update:");
            System.out.println("1. Goal");
            System.out.println("2. Level");
            System.out.println("3. Disease");
            System.out.println("4. Day");
            System.out.println("5. Exercise Name");
            System.out.println("6. Sets");
            System.out.println("7. Reps");
            System.out.println("8. Time (minutes)");
            System.out.println("9. Description");
            System.out.println("0. Done Updating");
            System.out.print("Enter your choice: ");

            updateChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            try {
                switch (updateChoice) {
                    case 1:
                        System.out.print("Enter Goal (e.g., lose, gain, maintain): ");
                        workoutPlan.setGoal(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("Enter Level (e.g., beginner, intermediate, advanced): ");
                        workoutPlan.setLevel(scanner.nextLine());
                        break;
                    case 3:
                        System.out.print("Enter Disease (e.g., diabetics, general): ");
                        workoutPlan.setDisease(scanner.nextLine());
                        break;
                    case 4:
                        System.out.print("Enter Day (e.g., Monday, Tuesday): ");
                        workoutPlan.setDay(scanner.nextLine());
                        break;
                    case 5:
                        System.out.print("Enter new Exercise Name: ");
                        workoutPlan.setExerciseName(scanner.nextLine());
                        break;
                    case 6:
                        System.out.print("Enter new Sets (number or leave blank for none): ");
                        String setsStr = scanner.nextLine();
                        workoutPlan.setSets(setsStr.isEmpty() ? null : Integer.parseInt(setsStr));
                        break;
                    case 7:
                        System.out.print("Enter new Reps (number or leave blank for none): ");
                        String repsStr = scanner.nextLine();
                        workoutPlan.setReps(repsStr.isEmpty() ? null : Integer.parseInt(repsStr));
                        break;
                    case 8:
                        System.out.print("Enter new Time in minutes (number or leave blank for none): ");
                        String timeStr = scanner.nextLine();
                        workoutPlan.setTime(timeStr.isEmpty() ? null : Double.parseDouble(timeStr));
                        break;
                    case 9:
                        System.out.print("Enter new Description: ");
                        workoutPlan.setDescription(scanner.nextLine());
                        break;
                    case 0:
                        System.out.println("Finishing updates for Workout Plan ID: " + workoutPlan.getPlanId());
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 0 and 9.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Input error: Please enter a valid number for numeric fields. " + e.getMessage());
            }

        } while (updateChoice != 0);
        String query = "UPDATE workout_plan SET goal = ?, level = ?, disease = ?, day = ?, " +
                "exerciseName = ?, sets = ?, reps = ?, time = ?, description = ? " +
                "WHERE planId = ?";

        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, workoutPlan.getGoal());
            preparedStatement.setString(2, workoutPlan.getLevel());
            preparedStatement.setString(3, workoutPlan.getDisease());
            preparedStatement.setString(4, workoutPlan.getDay());
            preparedStatement.setString(5,workoutPlan.getExerciseName());
            // Handle nullable Integer and Double types
            if (workoutPlan.getSets() != 0 ){
                preparedStatement.setInt(6, workoutPlan.getSets());
            }
            else {
                preparedStatement.setNull(6, java.sql.Types.INTEGER);
            }
            if (workoutPlan.getReps() != 0) {
                preparedStatement.setInt(7, workoutPlan.getReps());
            } else {
                preparedStatement.setNull(7, java.sql.Types.INTEGER);
            }
            if (workoutPlan.getTime() != 0) {
                preparedStatement.setDouble(8, workoutPlan.getTime());
            } else {
                preparedStatement.setNull(8, java.sql.Types.DOUBLE);
            }
            preparedStatement.setString(9, workoutPlan.getDescription());
            preparedStatement.setInt(10, workoutPlan.getPlanId());
        }
    }

    /**
     * Deletes a workout plan from the database based on its planId. (Private helper method)
     */
    private void deleteWorkoutPlan(int planId) throws SQLException {
        String query = "DELETE FROM workout_plan WHERE planId = ?";
        try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, planId);
        }
    }
    public void manageDietPlan(DietPlan dietPlan) throws Exception {

        System.out.println("\n--- Diet Plan Management Menu ---");
        System.out.println("1. View Diet Plans");
        System.out.println("2. Add New Diet Plan");
        System.out.println("3. Update Existing Diet Plan");
        System.out.println("4. Delete Diet Plan");
        System.out.println("5. Back to Dashboard");
        System.out.print("Enter your choice: ");
        Scanner scanner = new Scanner(System.in);
        int action = scanner.nextInt();

        try {
            while (true) {
                switch (action) {
                    case 1:
                        System.out.println("\n--- View Diet Plans ---");
                        scanner.nextLine();
                        System.out.print("Enter Goal to view (e.g., lose, gain, maintain): ");
                        String goal = scanner.nextLine();
                        System.out.print("Enter Diet Type to view (e.g., vegetarian, vegan, non-vegetarian): ");
                        String diet = scanner.nextLine();
                        System.out.print("Enter Disease to view (e.g., bp, general): ");
                        String disease = scanner.nextLine();

                        String query = "SELECT dietId, diet, disease, goal, day, meal, dish_name, calories, protein, recipe " +
                                "FROM diet_plan WHERE goal = ? AND diet = ? AND disease = ? ";

                        System.out.printf("%-8s | %-12s | %-12s | %-10s | %-10s | %-10s | %-25s | %-8s | %-8s | %-30s%n",
                                "DietID", "Diet", "Disease", "Goal", "Day", "Meal", "Dish", "Calories", "Protein", "Recipe");
                        System.out.println("---------------------------------------------------------------------------------------------------------------------------------");

                        try (PreparedStatement ps = connection.prepareStatement(query)) {
                            ps.setString(1, goal);
                            ps.setString(2, diet);
                            ps.setString(3, disease);

                            try (ResultSet rs = ps.executeQuery()) {
                                boolean found = false;
                                while (rs.next()) {
                                    found = true;
                                    int dietId = rs.getInt("dietId");
                                    String Diet = rs.getString("diet");
                                    String Disease = rs.getString("disease");
                                    String Goal = rs.getString("goal");
                                    String Day = rs.getString("day");
                                    String Meal = rs.getString("meal");
                                    String Dish = rs.getString("dish_name");
                                    Integer Calories = rs.getObject("calories", Integer.class);
                                    Double Protein = rs.getObject("protein", Double.class);
                                    String Recipe = rs.getString("recipe");

                                    System.out.printf("%-8s | %-12s | %-12s | %-10s | %-10s | %-10s | %-25s | %-8s | %-8s | %-30s%n",
                                            dietId, Diet, Disease, Goal, Day, Meal, Dish, Calories, Protein, Recipe);
                                }
                                if (!found) {
                                    System.out.println("No data found!");
                                }
                                System.out.println("---------------------------------------------------------------------------------------------------------------------------------");
                                return;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        break;

                    case 2:
                        addDietPlan(dietPlan);
                        break;

                    case 3:
                        updateDietPlan(dietPlan);
                        break;

                    case 4:
                        System.out.print("Enter Diet ID to delete: ");
                        dietPlan.setPlanId(scanner.nextInt());
                        deleteDietPlan(dietPlan.getPlanId());
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Invalid action. Enter 1-5.");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }

    /**
     * Adds a new diet plan to the database.
     */
    private boolean addDietPlan(DietPlan dietPlan) throws Exception {
        String query = "INSERT INTO diet_plan (diet, disease, goal, day, meal, dish_name, calories, protein, recipe) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Diet Type (vegetarian, vegan, non-vegetarian): ");
        dietPlan.setDiet(scanner.nextLine());
        System.out.print("Enter Disease (e.g., bp, general): ");
        dietPlan.setDisease(scanner.nextLine());
        System.out.print("Enter Goal (lose, gain, maintain): ");
        dietPlan.setGoal(scanner.nextLine());
        System.out.print("Enter Day: ");
        dietPlan.setDay(scanner.nextLine());
        System.out.print("Enter Meal (Breakfast, Lunch, Snack, Dinner): ");
        dietPlan.setMeal(scanner.nextLine());
        System.out.print("Enter Dish Name: ");
        dietPlan.setDishName(scanner.nextLine());

        try {
            System.out.print("Enter Calories (number or blank for none): ");
            String calStr = scanner.nextLine();
            dietPlan.setCalories(calStr.isEmpty() ? 0: Integer.parseInt(calStr));

            System.out.print("Enter Protein (number or blank for none): ");
            String proteinStr = scanner.nextLine();
            dietPlan.setProtein(proteinStr.isEmpty() ? 0 : Float.parseFloat(proteinStr));
        } catch (NumberFormatException e) {
            System.out.println("Enter valid inputs!");

        }

        System.out.print("Enter Recipe: ");
        dietPlan.setRecipe(scanner.nextLine());

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, dietPlan.getDiet());
            ps.setString(2, dietPlan.getDisease());
            ps.setString(3, dietPlan.getGoal());
            ps.setString(4, dietPlan.getDay());
            ps.setString(5, dietPlan.getMeal());
            ps.setString(6, dietPlan.getDishName());

            if (dietPlan.getCalories() != 0) {
                ps.setInt(7, dietPlan.getCalories());
            } else {
                ps.setNull(7, java.sql.Types.INTEGER);
            }

            if (dietPlan.getProtein() != 0) {
                ps.setDouble(8, dietPlan.getProtein());
            } else {
                ps.setNull(8, java.sql.Types.DOUBLE);
            }

            ps.setString(9, dietPlan.getRecipe());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }
    private void updateDietPlan(DietPlan dietPlan) throws SQLException {
        int updateChoice;
        Scanner scanner = new Scanner(System.in);

        do {
            System.out.println("\nSelect field to update:");
            System.out.println("1. Diet (e.g., vegetarian, vegan, non-vegetarian)");
            System.out.println("2. Disease");
            System.out.println("3. Goal (e.g., lose, gain, maintain)");
            System.out.println("4. Day");
            System.out.println("5. Meal (Breakfast, Lunch, Snack, Dinner)");
            System.out.println("6. Dish Name");
            System.out.println("7. Calories");
            System.out.println("8. Protein");
            System.out.println("9. Recipe");
            System.out.println("0. Done Updating");
            System.out.print("Enter your choice: ");

            updateChoice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            try {
                switch (updateChoice) {
                    case 1:
                        System.out.print("Enter Diet: ");
                        dietPlan.setDiet(scanner.nextLine());
                        break;
                    case 2:
                        System.out.print("Enter Disease: ");
                        dietPlan.setDisease(scanner.nextLine());
                        break;
                    case 3:
                        System.out.print("Enter Goal: ");
                        dietPlan.setGoal(scanner.nextLine());
                        break;
                    case 4:
                        System.out.print("Enter Day: ");
                        dietPlan.setDay(scanner.nextLine());
                        break;
                    case 5:
                        System.out.print("Enter Meal: ");
                        dietPlan.setMeal(scanner.nextLine());
                        break;
                    case 6:
                        System.out.print("Enter Dish Name: ");
                        dietPlan.setDishName(scanner.nextLine());
                        break;
                    case 7:
                        System.out.print("Enter Calories (number or blank for none): ");
                        String calStr = scanner.nextLine();
                        dietPlan.setCalories(calStr.isEmpty() ? 0 : Integer.parseInt(calStr));
                        break;
                    case 8:
                        System.out.print("Enter Protein (number or blank for none): ");
                        String proteinStr = scanner.nextLine();
                        dietPlan.setProtein(proteinStr.isEmpty() ? 0 : Float.parseFloat(proteinStr));
                        break;
                    case 9:
                        System.out.print("Enter Recipe: ");
                        dietPlan.setRecipe(scanner.nextLine());
                        break;
                    case 0:
                        System.out.println("Finishing updates for Diet Plan ID: " + dietPlan.getPlanId());
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 0-9.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.err.println("Input error: Please enter a valid number. " + e.getMessage());
            }

        } while (updateChoice != 0);

        String query = "UPDATE diet_plan SET diet = ?, disease = ?, goal = ?, day = ?, meal = ?, " +
                "dish_name = ?, calories = ?, protein = ?, recipe = ? WHERE dietId = ?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, dietPlan.getDiet());
            ps.setString(2, dietPlan.getDisease());
            ps.setString(3, dietPlan.getGoal());
            ps.setString(4, dietPlan.getDay());
            ps.setString(5, dietPlan.getMeal());
            ps.setString(6, dietPlan.getDishName());

            if (dietPlan.getCalories() != 0) {
                ps.setInt(7, dietPlan.getCalories());
            } else {
                ps.setNull(7, java.sql.Types.INTEGER);
            }

            if (dietPlan.getProtein() != 0) {
                ps.setDouble(8, dietPlan.getProtein());
            } else {
                ps.setNull(8, java.sql.Types.DOUBLE);
            }

            ps.setString(9, dietPlan.getRecipe());
            ps.setInt(10, dietPlan.getPlanId());

            ps.executeUpdate();
        }
    }


    private void deleteDietPlan(int dietId) throws SQLException {
        String query = "DELETE FROM diet_plan WHERE dietId = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, dietId);
            ps.executeUpdate();
        }
    }
    public void manageUser(User user) throws Exception {
        Scanner scanner = new Scanner(System.in);

        try {
            while (true) {
                System.out.println("\n--- User Management Menu ---");
                System.out.println("1. View Users");
                System.out.println("2. Add New User");
                System.out.println("3. Update Existing User");
                System.out.println("4. Delete User");
                System.out.println("5. Back to Dashboard");
                System.out.print("Enter your choice: ");

                int action = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (action) {
                    case 1:  // View Users
                        System.out.print("Enter Email to search (or press Enter to view all): ");
                        String email = scanner.nextLine();

                        String query = "SELECT * FROM user";
                        if (!email.isEmpty()) {
                            query += " WHERE uemail = ?";
                        }

                        try (PreparedStatement ps = connection.prepareStatement(query)) {
                            if (!email.isEmpty()) {
                                ps.setString(1, email);
                            }

                            try (ResultSet rs = ps.executeQuery()) {
                                boolean found = false;
                                while (rs.next()) {
                                    User u = new User();
                                    u.setUserId(rs.getInt("uid"));
                                    u.setName(rs.getString("uname"));
                                    u.setEmail(rs.getString("uemail"));
                                    u.setPassword(rs.getString("upass"));
                                    u.setAge(rs.getInt("uage"));
                                    u.setGender(rs.getString("ugender"));
                                    u.setHeight(rs.getFloat("uheight"));
                                    u.setWeight(rs.getFloat("uweight"));
                                    u.setGoal(rs.getString("ugoal"));
                                    u.setUphone(rs.getString("uphone"));
                                    u.setGymName(rs.getString("gname"));
                                    u.setUserAddress(rs.getString("uAdd"));
                                    u.setMembershipStatus(rs.getString("membershipstatus"));
                                    u.setMembershipType(rs.getString("membershiptype"));
                                    Date start = rs.getDate("membershipstart");
                                    if (start != null) u.setMembershipStartDate(start.toLocalDate());
                                    Date end = rs.getDate("membershipend");
                                    if (end != null) u.setMembershipEndDate(end.toLocalDate());
                                    u.setBMI(rs.getFloat("ubmi"));
                                    u.setPrice(rs.getDouble("price"));
                                    u.setDisease(rs.getString("udisease"));
                                    u.setDiseaseType(rs.getString("udiseaseName"));
                                    u.setLevel(rs.getString("ulevel"));

                                    System.out.println(u.toString());
                                    found = true;
                                }
                                if (!found) {
                                    System.out.println("No user(s) found.");
                                }
                            }
                        }
                        break;

                    case 2: // Add new user
                        addUser(user);
                        break;

                    case 3: // Update existing user
                        System.out.print("Enter User ID to update: ");
                        user.setUserId(scanner.nextInt());
                        scanner.nextLine();
                        updateUser(user);
                        break;

                    case 4: // Delete user
                        System.out.print("Enter User ID to delete: ");
                        int uid = scanner.nextInt();
                        deleteUser(uid);
                        System.out.println("User deleted successfully.");
                        break;

                    case 5:
                        return;

                    default:
                        System.out.println("Invalid choice. Please enter a number 1–5.");
                }
            }
        } catch (Exception e) {
            System.out.println("Enter valid inputs!");
        }
    }
    private boolean addUser(User user) throws Exception {
        String query = "INSERT INTO user (uname, uemail, upass, uage, ugender, uheight, uweight, ugoal, uphone, gname, uAdd, membershipstatus, membershiptype, membershipstart, membershipend, ubmi, price, udisease, udiseaseName, ulevel) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setInt(4, user.getAge());
            ps.setString(5, user.getGender());
            ps.setFloat(6, user.getHeight());
            ps.setFloat(7, user.getWeight());
            ps.setString(8, user.getGoal());
            ps.setString(9, user.getUphone());
            ps.setString(10, user.getGymName());
            ps.setString(11, user.getUserAddress());
            ps.setString(12, user.getMembershipStatus());
            ps.setString(13, user.getMembershipType());
            ps.setDate(14, Date.valueOf(user.getMembershipStartDate()));
            ps.setDate(15, Date.valueOf(user.getMembershipEndDate()));
            ps.setFloat(16, user.getbmi());
            ps.setDouble(17, user.getPrice());
            ps.setString(18, user.getDisease());
            ps.setString(19, user.getDiseaseType());
            ps.setString(20, user.getLevel());

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
    private void updateUser(User user) throws Exception {
        String query = "UPDATE user SET uname=?, uemail=?, upass=?, uage=?, ugender=?, uheight=?, uweight=?, ugoal=?, uphone=?, gname=?, uAdd=?, membershipstatus=?, membershiptype=?, membershipstart=?, membershipend=?, ubmi=?, price=?, udisease=?, udiseaseName=?, ulevel=? WHERE uid=?";

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setInt(4, user.getAge());
            ps.setString(5, user.getGender());
            ps.setFloat(6, user.getHeight());
            ps.setFloat(7, user.getWeight());
            ps.setString(8, user.getGoal());
            ps.setString(9, user.getUphone());
            ps.setString(10, user.getGymName());
            ps.setString(11, user.getUserAddress());
            ps.setString(12, user.getMembershipStatus());
            ps.setString(13, user.getMembershipType());
            ps.setDate(14, Date.valueOf(user.getMembershipStartDate()));
            ps.setDate(15, Date.valueOf(user.getMembershipEndDate()));
            ps.setFloat(16, user.getbmi());
            ps.setDouble(17, user.getPrice());
            ps.setString(18, user.getDisease());
            ps.setString(19, user.getDiseaseType());
            ps.setString(20, user.getLevel());
            ps.setInt(21, user.getUserId());
            ps.executeUpdate();
        }
    }
    private void deleteUser(int uid) throws Exception {
        String query = "DELETE FROM user WHERE uid = ?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, uid);
            ps.executeUpdate();
        }
    }
    public void manageStaff(Staff staff) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Staff Management Menu ---");
            System.out.println("1. View Staff");
            System.out.println("2. Add New Staff");
            System.out.println("3. Update Staff");
            System.out.println("4. Delete Staff");
            System.out.println("5. Back to Dashboard");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: // View staff
                    System.out.print("Enter Staff ID to search (or to view All staff press enter): ");
                    String input = scanner.nextLine();
                    String query = "SELECT * FROM gym_staff";
                    if (!input.isEmpty()) query += " WHERE staffId = ?";

                    try (PreparedStatement ps = connection.prepareStatement(query)) {
                        if (!input.isEmpty()) ps.setInt(1, Integer.parseInt(input));

                        try (ResultSet rs = ps.executeQuery()) {
                            boolean found = false;
                            while (rs.next()) {
                                Staff s = new Staff();
                                s.setStaffId(rs.getInt("staffId"));
                                s.setGid(rs.getInt("gid"));
                                s.setName(rs.getString("name"));
                                s.setEmail(rs.getString("email"));
                                s.setPhone(rs.getString("phone"));
                                s.setRole(rs.getString("role"));
                                s.setSalary(rs.getDouble("salary"));
                                Date hire = rs.getDate("hireDate");
                                if (hire != null) s.setHireDate(hire.toLocalDate());
                                s.setShift(rs.getString("shift"));
                                s.setAddress(rs.getString("address"));
                                s.setStatus(rs.getString("status"));

                                System.out.println(s);
                                found = true;
                            }
                            if (!found) System.out.println("No staff found.");
                        }
                    }
                    break;

                case 2: // Add staff
                    addStaff(staff);
                    break;

                case 3: // Update staff
                    System.out.print("Enter Staff ID to update: ");
                    staff.setStaffId(scanner.nextInt());
                    scanner.nextLine();
                    updateStaff(staff);
                    break;

                case 4: // Delete staff
                    System.out.print("Enter Staff ID to delete: ");
                    int staffId = scanner.nextInt();
                    deleteStaff(staffId);
                    System.out.println("Staff deleted successfully.");
                    break;

                case 5: // Back
                    return;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    private boolean addStaff(Staff staff) throws SQLException {
        String query = "INSERT INTO gym_staff (gid, name, email, phone, role, salary, hireDate, shift, address, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Admin ID (gid) or leave blank: ");
        String gidStr = scanner.nextLine();
        staff.setGid(gidStr.isEmpty() ? 0 : Integer.parseInt(gidStr));

        System.out.print("Enter Name: ");
        staff.setName(scanner.nextLine());

        System.out.print("Enter Email: ");
        staff.setEmail(scanner.nextLine());

        System.out.print("Enter Phone: ");
        staff.setPhone(scanner.nextLine());

        System.out.print("Enter Role (Trainer, Manager, Receptionist, etc.): ");
        staff.setRole(scanner.nextLine());

        System.out.print("Enter Salary: ");
        String salStr = scanner.nextLine();
        staff.setSalary(salStr.isEmpty() ? null : Double.parseDouble(salStr));

        System.out.print("Enter Hire Date (yyyy-mm-dd) or leave blank: ");
        String dateStr = scanner.nextLine();
        staff.setHireDate(dateStr.isEmpty() ? null : LocalDate.parse(dateStr));

        System.out.print("Enter Shift (Morning/Evening): ");
        staff.setShift(scanner.nextLine());

        System.out.print("Enter Address: ");
        staff.setAddress(scanner.nextLine());

        System.out.print("Enter Status (Active/Inactive): ");
        staff.setStatus(scanner.nextLine());

        try (PreparedStatement ps = connection.prepareStatement(query)) {
            if (staff.getGid() != 0) ps.setInt(1, staff.getGid());
            else ps.setNull(1, java.sql.Types.INTEGER);
            ps.setString(2, staff.getName());
            ps.setString(3, staff.getEmail());
            ps.setString(4, staff.getPhone());
            ps.setString(5, staff.getRole());
            if (staff.getSalary() != null) ps.setDouble(6, staff.getSalary());
            else ps.setNull(6, java.sql.Types.DECIMAL);
            if (staff.getHireDate() != null) ps.setDate(7, java.sql.Date.valueOf(staff.getHireDate()));
            else ps.setNull(7, java.sql.Types.DATE);
            ps.setString(8, staff.getShift());
            ps.setString(9, staff.getAddress());
            ps.setString(10, staff.getStatus());

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
    private void updateStaff(Staff staff) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nSelect field to update:");
            System.out.println("1. Name");
            System.out.println("2. Email");
            System.out.println("3. Phone");
            System.out.println("4. Role");
            System.out.println("5. Salary");
            System.out.println("6. Hire Date");
            System.out.println("7. Shift");
            System.out.println("8. Address");
            System.out.println("9. Status");
            System.out.println("0. Done Updating");
            System.out.print("Choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: System.out.print("Enter Name: "); staff.setName(scanner.nextLine()); break;
                case 2: System.out.print("Enter Email: "); staff.setEmail(scanner.nextLine()); break;
                case 3: System.out.print("Enter Phone: "); staff.setPhone(scanner.nextLine()); break;
                case 4: System.out.print("Enter Role: "); staff.setRole(scanner.nextLine()); break;
                case 5:
                    System.out.print("Enter Salary: ");
                    String salStr = scanner.nextLine();
                    staff.setSalary(salStr.isEmpty() ? null : Double.parseDouble(salStr));
                    break;
                case 6:
                    System.out.print("Enter Hire Date (yyyy-mm-dd): ");
                    String dateStr = scanner.nextLine();
                    staff.setHireDate(dateStr.isEmpty() ? null : LocalDate.parse(dateStr));
                    break;
                case 7: System.out.print("Enter Shift: "); staff.setShift(scanner.nextLine()); break;
                case 8: System.out.print("Enter Address: "); staff.setAddress(scanner.nextLine()); break;
                case 9: System.out.print("Enter Status: "); staff.setStatus(scanner.nextLine()); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        String query = "UPDATE gym_staff SET name=?, email=?, phone=?, role=?, salary=?, hireDate=?, shift=?, address=?, status=? " +
                "WHERE staffId=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, staff.getName());
            ps.setString(2, staff.getEmail());
            ps.setString(3, staff.getPhone());
            ps.setString(4, staff.getRole());
            if (staff.getSalary() != null) ps.setDouble(5, staff.getSalary());
            else ps.setNull(5, java.sql.Types.DECIMAL);
            if (staff.getHireDate() != null) ps.setDate(6, java.sql.Date.valueOf(staff.getHireDate()));
            else ps.setNull(6, java.sql.Types.DATE);
            ps.setString(7, staff.getShift());
            ps.setString(8, staff.getAddress());
            ps.setString(9, staff.getStatus());
            ps.setInt(10, staff.getStaffId());

            ps.executeUpdate();
        }
    }
    private void deleteStaff(int staffId) throws SQLException {
        String query = "DELETE FROM gym_staff WHERE staffId=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, staffId);
            ps.executeUpdate();
        }
    }
    public void manageEquipments(Equipment equipment) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Equipment Management Menu ---");
            System.out.println("1. View Equipments");
            System.out.println("2. Add New Equipment");
            System.out.println("3. Update Equipment");
            System.out.println("4. Delete Equipment");
            System.out.println("5. Back to Dashboard");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: // View equipments
                    System.out.print("Enter Equipment ID to search (or press Enter to view all): ");
                    String input = scanner.nextLine();
                    String query = "SELECT * FROM gym_equipments";
                    if (!input.isEmpty()) query += " WHERE equipmentId=?";

                    try (PreparedStatement ps = connection.prepareStatement(query)) {
                        if (!input.isEmpty()) ps.setInt(1, Integer.parseInt(input));
                        try (ResultSet rs = ps.executeQuery()) {
                            boolean found = false;
                            while (rs.next()) {
                                Equipment e = new Equipment();
                                e.setEquipmentId(rs.getInt("equipmentId"));
                                e.setGid(rs.getInt("gid"));
                                e.setEquipmentName(rs.getString("equipmentName"));
                                e.setCategory(rs.getString("category"));
                                Date purchase = rs.getDate("purchaseDate");
                                if (purchase != null) e.setPurchaseDate(purchase.toLocalDate());
                                e.setQuantity(rs.getInt("quantity"));
                                e.setPrice(rs.getDouble("price"));
                                Date warranty = rs.getDate("warrantyEnd");
                                if (warranty != null) e.setWarrantyEnd(warranty.toLocalDate());
                                e.setLocation(rs.getString("location"));

                                System.out.println(e);
                                found = true;
                            }
                            if (!found) System.out.println("No equipment found.");
                        }
                    }
                    break;

                case 2: addEquipment(equipment); break;

                case 3:
                    System.out.print("Enter Equipment ID to update: ");
                    equipment.setEquipmentId(scanner.nextInt());
                    scanner.nextLine();
                    updateEquipment(equipment);
                    break;

                case 4:
                    System.out.print("Enter Equipment ID to delete: ");
                    int equipmentId = scanner.nextInt();
                    deleteEquipment(equipmentId);
                    System.out.println("Equipment deleted successfully.");
                    break;

                case 5: return;

                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
    private boolean addEquipment(Equipment equipment) throws SQLException {
        String query = "INSERT INTO gym_equipments (gid, equipmentName, category, purchaseDate, quantity, price, warrantyEnd, location) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Admin ID (gid) or leave blank: ");
        String gidStr = scanner.nextLine();
        equipment.setGid(gidStr.isEmpty() ? 0 : Integer.parseInt(gidStr));

        System.out.print("Enter Equipment Name: ");
        equipment.setEquipmentName(scanner.nextLine());

        System.out.print("Enter Category (Cardio/Strength/Flexibility): ");
        equipment.setCategory(scanner.nextLine());

        System.out.print("Enter Purchase Date (yyyy-mm-dd) or leave blank: ");
        String purchaseStr = scanner.nextLine();
        equipment.setPurchaseDate(purchaseStr.isEmpty() ? null : LocalDate.parse(purchaseStr));

        System.out.print("Enter Quantity: ");
        String qtyStr = scanner.nextLine();
        equipment.setQuantity(qtyStr.isEmpty() ? 1 : Integer.parseInt(qtyStr));

        System.out.print("Enter Price: ");
        String priceStr = scanner.nextLine();
        equipment.setPrice(priceStr.isEmpty() ? null : Double.parseDouble(priceStr));

        System.out.print("Enter Warranty End Date (yyyy-mm-dd) or leave blank: ");
        String warrantyStr = scanner.nextLine();
        equipment.setWarrantyEnd(warrantyStr.isEmpty() ? null : LocalDate.parse(warrantyStr));

        System.out.print("Enter Location (e.g., Floor 1, Cardio Section): ");
        equipment.setLocation(scanner.nextLine());


        try (PreparedStatement ps = connection.prepareStatement(query)) {
            if (equipment.getGid() != 0) ps.setInt(1, equipment.getGid());
            else ps.setNull(1, java.sql.Types.INTEGER);
            ps.setString(2, equipment.getEquipmentName());
            ps.setString(3, equipment.getCategory());
            if (equipment.getPurchaseDate() != null) ps.setDate(4, java.sql.Date.valueOf(equipment.getPurchaseDate()));
            else ps.setNull(4, java.sql.Types.DATE);
            ps.setInt(5, equipment.getQuantity());
            if (equipment.getPrice() != null) ps.setDouble(6, equipment.getPrice());
            else ps.setNull(6, java.sql.Types.DECIMAL);
            if (equipment.getWarrantyEnd() != null) ps.setDate(7, java.sql.Date.valueOf(equipment.getWarrantyEnd()));
            else ps.setNull(7, java.sql.Types.DATE);
            ps.setString(8, equipment.getLocation());

            int rows = ps.executeUpdate();
            return rows > 0;
        }
    }
    private void updateEquipment(Equipment equipment) throws SQLException {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nSelect field to update:");
            System.out.println("1. Equipment Name");
            System.out.println("2. Category");
            System.out.println("3. Purchase Date");
            System.out.println("4. Quantity");
            System.out.println("5. Price");
            System.out.println("6. Warranty End Date");
            System.out.println("7. Location");
            System.out.println("0. Done Updating");
            System.out.print("Choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1: System.out.print("Enter Equipment Name: "); equipment.setEquipmentName(scanner.nextLine()); break;
                case 2: System.out.print("Enter Category: "); equipment.setCategory(scanner.nextLine()); break;
                case 3:
                    System.out.print("Enter Purchase Date (yyyy-mm-dd): ");
                    String pDate = scanner.nextLine();
                    equipment.setPurchaseDate(pDate.isEmpty() ? null : LocalDate.parse(pDate));
                    break;
                case 4:
                    System.out.print("Enter Quantity: ");
                    String qty = scanner.nextLine();
                    equipment.setQuantity(qty.isEmpty() ? 1 : Integer.parseInt(qty));
                    break;
                case 5:
                    System.out.print("Enter Price: ");
                    String price = scanner.nextLine();
                    equipment.setPrice(price.isEmpty() ? null : Double.parseDouble(price));
                    break;
                case 6:
                    System.out.print("Enter Warranty End Date (yyyy-mm-dd): ");
                    String wDate = scanner.nextLine();
                    equipment.setWarrantyEnd(wDate.isEmpty() ? null : LocalDate.parse(wDate));
                    break;
                case 7: System.out.print("Enter Location: "); equipment.setLocation(scanner.nextLine()); break;
                case 0: break;
                default: System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        String query = "UPDATE gym_equipments SET equipmentName=?, category=?, purchaseDate=?, quantity=?, price=?, warrantyEnd=?, location=? " +
                "WHERE equipmentId=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, equipment.getEquipmentName());
            ps.setString(2, equipment.getCategory());
            if (equipment.getPurchaseDate() != null) ps.setDate(3, java.sql.Date.valueOf(equipment.getPurchaseDate()));
            else ps.setNull(3, java.sql.Types.DATE);
            ps.setInt(4, equipment.getQuantity());
            if (equipment.getPrice() != null) ps.setDouble(5, equipment.getPrice());
            else ps.setNull(5, java.sql.Types.DECIMAL);
            if (equipment.getWarrantyEnd() != null) ps.setDate(6, java.sql.Date.valueOf(equipment.getWarrantyEnd()));
            else ps.setNull(6, java.sql.Types.DATE);
            ps.setString(7, equipment.getLocation());
            ps.setInt(8, equipment.getEquipmentId());

            ps.executeUpdate();
        }
    }
    private void deleteEquipment(int equipmentId) throws SQLException {
        String query = "DELETE FROM gym_equipments WHERE equipmentId=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, equipmentId);
            ps.executeUpdate();
        }
    }
    public void updateAdminProfileInDB(Admin admin) throws SQLException {
        String query = "UPDATE admin SET name=?, email=?, password=?, phone=?, address=? WHERE gid=?";
        try (PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, admin.getName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            ps.setString(4, admin.getPhoneNumber());
            ps.setString(5, admin.getGymAddress());
            ps.setInt(6, admin.getGymId());
            ps.executeUpdate();
        }
    }


}

