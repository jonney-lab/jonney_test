package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
public class RestAPI {
    @RequestMapping(method = RequestMethod.GET,path = "/books")
    public String GetAll(){
        return "getAll";
    }

    @RequestMapping(method = RequestMethod.POST, path="/add")
    public String Add(@RequestBody Book book){
        return "Add";
    }

    @RequestMapping(method = RequestMethod.PUT, path="/update/{id}")
    public String Update(@RequestBody Book book,@PathVariable int id){
        return "Update";
    }

    @RequestMapping(method = RequestMethod.DELETE, path="/delete/{id}")
    public String Delete(@PathVariable int id){
        return "Delete";
    }
}
