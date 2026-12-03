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

    @Value("${gemini.model.name}")
    private String modelName;

    @Value("${gemini.model.aspect-ratio}")
    private String aspectRatio;

    @Value("${gemini.model.image-size}")
    private String imageSize;

    @Bean
    public GoogleAiGeminiImageModel  geminiImageModel() {
        return GoogleAiGeminiImageModel.builder()
                .apiKey(apiKey) // or use env, or hardcode // gemini-2.5-flash-image
                .modelName(modelName) //gemini-3-pro-image-preview
                .aspectRatio(aspectRatio)
                .imageSize(imageSize)
                .build();
    }

}