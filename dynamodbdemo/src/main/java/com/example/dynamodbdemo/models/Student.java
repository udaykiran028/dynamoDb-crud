package com.example.dynamodbdemo.models;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@DynamoDbBean
public class Student {

    private String studentId;   // Partition key (StudentID)
    private String courseId;    // Sort key / also used by GSI
    private String major;
    private Integer year;
    private String studentName;

    public Student() { }

    @DynamoDbPartitionKey
    @DynamoDbAttribute("StudentID")
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    @DynamoDbSortKey
    @DynamoDbSecondaryPartitionKey(indexNames = "CourseID-index")
    @DynamoDbAttribute("CourseID")
    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }

    @DynamoDbAttribute("Major")
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    @DynamoDbAttribute("Year")
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }

    @DynamoDbAttribute("StudentName")
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
}
