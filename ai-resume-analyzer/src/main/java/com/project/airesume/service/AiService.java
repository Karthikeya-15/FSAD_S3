package com.project.airesume.service;

import org.springframework.stereotype.Service;

@Service
public class AiService {

    public String analyzeResume(String resumeText) {

        String text = resumeText.toLowerCase();
        StringBuilder result = new StringBuilder();

        // 🔹 Define skills
        String[] skills = {"java", "spring", "sql", "html", "css"};

        int match = 0;

        // 🔹 Count matched skills
        for (String skill : skills) {
            if (text.contains(skill)) {
                match++;
            }
        }

        // 🔹 Calculate score
        int score = (match * 100) / skills.length;

        result.append("<h2>AI Resume Analysis</h2>");
        result.append("<h3>Match Score: " + score + "%</h3>");

        // 🔥 SCORE BAR
        result.append("<div style='margin:10px 0;'>");
        result.append("<div style='background:#e5e7eb;border-radius:10px;'>");
        result.append("<div style='width:" + score + "%;background:#4f46e5;color:white;padding:5px;border-radius:10px;'>"
                + "<b>" + score + "% Match</b></div>");
        result.append("</div></div>");

        result.append("<h3>Missing Skills & Learning Path</h3>");

        // JAVA
        if (!text.contains("java")) {
            result.append("<h4>Java (Core)</h4>");
            result.append("<p><b>Why:</b> Foundation for backend development.</p>");
            result.append("<p><b>What to learn:</b> OOP, Collections, Exception Handling</p>");
            result.append("<p><b>Start learning here:</b> ");
            result.append("<a href='https://www.w3schools.com/java/' target='_blank'>Java Basics – W3Schools</a></p>");
        }

        // SPRING BOOT
        if (!text.contains("spring")) {
            result.append("<h4>Spring Boot</h4>");
            result.append("<p><b>Why:</b> Build REST APIs and enterprise apps.</p>");
            result.append("<p><b>What to learn:</b> Controllers, REST APIs, JPA</p>");
            result.append("<p><b>Start learning here:</b> ");
            result.append("<a href='https://spring.io/guides' target='_blank'>Spring Boot Guide</a></p>");
        }

        // SQL
        if (!text.contains("sql")) {
            result.append("<h4>SQL</h4>");
            result.append("<p><b>Why:</b> Database operations.</p>");
            result.append("<p><b>What to learn:</b> SELECT, JOIN, GROUP BY</p>");
            result.append("<p><b>Start learning here:</b> ");
            result.append("<a href='https://www.w3schools.com/sql/' target='_blank'>SQL Tutorial</a></p>");
        }

        // HTML
        if (!text.contains("html")) {
            result.append("<h4>HTML</h4>");
            result.append("<p><b>Why:</b> Structure web pages.</p>");
            result.append("<p><b>What to learn:</b> Tags, Forms, Layout</p>");
            result.append("<p><b>Start learning here:</b> ");
            result.append("<a href='https://www.w3schools.com/html/' target='_blank'>HTML Tutorial</a></p>");
        }

        // CSS
        if (!text.contains("css")) {
            result.append("<h4>CSS</h4>");
            result.append("<p><b>Why:</b> Styling web pages.</p>");
            result.append("<p><b>What to learn:</b> Flexbox, Grid</p>");
            result.append("<p><b>Start learning here:</b> ");
            result.append("<a href='https://www.w3schools.com/css/' target='_blank'>CSS Tutorial</a></p>");
        }

        result.append("<h3>Final AI Advice</h3>");
        result.append("<p>Learn missing skills step-by-step and build projects alongside.</p>");

        return result.toString();
    }
}