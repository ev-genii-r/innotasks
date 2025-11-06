package com.innowise.evgenii.entities;

import lombok.Getter;

import java.util.LinkedList;

/**
 * Neutral factory daily makes universal parts of robots
 */
@Getter
public class NeutralFactory {

    /**
     * List of robot parts, created by neutral factory
     */
    private LinkedList<Part> parts;

    /**
     * Default constructor
     * creates empty list of parts
     */
    public NeutralFactory(){
        parts = new LinkedList<>();
    }

    /**
     * Randomly makes parts of robots
     * can make from 0 to 10 parts a day
     * @return list of existing parts
     */
    public LinkedList<Part> makeParts() {
        int count = (int) (Math.random() * 10);
        for (int i = 0; i < count; i++) {
            parts.add(Part.values()[(int) (Math.random() * Part.values().length)]);
        }
        return parts;
    }
}
