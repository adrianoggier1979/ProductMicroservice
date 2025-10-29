package Controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@GetMapping("/generador")
public class GeneradorDeProductosController {


    private final ChatClient chatClient;

    public GeneradorDeProductosController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

        @GetMapping
        public String GeneradorDeProductos (){
            var pregunta = "Genera 5 productos ecologicos";
            return this.chatClient.prompt()
                    .user(pregunta)
                    .call()
                    .content();
        }


    }





