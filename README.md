# Document Summarizer API

A REST API built with Java and Spring Boot that accepts PDF uploads and returns a structured summary including word count, top keywords, 
and detected headings.

## Tech Stack
- Java 21
- Spring Boot 3.5
- Apache PDFBox
- REST API

## How to Run
Command - mvn spring-boot:run

## API
POST /documents/upload
- Accepts a PDF file
- Returns word count, top keywords, and detected headings
