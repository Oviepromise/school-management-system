package com.school;

public class Student {
    private String name;
    private String admissionNumber;
    private String classLevel;
    private int age;

    public Student(String name, String admissionNumber, String classLevel, int age) {
        this.name = name;
        this.admissionNumber = admissionNumber;
        setClassLevel(classLevel);
        this.age = age;
    }

    public String getName() { return name; }
    public String getAdmissionNumber() { return admissionNumber; }
    public String getClassLevel() { return classLevel; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }

    public void setClassLevel(String classLevel) {
        if (classLevel.equals("JSS1") || classLevel.equals("JSS2") ||
                classLevel.equals("JSS3") || classLevel.equals("SSS1") ||
                classLevel.equals("SSS2") || classLevel.equals("SSS3")) {
            this.classLevel = classLevel;
        } else {
            System.out.println("Invalid class! Use JSS1-JSS3 or SSS1-SSS3");
            this.classLevel = "JSS1";
        }
    }

    public void display() {
        System.out.println(name + " | " + admissionNumber + " | " + classLevel + " | Age: " + age);
    }
}