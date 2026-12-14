
package com.mediassist.service;

import java.io.IOException;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PdfTextExtractionService {

    public String extractText(MultipartFile file) {

        try (PDDocument document =
                Loader.loadPDF(file.getBytes())) {

            PDFTextStripper pdfStripper = new PDFTextStripper();

            return pdfStripper.getText(document);

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to extract text from PDF: " + e.getMessage()
            );
        }
    }
}
