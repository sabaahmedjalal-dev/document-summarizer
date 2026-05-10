package com.saba.document_summarizer;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    @PostMapping("/upload")
    public ResponseEntity<DocumentSummary> upload(@RequestParam("file") MultipartFile file) throws Exception {

        // Extract text from PDF
        PDDocument pdf = Loader.loadPDF(file.getBytes());
        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(pdf);
        pdf.close();

        // Word count
        String[] words = text.trim().split("\\s+");
        int wordCount = words.length;

        // Top 5 keywords
        Map<String, Long> freq = Arrays.stream(words)
                .map(String::toLowerCase)
                .filter(w -> w.length() > 4)
                .collect(Collectors.groupingBy(w -> w, Collectors.counting()));

        List<String> topKeywords = freq.entrySet().stream()
                .sorted(Map.Entry.<String, Long>comparingByValue().reversed())
                .limit(5)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        // Heading detection
        List<String> headings = Arrays.stream(text.split("\n"))
                .map(String::trim)
                .filter(line -> !line.isEmpty()
                        && line.length() <= 60
                        && !line.endsWith("."))
                .limit(10)
                .collect(Collectors.toList());

        return ResponseEntity.ok(new DocumentSummary(wordCount, topKeywords, headings));
    }
}