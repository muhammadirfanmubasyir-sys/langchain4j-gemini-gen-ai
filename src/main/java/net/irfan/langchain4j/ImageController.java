package net.irfan.langchain4j;

import dev.langchain4j.data.image.Image;
import dev.langchain4j.model.googleai.GoogleAiGeminiImageModel;
import dev.langchain4j.model.output.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Base64;

@RestController
@RequestMapping("/api/gen")
public class ImageController {

    private final GoogleAiGeminiImageModel imageModel;

    @Value("${image.output.filename}")
    private String outputFilename;

    @Autowired
    public ImageController(GoogleAiGeminiImageModel imageModel) {
        this.imageModel = imageModel;
    }

    @GetMapping("/image")
    public ResponseEntity<ByteArrayResource> generateImage(
                @RequestParam(value = "prompt", defaultValue = "A cinematic shot of a futuristic city at sunset")
                String prompt) throws IOException {

        Response<Image> response = imageModel.generate(prompt);

        // Save the generated image to a file
        Image image = response.content();
        byte[] imageBytes = Base64.getDecoder().decode(image.base64Data());
      //  Files.write(Paths.get(outputFilename), imageBytes);
        ByteArrayResource byteArrayResource = new ByteArrayResource(imageBytes);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(byteArrayResource.contentLength())
                .header(  HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename(outputFilename)
                                .build().toString()
                )
                .body(byteArrayResource);
    }



}
