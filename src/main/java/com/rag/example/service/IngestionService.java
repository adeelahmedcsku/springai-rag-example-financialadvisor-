package com.rag.example.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.ParagraphPdfDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IngestionService implements CommandLineRunner {

    private static final Logger LOG = LoggerFactory.getLogger(IngestionService.class);
    private final VectorStore vectorStore;

    @Value("classpath:/docs/article_thebeatoct2024.pdf")
    private Resource marketPdf;

    public IngestionService(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }
    @Override
    public void run(String... args) throws Exception {

        var pdfReader = new ParagraphPdfDocumentReader(marketPdf);
//        TextSplitter textSplitter = new TokenTextSplitter();
//       List<Document> documentList =  textSplitter.apply(pdfReader.get());
        vectorStore.accept(new TokenTextSplitter().apply(pdfReader.get()));
        LOG.info("vector store loaded with data");



    }
}
