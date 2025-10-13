package com.innowise.evgenii.entities;

/**
 * Wednesday war faction,
 * that creates own robots
 */
public class WednesdayFaction extends Faction{
    public String toString(){
        return "Wednesday: "
                + "Robots count: "
                + getRobots().size();
    }
}
