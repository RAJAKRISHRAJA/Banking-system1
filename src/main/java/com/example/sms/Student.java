package com.example.sms;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Student {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @NotBlank @Column(unique = true) private String rollNo;
  @NotBlank private String name;
  @NotBlank @Email @Column(unique = true) private String email;
  @NotBlank private String department;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getRollNo() { return rollNo; }
  public void setRollNo(String v) { rollNo = v; }
  public String getName() { return name; }
  public void setName(String v) { name = v; }
  public String getEmail() { return email; }
  public void setEmail(String v) { email = v; }
  public String getDepartment() { return department; }
  public void setDepartment(String v) { department = v; }
}
