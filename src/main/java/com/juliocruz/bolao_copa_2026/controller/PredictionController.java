package com.juliocruz.bolao_copa_2026.controller;

import com.juliocruz.bolao_copa_2026.model.Prediction;
import com.juliocruz.bolao_copa_2026.service.PredictionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/predictions")
public class PredictionController {

    @Autowired
    private PredictionService predictionService;

    @PostMapping
    public Prediction createPrediction(@RequestBody Prediction prediction) {
        return predictionService.savePrediction(prediction);
    }
}