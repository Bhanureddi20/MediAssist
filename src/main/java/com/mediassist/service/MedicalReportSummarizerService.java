
package com.mediassist.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class MedicalReportSummarizerService {

    private final GeminiService geminiService;
    private final PdfTextExtractorService pdfTextExtractorService;

    public MedicalReportSummarizerService(
            GeminiService geminiService,
            PdfTextExtractorService pdfTextExtractorService) {

        this.geminiService = geminiService;
        this.pdfTextExtractorService = pdfTextExtractorService;
    }

    public String summarizePdfReport(MultipartFile file) {

        String reportText = pdfTextExtractorService.extractText(file);

        if (reportText == null || reportText.isBlank()) {
            throw new RuntimeException(
                    "No readable text found in the PDF.");
        }

        String prompt = """
                You are a medical report summarization assistant.

                Analyze the following medical report and provide:

                1. A simple summary of the report.
                2. Important test names and their results.
                3. Values marked high or low.
                4. Medical terms explained in simple language.
                5. Questions the patient may ask their doctor.

                Important instructions:
                - Do not diagnose any disease.
                - Do not prescribe medicines.
                - Do not invent missing medical information.
                - Explain that a qualified doctor must interpret the results.

                Medical Report:
                """ + reportText;

        return geminiService.generateResponse(prompt);
    }
}
