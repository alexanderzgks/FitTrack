package com.example.fittrack.core.fixture;

import com.example.fittrack.core.model.Client;
import com.example.fittrack.core.model.ProgressEntry;
import com.example.fittrack.core.repository.ProgressEntryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public final class FakeProgressEntry {

    private final static Logger LOGGER = LoggerFactory.getLogger(FakeProgressEntry.class);

    // Πόσες εβδομαδιαίες μετρήσεις ανά client
    private final static int WEEKS = 4;

    private final ProgressEntryRepository progressEntryRepository;

    public FakeProgressEntry(final ProgressEntryRepository progressEntryRepository) {
        this.progressEntryRepository = progressEntryRepository;
    }

    public List<ProgressEntry> create(final List<Client> clients) {
        final Random random = new Random(42);
        final LocalDate today = LocalDate.now();

        List<ProgressEntry> entries = new ArrayList<>();
        for (Client client : clients) {
            double weight = 65 + random.nextInt(30);  // 65 - 94 kg
            double bodyFat = 15 + random.nextInt(15); // 15 - 29 %

            // Μία μέτρηση την εβδομάδα, με μικρή πτώση κάθε φορά
            for (int week = WEEKS - 1; week >= 0; week--) {
                ProgressEntry entry = new ProgressEntry(client, today.minusWeeks(week), weight, bodyFat);
                entry.setNotes("Εβδομάδα " + (WEEKS - week));
                entries.add(entry);

                weight -= 0.5;
                bodyFat -= 0.3;
            }
        }
        progressEntryRepository.saveAll(entries);

        LOGGER.info("{} Fake Progress Entries have been created", entries.size());

        return entries;
    }
}
