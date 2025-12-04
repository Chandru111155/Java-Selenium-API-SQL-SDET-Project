package data;

//POJO class to hold the structure of a test user

public class TestUser {
    private String firstName;
    private String lastName;
    private String password;
    private String emailPrefix;

    //Default constructor is required by Jackson
    public TestUser(){}

    //Getters & Setters (IntelliJ can generate these automatically)
    public String getFirstName() {return firstName;}
    public void setFirstName(String firstName) {this.firstName = firstName;}

    public String getLastName() {return lastName;}
    public void setLastName(String lastName) {this.lastName = lastName;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public String getEmailPrefix() {return emailPrefix;}
    public void setEmailPrefix(String emailPrefix) {this.emailPrefix = emailPrefix;}

    //Helper method to create a unique password
//    public String getUniquePassword() {
//        return password + System.currentTimeMillis() + "99";
//    }

    //Helper method to create a unique email address
    public String getUniqueEmail() {
        return emailPrefix + System.currentTimeMillis() + "@test.com";
    }
}
