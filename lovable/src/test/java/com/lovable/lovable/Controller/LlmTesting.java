package com.lovable.lovable.Controller;

import com.lovable.lovable.controller.Llm;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;

import java.awt.desktop.SystemEventListener;

@SpringBootTest
public class LlmTesting {
    @Autowired
    private  Llm llm;
    @Test
    public void askAI(){
        System.out.println(llm.generation("Say something about walk forward"));
    }
//    @Test
//    public void embedd(){
//        llm.addDocumentDataWithVectorStore();
//    }
}
