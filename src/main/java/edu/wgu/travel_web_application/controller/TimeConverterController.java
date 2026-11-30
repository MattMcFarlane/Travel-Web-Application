package edu.wgu.travel_web_application.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;

@CrossOrigin("http://localhost:4200")
@RestController
@RequestMapping("/api/time")
public class TimeConverterController {

    //base time in pacific time
    private ZonedDateTime baseDate = ZonedDateTime.parse("2026-05-12T14:30:00-07:00");
    //time zones to convert to
    private ZoneId zEastern=ZoneId.of("America/New_York");
    private ZoneId zMountain = ZoneId.of("America/Denver");
    private ZoneId zUTC=ZoneId.of("UTC");
    //format for printed date (HH:MM AM/PM)
    private DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("hh:mm a");

    private String convertTimeToString(ZonedDateTime time, ZoneId tz){
        ZonedDateTime zonedDateTimeConverted = time.withZoneSameInstant(tz);
        return zonedDateTimeConverted.format(timeFormat);
    }

    @GetMapping("getConvertedTimes")
    public ResponseEntity<List<String>> getConvertedTimes(){
        //list of times to send to front end
        List<String> times = new ArrayList<>();

        //convert timezones to strings with messages
        times.add("Mountain Time: " + convertTimeToString(baseDate, zMountain));
        times.add("Eastern Time: " + convertTimeToString(baseDate, zEastern));
        times.add("UTC Time: " + convertTimeToString(baseDate, zUTC));

        //return all time messages
        return new ResponseEntity<>(times, HttpStatus.OK);
    }
}
