package edu.cit.sepulveda.kyle.campusequipmentloan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Student")
public class studentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long student_id;
    private int studentNo;
    private String name;
    private  String email;
    private String password;

    public studentEntity(){

    }
    public Long getStudent_id(){
        return student_id;
    }
    public void setStudent_id(long student_id){
        this.student_id = student_id;
    }

    public void setStudentNo(int studentNo) {
        this.studentNo = studentNo;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getStudentNo(){
        return  studentNo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
