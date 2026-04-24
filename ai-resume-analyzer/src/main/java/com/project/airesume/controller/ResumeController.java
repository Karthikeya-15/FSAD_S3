package com.project.airesume.controller;

import com.project.airesume.service.AiService;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

@RestController
public class ResumeController {

	private static final String UPLOAD_DIR = "uploads/";

    private final AiService aiService;

    public ResumeController(AiService aiService) {
        this.aiService = aiService;
    }

    // 1️⃣ Upload Resume
    @PostMapping("/uploadResume")
    public String uploadResume(@RequestParam("file") MultipartFile file) {

        try {
            File folder = new File(UPLOAD_DIR);
            if (!folder.exists()) folder.mkdirs();

            File dest = new File(folder, file.getOriginalFilename());
            file.transferTo(dest);

            return "Uploaded Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Upload failed";
        }
    }

    // 2️⃣ Extract Text
    @PostMapping("/extractText")
    public String extractText(@RequestParam("fileName") String fileName) {

        try (PDDocument doc =
                     PDDocument.load(new File(UPLOAD_DIR + fileName))) {

            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(doc);

        } catch (Exception e) {
            e.printStackTrace();
            return "Error extracting text";
        }
    }

    // 3️⃣ Analyze Resume
    @PostMapping("/analyzeResume")
    public String analyzeResume(@RequestParam("resumeText") String resumeText) {
        return aiService.analyzeResume(resumeText);
    }
}