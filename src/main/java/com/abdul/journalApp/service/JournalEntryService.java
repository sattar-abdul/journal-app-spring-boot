package com.abdul.journalApp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.abdul.journalApp.entity.JournalEntry;
import com.abdul.journalApp.repository.JournalEntryRepository;

@Component
public class JournalEntryService {

    @Autowired
    private JournalEntryRepository journalEntryRepository;

    public JournalEntry saveEntry(JournalEntry journalEntry) {
        return journalEntryRepository.save(journalEntry);
    }

    public List<JournalEntry> getAllEntry() {
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntry> findById(String myId) {
    return journalEntryRepository.findById(myId);
    }

    public void deleteById(String myId) {
        journalEntryRepository.deleteById(myId);
        return;
    }

}
