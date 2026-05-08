package com.codegnan.dto.request;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class MarkRequest {
@NotNull(message="studentId is requred")
private Integer studentId;
@NotNull(message="subjectId is requred")
private Integer subjectId;
@NotNull(message="examId is requred")
private Integer examId;
@NotNull(message="Score is requred")
@Min(value=0,message="Score must be at least 0.")
@Max(value=100,message="Score must not exceed 100.")
private Integer score;
public MarkRequest() {
	super();
	// TODO Auto-generated constructor stub
}
public Integer getStudentId() {
	return studentId;
}
public void setStudentId(Integer studentId) {
	this.studentId = studentId;
}
public Integer getSubjectId() {
	return subjectId;
}
public void setSubjectId(Integer subjectId) {
	this.subjectId = subjectId;
}
public Integer getExamId() {
	return examId;
}
public void setExamId(Integer examId) {
	this.examId = examId;
}
public Integer getScore() {
	return score;
}
public void setScore(Integer score) {
	this.score = score;
}
}
