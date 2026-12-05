package com.example;

import java.util.HashMap;

public class Type {
    String typeName;
    HashMap<String, Double> typeEffectiveness = new HashMap<String, Double>();

    Type(String typeName) {
        this.typeName = typeName;

        typeEffectiveness.put("Bug", Double.valueOf(1));
        typeEffectiveness.put("Dark", Double.valueOf(1));
        typeEffectiveness.put("Dragon", Double.valueOf(1));
        typeEffectiveness.put("Electric", Double.valueOf(1));
        typeEffectiveness.put("Fairy", Double.valueOf(1));
        typeEffectiveness.put("Fighting", Double.valueOf(1));
        typeEffectiveness.put("Fire", Double.valueOf(1));
        typeEffectiveness.put("Flying", Double.valueOf(1));
        typeEffectiveness.put("Ghost", Double.valueOf(1));
        typeEffectiveness.put("Grass", Double.valueOf(1));
        typeEffectiveness.put("Ground", Double.valueOf(1));
        typeEffectiveness.put("Ice", Double.valueOf(1));
        typeEffectiveness.put("Normal", Double.valueOf(1));
        typeEffectiveness.put("Poison", Double.valueOf(1));
        typeEffectiveness.put("Psychic", Double.valueOf(1));
        typeEffectiveness.put("Rock", Double.valueOf(1));
        typeEffectiveness.put("Steel", Double.valueOf(1));
        typeEffectiveness.put("Water", Double.valueOf(1));

        switch (typeName) {
            case "bug":
                typeEffectiveness.put("Fire", Double.valueOf(2));
                typeEffectiveness.put("Grass", Double.valueOf(.5));
                typeEffectiveness.put("Fighting", Double.valueOf(.5));
                typeEffectiveness.put("Ground", Double.valueOf(.5));
                typeEffectiveness.put("Flying",Double.valueOf(2));
                typeEffectiveness.put("Rock",Double.valueOf(2));

                break;
        
            case "dark":
                typeEffectiveness.put("Fighting",Double.valueOf(2));
                typeEffectiveness.put("Psychic",Double.valueOf(0));
                typeEffectiveness.put("Bug",Double.valueOf(2));
                typeEffectiveness.put("Ghost",Double.valueOf(.5));
                typeEffectiveness.put("Dark",Double.valueOf(.5));
                typeEffectiveness.put("Fairy",Double.valueOf(2));

                break;

            case "dragon":
                typeEffectiveness.put("Fire", Double.valueOf(.5));
                typeEffectiveness.put("Water",Double.valueOf(.5));
                typeEffectiveness.put("Electric",Double.valueOf(.5));
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Ice",Double.valueOf(2));
                typeEffectiveness.put("Dragon",Double.valueOf(2));
                typeEffectiveness.put("Fairy",Double.valueOf(2));

                break;

            case "electric":
                typeEffectiveness.put("Electric",Double.valueOf(.5));
                typeEffectiveness.put("Flying",Double.valueOf(.5));
                typeEffectiveness.put("Steel",Double.valueOf(.5));
                typeEffectiveness.put("Ground",Double.valueOf(2));

                break;

            case "fairy":
                typeEffectiveness.put("Dragon",Double.valueOf(0));
                typeEffectiveness.put("Fighting",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Dark",Double.valueOf(.5));
                typeEffectiveness.put("Poison",Double.valueOf(2));
                typeEffectiveness.put("Steel",Double.valueOf(2));

                break;

            case "fighting":
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Rock",Double.valueOf(.5));
                typeEffectiveness.put("Dark",Double.valueOf(.5));
                typeEffectiveness.put("Flying",Double.valueOf(2));
                typeEffectiveness.put("Psychic",Double.valueOf(2));
                typeEffectiveness.put("Fairy",Double.valueOf(2));

                break;

            case "fire":
                typeEffectiveness.put("Fire",Double.valueOf(.5));
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Ice",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Steel",Double.valueOf(.5));
                typeEffectiveness.put("Fairy",Double.valueOf(.5));
                typeEffectiveness.put("Water",Double.valueOf(2));
                typeEffectiveness.put("Ground",Double.valueOf(2));
                typeEffectiveness.put("Rock",Double.valueOf(2));

                break;

            case "flying":
                typeEffectiveness.put("Ground",Double.valueOf(0));
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Fighting",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Electric",Double.valueOf(2));
                typeEffectiveness.put("Ice",Double.valueOf(2));
                typeEffectiveness.put("Rock",Double.valueOf(2));

                break;

            case "ghost":
                typeEffectiveness.put("Normal",Double.valueOf(0));
                typeEffectiveness.put("Fighting",Double.valueOf(0));
                typeEffectiveness.put("Poison",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Ghost",Double.valueOf(2));
                typeEffectiveness.put("Dark",Double.valueOf(2));

                break;

            case "grass":
                typeEffectiveness.put("Water",Double.valueOf(.5));
                typeEffectiveness.put("Electric",Double.valueOf(.5));
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Ground",Double.valueOf(.5));
                typeEffectiveness.put("Fire",Double.valueOf(2));
                typeEffectiveness.put("Ice",Double.valueOf(2));
                typeEffectiveness.put("Poison",Double.valueOf(2));
                typeEffectiveness.put("Flying",Double.valueOf(2));
                typeEffectiveness.put("Bug",Double.valueOf(2));

                break;

            case "ground":
                typeEffectiveness.put("Electic",Double.valueOf(0));
                typeEffectiveness.put("Poison",Double.valueOf(.5));
                typeEffectiveness.put("Rock",Double.valueOf(.5));
                typeEffectiveness.put("Water",Double.valueOf(2));
                typeEffectiveness.put("Grass",Double.valueOf(2));
                typeEffectiveness.put("Ice",Double.valueOf(2));

                break;

            case "ice":
                typeEffectiveness.put("Ice",Double.valueOf(.5));
                typeEffectiveness.put("Fire",Double.valueOf(2));
                typeEffectiveness.put("Fighting",Double.valueOf(2));
                typeEffectiveness.put("Rock",Double.valueOf(2));
                typeEffectiveness.put("Steel",Double.valueOf(2));

                break;

            case "normal":
                typeEffectiveness.put("Ghost",Double.valueOf(0));
                typeEffectiveness.put("Fighting",Double.valueOf(2));

                break;

            case "poison":
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Fighting",Double.valueOf(.5));
                typeEffectiveness.put("Poison",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Fairy",Double.valueOf(.5));
                typeEffectiveness.put("Ground",Double.valueOf(2));
                typeEffectiveness.put("Psychic",Double.valueOf(2));

                break;

            case "psychic":
                typeEffectiveness.put("Fighting",Double.valueOf(.5));
                typeEffectiveness.put("Psychic",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(2));
                typeEffectiveness.put("Ghost",Double.valueOf(2));
                typeEffectiveness.put("Dark",Double.valueOf(2));

                break;

            case "rock":
                typeEffectiveness.put("Normal",Double.valueOf(.5));
                typeEffectiveness.put("Fire",Double.valueOf(.5));
                typeEffectiveness.put("Poison",Double.valueOf(.5));
                typeEffectiveness.put("Flying",Double.valueOf(.5));
                typeEffectiveness.put("Water",Double.valueOf(2));
                typeEffectiveness.put("Grass",Double.valueOf(2));
                typeEffectiveness.put("Fighting",Double.valueOf(2));
                typeEffectiveness.put("Ground",Double.valueOf(2));
                typeEffectiveness.put("Steel",Double.valueOf(2));

                break;

            case "steel":
                typeEffectiveness.put("Poison",Double.valueOf(0));
                typeEffectiveness.put("Normal",Double.valueOf(.5));
                typeEffectiveness.put("Grass",Double.valueOf(.5));
                typeEffectiveness.put("Ice",Double.valueOf(.5));
                typeEffectiveness.put("Flying",Double.valueOf(.5));
                typeEffectiveness.put("Psychic",Double.valueOf(.5));
                typeEffectiveness.put("Bug",Double.valueOf(.5));
                typeEffectiveness.put("Rock",Double.valueOf(.5));
                typeEffectiveness.put("Dragon",Double.valueOf(.5));
                typeEffectiveness.put("Steel",Double.valueOf(.5));
                typeEffectiveness.put("Fairy",Double.valueOf(.5));
                typeEffectiveness.put("Fire",Double.valueOf(2));
                typeEffectiveness.put("Fighting",Double.valueOf(2));
                typeEffectiveness.put("Ground",Double.valueOf(2));

                break;

            case "water":
                typeEffectiveness.put("Fire",Double.valueOf(.5));
                typeEffectiveness.put("Water",Double.valueOf(.5));
                typeEffectiveness.put("Ice",Double.valueOf(.5));
                typeEffectiveness.put("Steel",Double.valueOf(.5));
                typeEffectiveness.put("Electric",Double.valueOf(2));
                typeEffectiveness.put("Grass",Double.valueOf(2));

                break;
                
            default:
                break;
        }
    }
}
