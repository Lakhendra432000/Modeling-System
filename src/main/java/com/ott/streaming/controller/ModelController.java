package com.ott.streaming.controller;

import com.ott.streaming.ModelService;
import com.ott.streaming.model.Models;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/model/v1")
public class ModelController {

    @Autowired
    private ModelService modelService;

    @PostMapping("/add")
    public  String createModel(@RequestBody Models model){
        modelService.addModel(model);
        return "Model has been added Successfully";
    }
    @PutMapping("/update/{id}")
    public String updateModel(@PathVariable("id")Integer id , @RequestBody Models model){
        modelService.updateModel( id ,model);
        return "Model has been added Successfully";
    }

    @GetMapping("/getAll")
    public ResponseEntity<String> getAllModel() {
        modelService.getModel();
       return ResponseEntity.ok(modelService.getModel());
    }

    @DeleteMapping("/delete/{id}")
    public String deleteModelById(@PathVariable("id") Integer id){
        modelService.deleteModel(id);

        return "Model has been delete successfully!!";
    }
}
