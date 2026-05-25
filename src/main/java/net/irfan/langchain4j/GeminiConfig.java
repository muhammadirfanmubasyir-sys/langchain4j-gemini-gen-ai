package net.irfan.langchain4j;


import dev.langchain4j.model.googleai.GoogleAiGeminiImageModel;
import dev.langchain4j.model.image.ImageModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class GeminiConfig {

    @Value("${gemini.api.key}")
    private String apiKey;

    @Bean
    public GoogleAiGeminiImageModel  geminiImageModel() {
        return GoogleAiGeminiImageModel.builder()
                .apiKey(apiKey) // or use env, or hardcode // gemini-2.5-flash-image
                .modelName("gemini-3-pro-image-preview") //gemini-3-pro-image-preview
                .aspectRatio("16:9")
                .imageSize("2K")
                .build();
    }

}