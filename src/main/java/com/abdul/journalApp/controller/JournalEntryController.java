package com.abdul.journalApp.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.abdul.journalApp.entity.*;
import com.abdul.journalApp.service.JournalEntryService;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {

	@Autowired
	private JournalEntryService journalEntryService;

	private Map<Long, JournalEntry> journalEntries = new HashMap<>();

	// get all journals
	@GetMapping
	public List<JournalEntry> getAll() {
		return journalEntryService.getAllEntry();
	}

	// post one journal
	@PostMapping
	public boolean createEntry(@RequestBody JournalEntry myEntry) {
		journalEntryService.saveEntry(myEntry);
		return true;
	}

	// get journal by id
	@GetMapping("/id/{myId}")
	public JournalEntry getJournalEntryById(@PathVariable String myId) {
		return journalEntryService.findById(myId).orElse(null);
	}

	// delete journal by id
	@DeleteMapping("/id/{myId}")
	public void deleteJournalEntryById(@PathVariable String myId) {
		journalEntryService.deleteById(myId);
		return;
	}

}
