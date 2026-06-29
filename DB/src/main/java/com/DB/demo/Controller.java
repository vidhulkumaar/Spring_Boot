package com.DB.demo;

import com.DB.demo.Entites.Tracker;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/track")
public class Controller {
    @Autowired
    private service ts;
    @PostMapping("/create")
    ResponseEntity createUser (@Valid @RequestBody Tracker t){
        return new ResponseEntity<>(ts.createTracker(t), HttpStatus.CREATED);
    }
    @GetMapping("/all")
    public List<Tracker> getAll(){
        return ts.getAllTrackers();
    }
    @PutMapping("/update")
    public Tracker update(@RequestBody Tracker t){
        return ts.updatetracker(t);
    }
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        return ts.deleteTracker(id);
    }

    @GetMapping("/page")
    public Page<Tracker> getall(@RequestParam int page,@RequestParam int size)
    {
        return ts.getall(page, size);
    }
}
