package com.keylent.space.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "minute_stats")
public class MinuteStat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant minuteStart;
    private int uniqueIdCount;

    public MinuteStat() {
    }

    public MinuteStat(Instant minuteStart, int uniqueIdCount) {
        this.minuteStart = minuteStart;
        this.uniqueIdCount = uniqueIdCount;
    }

    public Long getId() {
        return id;
    }

    public Instant getMinuteStart() {
        return minuteStart;
    }

    public int getUniqueIdCount() {
        return uniqueIdCount;
    }
}
