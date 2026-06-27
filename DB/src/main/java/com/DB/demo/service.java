package com.DB.demo;

import com.DB.demo.Entites.Tracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class service {
    @Autowired
    private Repository tr;
    public Tracker createTracker(Tracker t){
        return tr.save(t);
    }
    public List<Tracker> getAllTrackers(){
        return tr.findAll();
    }

    public Tracker getTracker(int id){
        return tr.findById(id).orElse(null);
    }

    public Tracker updatetracker(Tracker t){
        return tr.save(t);
    }

    public String deleteTracker(int id){
        tr.deleteById(id);
        return "Deleted Successfully";
    }
}
