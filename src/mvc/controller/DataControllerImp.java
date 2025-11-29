package mvc.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mvc.model.Student;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mvc.controller.DataController;
import mvc.model.Course;
import mvc.model.Registering;
import mvc.model.Subject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author hoang
 */
public class DataControllerImp implements DataController {

    @Override
    public <T> void writeToFile(ArrayList<T> data, String fileName) {
        try (FileOutputStream fos = new FileOutputStream(fileName); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(data);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public <T> ArrayList<T> readDataFromFile(String fileName) {
        ArrayList<T> data = new ArrayList<>();
        File file = new File(fileName);
        if (file.length() > 0) {
            try (FileInputStream fis = new FileInputStream(file); ObjectInputStream ois = new ObjectInputStream(fis)) {
                data = (ArrayList<T>) ois.readObject();
            } catch (FileNotFoundException ex) {
                ex.printStackTrace();
            } catch (IOException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        }
        return data;
    }

    @Override
    public void sortSubjectByNameASC(ArrayList<Subject> subjects) {
        subjects.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
    }

    @Override
    public void sortSubjectByNameDESC(ArrayList<Subject> subjects) {
        subjects.sort((s1, s2) -> s2.getName().compareTo(s1.getName()));
    }

    @Override
    public void sortSubjectByNumOfLessonASC(ArrayList<Subject> subjects) {
        subjects.sort((s1, s2) -> s1.getNumOfLesson() - s2.getNumOfLesson());
    }

    @Override
    public void sortSubjectByNumOfLessonDESC(ArrayList<Subject> subjects) {
        subjects.sort((s1, s2) -> s2.getNumOfLesson() - s1.getNumOfLesson());
    }

    @Override
    public ArrayList<Subject> searchSubjectByName(ArrayList<Subject> subjects,
            String key) {
        ArrayList<Subject> resultList = new ArrayList<>();
        String regex = ".*" + key + ".*";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        Matcher matcher;

        for (Subject subject : subjects) {
            matcher = pattern.matcher(subject.getName());
            if (matcher.matches()) {
                resultList.add(subject);
            }
        }
        return resultList;
    }

    @Override
    public ArrayList<Subject> searchSubjectByLessonRange(ArrayList<Subject> subjects, int fromVal, int toVal) {
        ArrayList<Subject> resultList = new ArrayList<>();
        for (Subject subject : subjects) {
            if (subject.getNumOfLesson() >= fromVal
                    && subject.getNumOfLesson() <= toVal) {
                resultList.add(subject);
            }
        }
        return resultList;
    }

    @Override
    public void sortStudentByNameASC(ArrayList<Student> students) {
        students.sort((s1, s2) -> s1.getFirstName().compareTo(s2.getFirstName()));
    }

    @Override
    public void sortStudentByNameDESC(ArrayList<Student> students) {
        students.sort((s1, s2) -> s2.getFirstName().compareTo(s1.getFirstName()));
    }

    @Override
    public void sortStudentByStudentIdASC(ArrayList<Student> students) {
        students.sort((s1, s2) -> s1.getStudentId().compareTo(s2.getStudentId()));
    }

    @Override
    public ArrayList<Student> searchStudentByName(ArrayList<Student> students,
            String name) {
        ArrayList<Student> result = new ArrayList<>();
        var regex = ".*" + name + ".*";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        for (Student student : students) {
            var fullName = student.getFullName();
            Matcher matcher = pattern.matcher(fullName);
            if (matcher.matches()) {
                result.add(student);
            }
        }
        return result;
    }

    @Override
    public ArrayList<Student> searchStudentById(ArrayList<Student> students,
            String id) {
        ArrayList<Student> result = new ArrayList<>();
        var regex = ".*" + id + ".*";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        for (Student student : students) {
            var studentId = student.getStudentId();
            Matcher matcher = pattern.matcher(studentId);
            if (matcher.matches()) {
                result.add(student);
            }
        }
        return result;
    }

    @Override
    public ArrayList<Student> searchStudentByMajor(ArrayList<Student> students,
            String major) {
        ArrayList<Student> result = new ArrayList<>();
        var regex = ".*" + major + ".*";
        Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
        for (Student student : students) {
            Matcher matcher = pattern.matcher(student.getMajor());
            if (matcher.matches()) {
                result.add(student);
            }
        }
        return result;
    }

    @Override
    public void sortRegisteringByStudentNameAZ(ArrayList<Registering> r) {
        r.sort((r1, r2) -> (r1.getStudent().getFirstName()
                .compareTo(r2.getStudent().getFirstName())));

    }

    @Override
    public void sortRegisteringByStudentNameZA(ArrayList<Registering> r) {
        r.sort((r1, r2) -> (r2.getStudent().getFirstName()
                .compareTo(r1.getStudent().getFirstName())));
    }

    @Override
    public void sortRegisteringByRegisterTimeEL(ArrayList<Registering> r) {
        r.sort((r1, r2) -> (int) (r1.getRegistedDate().getTime()
                - r2.getRegistedDate().getTime()));
    }

    @Override
    public void sortRegisteringByRegisterTimeLE(ArrayList<Registering> r) {
        r.sort((r1, r2) -> (int) (r2.getRegistedDate().getTime()
                - r1.getRegistedDate().getTime()));
    }

    @Override
    public ArrayList<Registering> searchReByStudentName(
            ArrayList<Registering> rs, String name) {
        ArrayList<Registering> result = new ArrayList<>();
        Pattern pattern = Pattern.compile(
                ".*" + name + ".*", Pattern.CASE_INSENSITIVE);
        for (var r : rs) {
            Matcher matcher = pattern.matcher(r.getStudent().getFullName());
            if (matcher.matches()) {
                result.add(r);
            }
        }
        return result;
    }

    @Override
    public ArrayList<Registering> searchReByRegisterTime(
            ArrayList<Registering> rs, Date fromDate, Date toDate) {
        ArrayList<Registering> result = new ArrayList<>();
        long deltaTime = 24 * 60 * 60 * 1000 - 1;
        for (var r : rs) {
            if (fromDate.getTime() <= r.getRegistedDate().getTime()
                    && (toDate.getTime() + deltaTime
                    >= r.getRegistedDate().getTime())) {
                result.add(r);
            }
        }
        return result;
    }



    @Override
    public ArrayList<Course> createCourse(
            ArrayList<Registering> rs, ArrayList<Subject> subjects) {

        ArrayList<Course> courses = new ArrayList<>();

        for (var s : subjects) {
            Course course = new Course();
            course.setName(s.getName());
            for (var r : rs) {
                if (r.getSubject().getName().compareTo(s.getName()) == 0) {
                    course.addToCourse(r);
                }
            }

            if (course.getRegisterings().size() > 0) {
                courses.add(course);
            }
        }

        return courses;
    }

}
