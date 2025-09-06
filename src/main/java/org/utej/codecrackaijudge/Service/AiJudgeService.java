package org.utej.codecrackaijudge.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.utej.codecrackaijudge.Request.ProblemCodeRequest;
import org.utej.codecrackaijudge.Response.GeminiResponse;

import java.util.Map;

@Service
public class AiJudgeService {
    private final String geminiApiUrl;

    private final String geminiApiKey;

    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public AiJudgeService(WebClient.Builder webClientBuilder, ObjectMapper objectMapper) {
        this.webClient = webClientBuilder.build();
        this.objectMapper = objectMapper;
        this.geminiApiKey = "GeminiAPIKEY";
        this.geminiApiUrl = "GeminiAPIURL";
    }


    public String processContent(ProblemCodeRequest request) {
        String prompt = buildPrompt(request);

        Map<String, Object> requestBody = Map.of(
                "contents", new Object[] {
                        Map.of("parts", new Object[]{
                                Map.of("text", prompt)
                        })
                }
        );

        String response = webClient.post()
                .uri(geminiApiUrl + geminiApiKey)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();


        return extractTextFromResponse(response);
    }

    private String extractTextFromResponse(String response) {
        try {
            GeminiResponse geminiResponse = objectMapper.readValue(response, GeminiResponse.class);
            if (geminiResponse.getCandidates() != null && !geminiResponse.getCandidates().isEmpty()) {
                GeminiResponse.Candidate firstCandidate = geminiResponse.getCandidates().get(0);
                if (firstCandidate.getContent() != null &&
                        firstCandidate.getContent().getParts() != null &&
                        !firstCandidate.getContent().getParts().isEmpty()) {
                    System.out.println(firstCandidate.getContent().getParts().get(0).getText());
                    return firstCandidate.getContent().getParts().get(0).getText();
                }
            }
            return "No content found in response";
        } catch (Exception e) {
            return "Error Parsing: " + e.getMessage();
        }
    }

    private String buildPrompt(ProblemCodeRequest request) {
        StringBuilder prompt = new StringBuilder();
        prompt.append("You are an expert coding evaluator.\n");
        prompt.append("Evaluate the submitted solution for the following problem.\n\n");

        prompt.append("Problem Title: ").append(request.getProblemTitle()).append("\n\n");
        prompt.append("Problem Description:\n").append(request.getProblemDescription()).append("\n\n");

        prompt.append("Submitted Code:\n").append(request.getWrittenCode()).append("\n\n");

        prompt.append("Instructions for evaluation:\n");
        prompt.append("- Read the problem carefully and analyze if the submitted code solves it correctly.\n");
        prompt.append("- Consider correctness, completeness, and efficiency.\n");
        prompt.append("- Provide your judgment as a percentage (0–100%) representing how correct the code is.\n");
        prompt.append("- If it completely solves the problem, respond with '100%, passed'.\n");
        prompt.append("- If partially correct, respond like '70%, needs improvement'.\n");
        prompt.append("- Do not explain the reasoning. Only return the percentage and status.\n");
        return prompt.toString();
    }
}
