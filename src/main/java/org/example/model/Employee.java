package org.example.model;

public  abstract class Employee {

  private int id;
  private String name;

  public Employee(String name){
      this.name=name;
  }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {

      return name;
    }


     public abstract double calculateSalary();
     public abstract String getEmployeeType();



}
