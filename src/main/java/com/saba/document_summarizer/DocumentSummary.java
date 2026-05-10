package com.saba.document_summarizer;

import java.util.List;

public record DocumentSummary(
        int wordCount,
        List<String> topKeywords,
        List<String> detectedHeadings
) {}