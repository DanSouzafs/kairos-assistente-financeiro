package dio.Kairos;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing // Ativa a auditoria de datas no banco MariaDB
@OpenAPIDefinition(info = @Info(
		title = "Kairos | Assistente Financeiro Inteligente",
		version = "1.0",
		description = "API de finanças com processamento de voz e IA Generativa"
))
public class KairosApplication {

	@Bean
	ChatClient chatChatClient(ChatClient.Builder builder){
		return builder.build();
	}

	public static void main(String[] args) {
		SpringApplication.run(KairosApplication.class, args);
	}

}