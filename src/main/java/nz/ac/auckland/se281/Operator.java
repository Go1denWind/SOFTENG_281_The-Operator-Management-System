package nz.ac.auckland.se281;

import java.util.ArrayList;
import java.util.List;

public class Operator {

    public String name;
    public String id;
    public String location;
    public List<Activity> activities = new ArrayList<>();
    


    public Operator(String name, String id, String location) {
        this.name = name;
        this.id = id;
        this.location = location;
    }
}