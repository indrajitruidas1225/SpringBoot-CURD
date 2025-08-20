package com.Indrajit.journal.controller;

import com.Indrajit.journal.JournalApplication;
import com.Indrajit.journal.entity.JournalEntry;
import com.Indrajit.journal.repository.JournalRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

    private final JournalRepository journalRepository;

    JournalEntryController(JournalRepository journalRepository){
        this.journalRepository = journalRepository;
    }

    @GetMapping("/get-all")
    public ResponseEntity<List<JournalEntry>> getAll() {
        List<JournalEntry> entries = journalRepository.findAll();
        if(entries.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(entries);
    }

    @PostMapping("/add-journal")
    public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry){
        Long latestID = journalRepository.save(myEntry);
        myEntry.setId(latestID);
        return ResponseEntity.status(HttpStatus.CREATED).body(myEntry);
    }

    @GetMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> getById(@PathVariable Long myId){
       JournalEntry entry = journalRepository.findById(myId);
       if(entry == null){
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok(entry);
    }

    @DeleteMapping("/id/{myId}")
    public ResponseEntity<?> deleteEntry(@PathVariable Long myId){
        int numRowsEffected = journalRepository.delete(myId);
        if(numRowsEffected == 0){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/id/{myId}")
    public ResponseEntity<JournalEntry> updateEntry(@PathVariable Long myId, @RequestBody JournalEntry myEntry){
        myEntry.setId(myId);
        int numRowsEffected = journalRepository.update(myEntry);

        if(numRowsEffected == 0){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(myEntry);
    }
}
