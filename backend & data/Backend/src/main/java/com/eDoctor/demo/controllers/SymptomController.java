package com.eDoctor.demo.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.eDoctor.demo.entities.Symptom;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

@RestController
public class SymptomController {

//    @PostMapping("/submit")
//    public ResponseEntity<String> receiveSymptoms(@RequestBody Symptom symptom) throws IOException {
//        String logEntry = new ObjectMapper().writeValueAsString(symptom);
//        Files.write(Paths.get("/app/logs/patient_logs.log"),
//                (logEntry + System.lineSeparator()).getBytes(),
//                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
//        return ResponseEntity.ok("Symptômes enregistrés");
//    }

    @PostMapping("/submit")
    public ResponseEntity<String> receiveSymptoms(@RequestBody Symptom symptom) throws JsonProcessingException {
        ObjectMapper mapper = new ObjectMapper();

        // Convertir en JSON brut
        String symptomJson = mapper.writeValueAsString(symptom);

        // Encoder en Base64
        String base64Body = java.util.Base64.getEncoder().encodeToString(symptomJson.getBytes());

        // Construire le format attendu par Flume
        String flumeEventJson = "[{\"headers\": {}, \"body\": \"" + base64Body + "\"}]";

        // Préparer les en-têtes HTTP
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<String> request = new HttpEntity<>(flumeEventJson, headers);

        // URL de la source HTTP Flume
        String flumeUrl = "http://localhost:41414";

        // Envoyer la requête
        RestTemplate restTemplate = new RestTemplate();
        try {
            restTemplate.exchange(flumeUrl, HttpMethod.POST, request, String.class);
            return ResponseEntity.ok("Symptômes envoyés à Flume avec succès");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Erreur lors de l'envoi à Flume : " + e.getMessage());
        }
    }
}
