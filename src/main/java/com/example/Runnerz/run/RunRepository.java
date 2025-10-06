package com.example.Runnerz.run;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class RunRepository {

    private List<Run> runs = new ArrayList<>();

    List<Run> findAll(){
        return runs;
    }

    Optional<Run> findByID(Integer ID){
        return runs.stream()
                .filter(run ->run.id() == ID)
                .findFirst();

    }

    void create(Run run){
        runs.add(run);
    }

    void update(Run run, Integer id){
        Optional<Run> existingRun = findByID(id);
        if(existingRun.isPresent()){
            runs.set(runs.indexOf(existingRun.get()),run);
        }
    }

    void delete(Integer id) {
        runs.removeIf(run->run.id().equals(id));
    }

    @PostConstruct
    private void init(){
        LocalDateTime start1 = LocalDateTime.now();
        runs.add(new Run(
                1,
                "Monday Morning Run",
                start1,
                start1.plusMinutes(30),
                3,
                Location.INDOOR
        ));

        LocalDateTime start2 = LocalDateTime.now();
        runs.add(new Run(
                2,
                "Wednesday Evening Run",
                start2,
                start2.plusMinutes(60),
                3,
                Location.INDOOR
        ));


    }

}
