package com.innowise.evgenii;

import com.innowise.evgenii.entities.*;

import java.util.concurrent.*;


public class Main {
    public static void main(String[] args) {

        NeutralFactory neutralFactory = new NeutralFactory();
        Faction wednesdayFaction = new WednesdayFaction();
        Faction worldFaction = new WorldFaction();

        //creates thread pool with 3 threads
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        for (int day = 0; day < 100; day++) {

            try {

                //thread for making parts from neural factory
                Future<Void> factoryFuture = executorService.submit(() -> {
                    neutralFactory.makeParts();
                    return null;
                });
                factoryFuture.get(1, TimeUnit.SECONDS);

                //thread for given parts by World from neural factory(no more 5)
                Future<Void> worldFuture = executorService.submit(() -> {
                    for (int i = 0; i < 5; i++) {
                        worldFaction.goToNeutralFactory(neutralFactory.getParts());
                    }
                    return null;
                });

                //thread for given parts by Wednesday from neural factory(no more 5)
                Future<Void> wednesdayFuture = executorService.submit(() -> {
                    for (int i = 0; i < 5; i++) {
                        wednesdayFaction.goToNeutralFactory(neutralFactory.getParts());
                    }
                    return null;
                });

                worldFuture.get(1, TimeUnit.SECONDS);
                wednesdayFuture.get(1, TimeUnit.SECONDS);

            } catch (TimeoutException e) {
                System.err.println("Day " + day + " timed out");
            } catch (Exception e) {
                System.err.println("Error in day " + day + ": " + e.getMessage());
                e.printStackTrace();
            }
        }

        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }

        worldFaction.createRobots();
        wednesdayFaction.createRobots();

        //how many robots was created
        System.out.println(worldFaction);
        System.out.println(wednesdayFaction);

        //how many parts was given from factory
        System.out.println(worldFaction.getRobots().size() * 6 + worldFaction.getParts().size());
        System.out.println(wednesdayFaction.getRobots().size() * 6 + wednesdayFaction.getParts().size());
    }
}