package edu.cit.sepulveda.kyle.campusequipmentloan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Staff")
public class staffEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long staff_id;

    private String name;
    private String email;
    private String password;
    public staffEntity(){

    }

    public long getStaff_id() {
        return staff_id;
    }

    public void setStaff_id(long staff_id) {
        this.staff_id = staff_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
