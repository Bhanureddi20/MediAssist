
package com.mediassist.controller;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.mediassist.service.MedicalReportSummarizerService;

@RestController
@RequestMapping("/api/ai")
public class MedicalReportSummarizerController {

    private final MedicalReportSummarizerService summarizerService;

    public MedicalReportSummarizerController(
            MedicalReportSummarizerService summarizerService) {

        this.summarizerService = summarizerService;
    }

    @PostMapping(
        value = "/summarize-report",
        consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public Map<String, String> summarizeReport(
            @RequestParam("file") MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please upload a PDF file");
        }

        if (file.getOriginalFilename() == null ||
                !file.getOriginalFilename().toLowerCase().endsWith(".pdf")) {

        	throw new ResponseStatusException(
        	        HttpStatus.BAD_REQUEST,
        	        "Only PDF files are allowed");
        }

        String summary = summarizerService.summarizePdfReport(file);

        return Map.of("summary", summary);
    }
}
