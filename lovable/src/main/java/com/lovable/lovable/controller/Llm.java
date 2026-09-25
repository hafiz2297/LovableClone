//package com.lovable.lovable.controller;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
//import org.springframework.ai.chat.prompt.PromptTemplate;
//import org.springframework.ai.document.Document;
//import org.springframework.ai.embedding.EmbeddingModel;
//import org.springframework.ai.embedding.EmbeddingResponse;
//import org.springframework.ai.template.st.StTemplateRenderer;
//import org.springframework.ai.vectorstore.SearchRequest;
//import org.springframework.ai.vectorstore.VectorStore;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@RestController
//@RequiredArgsConstructor
//public class Llm {
//
//    private final EmbeddingModel embeddingModel;
//
//    private final ChatClient chatClient;
//    private final VectorStore vectorStore;
//
//
//    public void addDocumentDataWithVectorStore(){
//        List<Document> documents = List.of(
//                new Document("Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!! Spring AI rocks!!", Map.of("meta1", "meta1")),
//                new Document("The World is Big and Salvation Lurks Around the Corner"),
//                new Document("You walk forward facing the past and you turn back toward the future.", Map.of("meta2", "meta2")));
//        vectorStore.add(documents);
//    }
//
//    public String generation(String userInput) {
//
//        PromptTemplate customPromptTemplate = PromptTemplate.builder()
//                .renderer(StTemplateRenderer.builder().startDelimiterToken('<').endDelimiterToken('>').build())
//                .template("""
//
//            Context information is below.
//
//			---------------------
//			<context>
//			---------------------
//
//			Given the context information and no prior knowledge, answer the query.
//
//			Follow these rules:
//
//			1. If the answer is not in the context, just say that you don't know.
//			2. Avoid statements like "Based on the context..." or "The provided information...".
//            """)
//                .build();
//
//        List<Document>documents=vectorStore.similaritySearch(SearchRequest.builder()
//                .query(userInput)
//                .topK(1)
//                .similarityThreshold(0.2)
//                .build());
//
//        String  context = documents.stream().map(Document::getText).collect(Collectors.joining(System.lineSeparator()));
//        String finalPrompt =customPromptTemplate.render(Map.of("context",context));
//
//        return chatClient.prompt(finalPrompt)
//                .advisors(new SimpleLoggerAdvisor())
//                .call()
//                .content();
//    }
//
//    public Map embed(List<String> messages) {
//        EmbeddingResponse embeddingResponse = this.embeddingModel.embedForResponse(messages);
//        return Map.of("embedding", embeddingResponse);
//    }
//
//}
