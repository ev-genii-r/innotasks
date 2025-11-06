package com.innowise.evgenii.entities;

import lombok.Getter;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Provides war faction
 */
@Getter
public class Faction {

    /**
     * Parts of robots, that was taken from factory
     */
    private List<Part> parts;

    /**
     * Robots, that created by faction
     */
    private List<Robot> robots;

    /**
     * Default constructor.
     * Creates empty Lists of robots and parts
     */
    public Faction(){
        parts = new LinkedList<>();
        robots = new LinkedList<>();
    }

    /**
     * Going to neutral factory and get parts from it
     * Synchronized with parts of neutral factory
     * @param neutralFactoryParts parts was created in neutral factory
     */
    public void goToNeutralFactory(LinkedList<Part> neutralFactoryParts){
        synchronized (neutralFactoryParts) {
            if (!neutralFactoryParts.isEmpty()) {
                parts.add(neutralFactoryParts.removeLast());
            }
        }
    }

    /**
     * Create robots from existing parts
     * 1 HEAD, 1 TORSO, 2 FEET, 2 HANDS to create robot
     */
    public void createRobots(){

        //sort parts to categorise
        LinkedList<Part> heads = parts.stream().filter(p -> p == Part.HEAD).collect(Collectors.toCollection(LinkedList::new));
        LinkedList<Part> torsos = parts.stream().filter(p -> p == Part.TORSO).collect(Collectors.toCollection(LinkedList::new));;
        LinkedList<Part> hands = parts.stream().filter(p -> p == Part.HAND).collect(Collectors.toCollection(LinkedList::new));
        LinkedList<Part> feet = parts.stream().filter(p -> p == Part.FOOT).collect(Collectors.toCollection(LinkedList::new));

        //create robots one by one
        while(true){
            if(!createRobot(heads, torsos, hands, feet)) break;
        }

        parts = new ArrayList<>();
        parts.addAll(heads);
        parts.addAll(torsos);
        parts.addAll(hands);
        parts.addAll(feet);

    }

    /**
     * Create one robot from lists of parts
     * @param heads list of HEAD parts
     * @param torsos list of TORSO parts
     * @param hands list of HAND parts
     * @param feet list of FEET parts
     * @return true, if robot was created successfully
     *         false, if there is no parts to create robot
     */
    private boolean createRobot(LinkedList<Part> heads, LinkedList<Part> torsos,
                                LinkedList<Part> hands, LinkedList<Part> feet){

        if(!heads.isEmpty() && !torsos.isEmpty() && hands.size() >= 2 && feet.size() >= 2){
            robots.add(new Robot());

            heads.removeLast();
            torsos.removeLast();
            hands.removeLast();
            hands.removeLast();
            feet.removeLast();
            feet.removeLast();

            return true;
        }
        return false;
    }
}
