package com.abdul.journalApp.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.abdul.journalApp.entity.JournalEntry;

public interface JournalEntryRepository extends MongoRepository<JournalEntry, String> {

}
