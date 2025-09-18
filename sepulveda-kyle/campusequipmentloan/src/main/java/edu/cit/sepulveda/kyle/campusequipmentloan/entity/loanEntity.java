package edu.cit.sepulveda.kyle.campusequipmentloan.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "Loan")
public class loanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "equipment_id", nullable = false)
    private equipmentEntity equipment;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private studentEntity student;

    private LocalDate startDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    private String status;
    @Transient
    private String loanResponse;


    private double penalty;

    public loanEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getPenalty() {return penalty;}

    public void setPenalty(double penalty) {this.penalty = penalty;}

    public equipmentEntity getEquipment() { return equipment; }
    public void setEquipment(equipmentEntity equipment) { this.equipment = equipment; }

    public studentEntity getStudent() { return student; }
    public void setStudent(studentEntity student) { this.student = student; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getLoanResponse() { return loanResponse; }

    public void setLoanResponse(String loanResponse) { this.loanResponse = loanResponse; }
}
