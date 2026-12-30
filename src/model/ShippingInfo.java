package model;

public class ShippingInfo {

    private String fullName;
    private String email;
    private String phone;
    private String country;
    private String province;
    private String district;
    private String city;
    private String landmark;

    public ShippingInfo(String fullName, String email, String phone,
                        String country, String province, String district,
                        String city, String landmark) {

        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.country = country;
        this.province = province;
        this.district = district;
        this.city = city;
        this.landmark = landmark;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getCountry() {
        return country;
    }

    public String getProvince() {
        return province;
    }

    public String getDistrict() {
        return district;
    }

    public String getCity() {
        return city;
    }

    public String getLandmark() {
        return landmark;
    }
}