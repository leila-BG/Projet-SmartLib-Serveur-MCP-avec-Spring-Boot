package tn.essat.smartlib.config;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tn.essat.smartlib.service.AdherentService;
import tn.essat.smartlib.service.EmpruntService;
import tn.essat.smartlib.service.LivreService;

/**
 * Indique a Spring AI quels beans contiennent des methodes @Tool.
 * Le serveur MCP les publie ensuite automatiquement (log : "Registered tools: 10").
 */
@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider smartlibTools(LivreService livreService,
                                              AdherentService adherentService,
                                              EmpruntService empruntService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(livreService, adherentService, empruntService)
                .build();
    }
}
