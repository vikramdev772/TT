package com.example.myapp;

import java.util.HashMap;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.myapp.DTO.F;
import com.example.myapp.Math.M;

import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class Main {
    @GetMapping("/f")
    F m1(){
        return new F();
    }
    @GetMapping("/api")
    String m2(){
        return "Hello api";
    }
    @GetMapping("/q")
    public String getMethodName(@RequestParam String p) {
        return " Name : "+p;
    }
    @GetMapping("/sum/{x}")
    public HashMap<Object,Object> apiSum(@PathVariable int x){
        HashMap<Object,Object> res = new HashMap<>();
        M obj=new M();
        res.put("msg","welecom sum api");
        res.put("api","127.0.0.1:4050/sum/{a}");
        res.put("Number ",x);
        res.put("sum of n : ",obj.sumofn(x));

        return res;


    }
    
    
    
    
    
}
