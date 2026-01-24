



public class Admin extends Main {
    private int gymId;
    private String name;
    private String email;
    private String password;
    private String gymAddress;
    private String Gym;
    private String phoneNumber;
    // Setter methods/.

    public void setGymId(int gymId) {
        this.gymId = gymId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setGymAddress(String gymAddress) {
        this.gymAddress = gymAddress;
    }

    public void setGym(String Gym) {
        this.Gym = Gym;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    // Getter methods
    public int getGymId() {
        return gymId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getGymAddress() {
        return gymAddress;
    }

    public String getGym() {
        return Gym;
    }
    @Override
    public String toString() {
        return "\n========== ADMIN DETAILS ==========\n" +
                "Gym ID        : " + gymId + "\n" +
                "Name          : " + name + "\n" +
                "Email         : " + email + "\n" +
                "Phone Number  : " + phoneNumber + "\n" +
                "Gym Name      : " + Gym + "\n" +
                "Gym Address   : " + gymAddress + "\n";
    }

}
