/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mvc.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author hoang
 */
public class Course implements Serializable {

    private String name;
    private ArrayList<Registering> registerings;

    public Course() {
        name = "";
        registerings = new ArrayList<>();
    }

    public Course(String name, ArrayList<Registering> registerings) {
        this.name = name;
        this.registerings = registerings;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Registering> getRegisterings() {
        return registerings;
    }

    public void setRegisterings(ArrayList<Registering> registerings) {
        this.registerings = registerings;
    }

    public void addToCourse(Registering r) {
        if (r != null) {
            registerings.add(r);
        }
    }
}
