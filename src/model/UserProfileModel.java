package model;

public class UserProfileModel {

    private String fullName;
    private String email;
    private String phone;
    private String deliveryAddress;

    public UserProfileModel() {
    }

    public UserProfileModel(
            String fullName,
            String email,
            String phone,
            String deliveryAddress) {

        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }
}