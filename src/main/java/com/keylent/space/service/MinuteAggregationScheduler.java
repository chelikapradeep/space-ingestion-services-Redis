package com.keylent.space.service;

import com.keylent.space.entity.MinuteStat;
import com.keylent.space.repository.MinuteStatRepository;
import com.keylent.space.store.RedisMinuteBucketStore;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Component
public class MinuteAggregationScheduler {

    private final RedisMinuteBucketStore store;
    private final MinuteStatRepository repository;

    public MinuteAggregationScheduler(
            RedisMinuteBucketStore store,
            MinuteStatRepository repository) {
        this.store = store;
        this.repository = repository;
    }

    @Scheduled(cron = "0 * * * * *")
    public void aggregate() {

        Instant minute = Instant.now()
                .minus(1, ChronoUnit.MINUTES)
                .truncatedTo(ChronoUnit.MINUTES);

        try {
            Long count = store.count(minute);

            if (count != null && count > 0) {
                System.out.println(minute + " -> " + count + " unique ids");
                repository.save(new MinuteStat(minute, count.intValue()));
            } else {
                System.out.println(minute + " -> no data");
            }

        } catch (Exception ex) {
            // Redis not available – fail gracefully
            System.out.println(
                "Redis unavailable. Skipping aggregation for minute: " + minute
            );
        }
    }
}
