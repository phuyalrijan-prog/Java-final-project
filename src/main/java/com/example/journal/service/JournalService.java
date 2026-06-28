package com.example.journal.service;

import com.example.journal.model.JournalEntry;
import com.example.journal.repository.JournalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class JournalService {

    private final JournalRepository journalRepository;

    public JournalService(JournalRepository journalRepository) {
        this.journalRepository = journalRepository;
    }

    public JournalEntry saveEntry(JournalEntry entry) {
        if (entry.getCreatedAt() == null) {
            entry.setCreatedAt(LocalDateTime.now());
        }
        return journalRepository.save(entry);
    }

    public List<JournalEntry> getAllEntries() {
        return journalRepository.findAll();
    }

    public Optional<JournalEntry> getEntryById(String id) {
        return journalRepository.findById(id);
    }

    public Optional<JournalEntry> updateEntry(String id, JournalEntry updatedEntry) {
        return journalRepository.findById(id).map(existingEntry -> {
            existingEntry.setTitle(updatedEntry.getTitle());
            existingEntry.setContent(updatedEntry.getContent());
            return journalRepository.save(existingEntry);
        });
    }

    public boolean deleteEntry(String id) {
        if (!journalRepository.existsById(id)) {
            return false;
        }
        journalRepository.deleteById(id);
        return true;
    }
}
