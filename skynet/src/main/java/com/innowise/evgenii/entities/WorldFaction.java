package com.innowise.evgenii.entities;

/**
 * World war faction,
 * that creates own robots
 */
public class WorldFaction extends Faction {
    public String toString(){
        return "World: "
                + "Robots count: "
                + getRobots().size();
    }
}
