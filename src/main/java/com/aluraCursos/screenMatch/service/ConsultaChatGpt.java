/*
**************************************
BORRE LA DEPENDENCIA DEL ARCHIVO POM PORQUE CHATGPT NO ME DEJABA USARLO
PORQUE YA HABIA USADO MIS CREDITOS, PERO ESTE ES EL CODIGO
**************************************


package com.aluraCursos.screenMatch.service;

import com.theokanning.openai.completion.CompletionRequest;
import com.theokanning.openai.service.OpenAiService;

public class ConsultaChatGpt {
    public static String obtenerTraduccion(String texto) {
        //mi apikey de openai
        OpenAiService service = new OpenAiService("API_KEY");

        CompletionRequest requisicion = CompletionRequest.builder()
                .model("gpt-3.5-turbo-instruct")
                .prompt("traduce a español el siguiente texto: " + texto)
                .maxTokens(1000)
                //VARIACIONES ENTRE UNA RESPUESTA Y OTRA
                .temperature(0.7)
                .build();

        var respuesta = service.createCompletion(requisicion);
        return respuesta.getChoices().get(0).getText();
    }
}

 */