/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.controller;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import mvc.model.Course;
import mvc.model.Registering;
import mvc.model.Student;
import mvc.model.Subject;

/**
 *
 * @author hoang
 */
public interface DataController {

    int SUBJECT = 1;
    int STUDENT = 2;
    int REGISTERING = 3;
    String SUBJECT_FILE = "SUBJECT.DAT";
    String STUDENT_FILE = "STUDENT.DAT";
    String REGISTERING_FILE = "STU_REGISTER.DAT";

    <T> void writeToFile(ArrayList<T> data, String fileName);

    <T> ArrayList<T> readDataFromFile(String fileName);

    void sortSubjectByNameASC(ArrayList<Subject> subjects);

    void sortSubjectByNameDESC(ArrayList<Subject> subjects);

    void sortSubjectByNumOfLessonASC(ArrayList<Subject> subjects);

    void sortSubjectByNumOfLessonDESC(ArrayList<Subject> subjects);

    ArrayList<Subject> searchSubjectByName(ArrayList<Subject> subjects, String key);

    ArrayList<Subject> searchSubjectByLessonRange(ArrayList<Subject> subjects,
            int fromVal, int toVal);

    void sortStudentByNameASC(ArrayList<Student> students);

    void sortStudentByNameDESC(ArrayList<Student> students);

    void sortStudentByStudentIdASC(ArrayList<Student> students);

    ArrayList<Student> searchStudentByName(ArrayList<Student> students, String name);

    ArrayList<Student> searchStudentById(ArrayList<Student> students, String id);

    ArrayList<Student> searchStudentByMajor(ArrayList<Student> students, String major);

    void sortRegisteringByStudentNameAZ(ArrayList<Registering> r);

    void sortRegisteringByStudentNameZA(ArrayList<Registering> r);

    void sortRegisteringByRegisterTimeEL(ArrayList<Registering> r);

    void sortRegisteringByRegisterTimeLE(ArrayList<Registering> r);

    ArrayList<Registering> searchReByStudentName(ArrayList<Registering> r, String name);
    
    ArrayList<Registering> searchReByRegisterTime(ArrayList<Registering> r,
            Date fromDate, Date toDate);

    ArrayList<Course> createCourse(ArrayList<Registering> r, ArrayList<Subject> subjects);

//    boolean isRegisterable(ArrayList<Registering> registerings, Student s);
}