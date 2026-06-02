package com.ott.streaming;

import com.ott.streaming.model.Models;
import com.ott.streaming.repository.ModelRepository;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class ModelService {

    @Autowired
    private ModelRepository modelRepository;



    public void addModel(Models model){
        modelRepository.save(model);
    }

    public String updateModel(Integer id, Models models){

        Optional<Models> eModels = modelRepository.findById(id);

        if (eModels.isEmpty()){
            return "Model not found";
        }

        eModels.get().setAge(models.getAge());
        eModels.get().setCity(models.getCity());



        modelRepository.save(eModels.get());
        return "Model has been updated successfully";

    }

    public String deleteModel(Integer id){

        Optional<Models> eModels = modelRepository.findById(id);

        if(eModels.isEmpty()){
            return "Model id not found ";
        }
        modelRepository.deleteById(id);
        return "Model has been deleted successfully";
    }
    public String getModel(){
       List<Models> modelsList = modelRepository.findAll();

        HashMap map = new HashMap();
        map.put("models",modelsList);
        map.put("message","All model getting");

        return ResponseEntity.status(200).body(map).toString();

    }


}
