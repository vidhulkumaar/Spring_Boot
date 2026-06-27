package com.calculator.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Services {
    @Autowired
    Repository r;
    public void serviceDb()
    {
        System.out.printf(r.DBMS());
    }
}
