package com.example.journal.service;

import com.example.journal.model.JournalEntry;
import com.example.journal.repository.JournalRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

class JournalServiceTest {

    @Test
    void saveEntryShouldSetCreatedAtAndReturnSavedEntry() {
        JournalRepository repository = Mockito.mock(JournalRepository.class);
        when(repository.save(any(JournalEntry.class))).thenAnswer(invocation -> {
            JournalEntry entry = invocation.getArgument(0);
            entry.setId("1");
            return entry;
        });

        JournalService service = new JournalService(repository);

        JournalEntry entry = new JournalEntry();
        entry.setTitle("My first entry");
        entry.setContent("Hello from the test");

        JournalEntry saved = service.saveEntry(entry);

        assertNotNull(saved.getId());
        assertNotNull(saved.getCreatedAt());
        assertTrue(saved.getCreatedAt().isBefore(LocalDateTime.now().plusSeconds(1)));
        assertEquals("My first entry", saved.getTitle());
        assertEquals("Hello from the test", saved.getContent());
    }
}
