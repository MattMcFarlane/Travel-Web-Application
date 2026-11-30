package edu.wgu.travel_web_application.controller;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.List;

import static java.util.concurrent.Executors.newFixedThreadPool;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/welcome")
public class WelcomeController {

    static ExecutorService messageExecutor=newFixedThreadPool(2);

    //Returns both English and French display messages
    @GetMapping("getWelcomeMessages")
    public ResponseEntity<List<String>> getWelcomeMessages(){
        //list of messages from threads
        List<String> messages = new ArrayList<>();

        Properties properties=new Properties();
        //Get english message in thread
        messageExecutor.execute(()-> {
            try {
                InputStream stream = new ClassPathResource("translation_en_US.properties").getInputStream();
                properties.load(stream);
                messages.add(properties.getProperty("welcome"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        //Get french message in thread
        messageExecutor.execute(()-> {
            try {
                InputStream stream = new ClassPathResource("translation_fr_CA.properties").getInputStream();
                properties.load(stream);
                messages.add(properties.getProperty("welcome"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        //sleep for 1 second so that threads might finish.
        try {
            Thread.sleep(1000);
        } catch (Exception e) {
            e.printStackTrace();
        }

        //Return all the thread messages
        return new ResponseEntity<>(messages, HttpStatus.OK);
    }
}
