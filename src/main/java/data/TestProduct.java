package data;

//POJO class to hold the structure of a test user

public class TestProduct {
    private String city;
    private String address1;
    private String zipPostalCode;
    private String phNum;

    //Default constructor is required by Jackson
    public TestProduct(){}
    public TestProduct(String city, String address1, String zipPostalCode, String phNum){

        this.city = city;
        this.address1 = address1;
        this.zipPostalCode = zipPostalCode;
        this.phNum = phNum;

    }

    //Getters & Setters (IntelliJ can generate these automatically)
    public String getCity() {return city;}
    public void setCity(String city) {this.city = city;}

    public String getAddress1() {return address1;}
    public void setAddress1(String address1) {this.address1 = address1;}

    public String getZipPostalCode() {return zipPostalCode;}
    public void setZipPostalCode(String zipPostalCode) {this.zipPostalCode = zipPostalCode;}

    public String getPhNum() {return phNum;}
    public void setPhNum(String phNum) {
    this.phNum = phNum;}

    //Helper method to create a unique password
//    public String getUniquePassword() {
//        return password + System.currentTimeMillis() + "99";
//    }

    //Helper method to create a unique email address
//    public String getUniqueEmail() {
//        return emailPrefix + System.currentTimeMillis() + "@test.com";
//    }
    //Helper method to create unique zipPostalCode
    public String getUniquePostalCode() {
        return zipPostalCode = String.valueOf(Math.toIntExact(System.currentTimeMillis()));
    }

    //Helper method to create unique PhNum
    public String getUniquePhNum() {
        return phNum = String.valueOf(Math.toIntExact(System.currentTimeMillis()));
    }
}
