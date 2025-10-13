package com.innowise.evgenii.entities;

import lombok.Getter;
import lombok.Setter;

/**
 * Robot entity
 * made of parts:
 * 1 HEAD
 * 1 TORSO
 * 2 FEET
 * 2 HANDS
 */
@Getter
@Setter
public class Robot {

    private Part head;
    private Part torso;
    private Part[] feet;
    private Part[] hands;

    public Robot() {
        this.head = Part.HEAD;
        this.torso = Part.TORSO;
        this.feet = new Part[]{Part.FOOT, Part.FOOT};
        this.hands = new Part[]{Part.HAND,  Part.HAND};
    }
}
