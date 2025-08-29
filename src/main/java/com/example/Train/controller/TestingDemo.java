package com.example.Train.controller;

import com.example.Train.entity.Station;
import com.example.Train.entity.Train;
import com.example.Train.entity.TrainSchedule;
import com.example.Train.repo.StationRepository;
import com.example.Train.repo.TrainRepository;
import com.example.Train.repo.TrainScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/test")
public class TestingDemo {
    @Autowired
    StationRepository stationRepository;

    @Autowired
    TrainRepository trainRepository;

    @Autowired
    TrainScheduleRepository trainScheduleRepository;

    @GetMapping
    public void testing()
    {
        Station delhi=new Station(null,"NEW DELHI","NDLS");
        Station mumbai=new Station(null,"MUMBAI","CST");
        Station kolkata=new Station(null,"KOLKATA","KOAA");
        Station chennai=new Station(null,"CHENNAI","MAS");
        Station indore= new Station(null,"INDORE","INDB");
        Station varanasi= new Station(null,"VARANASI","BSB");
        Station ayodhya= new Station(null,"Ayodhya","AY");
        Station bhopal= new Station(null,"BHOPAL","BPL");
        stationRepository.saveAll(List.of(delhi,mumbai,kolkata,chennai,indore,varanasi,ayodhya,bhopal));

        Train rajdhani = new Train(null,"Rajdhani Express","12306",null);
        Train durunto = new Train(null,"Durunto Express","12260",null);
        Train shatabdi = new Train(null,"Shatabdi Express","12043",null);
        Train chennaiex = new Train(null,"Chennai Express","12333",null);
        Train vandeBharat = new Train(null,"Vande Bharat","12444",null);
        trainRepository.saveAll(List.of(rajdhani,durunto,shatabdi,chennaiex,vandeBharat));



        TrainSchedule sc1=new TrainSchedule(null,rajdhani,delhi,mumbai,"06:00","14:00");
        TrainSchedule sc2=new TrainSchedule(null,durunto,mumbai,kolkata,"08:00","21:00");
        TrainSchedule sc3=new TrainSchedule(null,shatabdi,kolkata,chennai,"11:30","19:00");
        TrainSchedule sc4=new TrainSchedule(null,chennaiex,chennai,kolkata,"08:00","10:00");
        TrainSchedule sc5 = new TrainSchedule(null,vandeBharat,varanasi,ayodhya,"07:00","09:00");
        TrainSchedule sc6= new TrainSchedule(null,vandeBharat,varanasi,ayodhya,"18:00","20:00");
        TrainSchedule sc7= new TrainSchedule(null,vandeBharat,ayodhya,varanasi,"12:00","14:00");
        TrainSchedule sc8 = new TrainSchedule(null,rajdhani,indore,bhopal,"09:00","13:00");

        trainScheduleRepository.saveAll(List.of(sc1,sc2,sc3,sc4,sc5,sc6,sc7,sc8));

        System.out.println("Data inserted in database...");

    }
}
