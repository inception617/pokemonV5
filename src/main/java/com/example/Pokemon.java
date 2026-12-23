package com.example;

import javafx.scene.image.Image;

public class Pokemon {
    int id = 0;
    int number = 0;
    int gen = 0;
    String name = "name";
    String japaneseName = "japanese";
    String species = "species";
    String height = "height";
    String weight = "weight";
    String highestStat = "high";
    String lowestStat = "low";
    int BST = 0;
    String[] abilities = new String[3];
    String lastMove = "last move";
    String color = "color";
    String shape = "shape";
    String growthRate = "growth rate";
    String[] eggGroups = new String[2];
    String dexEntries = "\t";
    int numOfDexEntries = 1;
    Image normalImage;
    Image shinyImage;
    Type type1;
    Type type2;
    int shapeIconID; 

    Pokemon(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public void setJapanese(String japaneseName) {
        this.japaneseName = japaneseName;
    }

    public void setType1(Type type1) {
        this.type1 = type1;
    }

    public void setType2(Type type2) {
        this.type2 = type2;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    // getter methods for each attribute
    public int getId() {
        return this.id;
    }
    public int getNumber() {
        return this.number;
    }
    public int getGen() {
        return this.gen;
    }
    public String getName() {
        return this.name;
    }
    public String getJapaneseName() {
        return this.japaneseName;
    }
    public String getSpecies() {
        return this.species;
    }
    public String getHeight() {
        return this.height;
    }
    public String getWeight() {
        return this.weight;
    }
    public String getHighestStat() {
        return this.highestStat;
    }
    public String getLowestStat() {
        return this.lowestStat;
    }
    public int getBST() {
        return this.BST;
    }
    public String[] getAbilities() {
        return this.abilities;
    }
    public String getLastMove() {
        return this.lastMove;
    }
    public String getColor() {
        return this.color;
    }
    public String getPrimaryType() {
        return this.type1.typeName;
    }
    public String getSecondaryType() {
        return this.type2.typeName;
    }
    public String getShape() {
        return this.shape;
    }
    public String getGrowthRate() {
        return this.growthRate;
    }
    public String[] getEggGroups() {
        return this.eggGroups;
    }
    public String getDexEntries() {
        return this.dexEntries;
    }
    public Image getNormalImage() {
        if (normalImage == null) {
            this.normalImage = new Image("file:Sprites\\color\\" + id + ".png");
        }
        return this.normalImage;
    }
    public Image getShinyImage() {
        return new Image("file:Sprites\\shiny\\" + id + ".png");
    }
    public Image getShapeIcon() {
        return new Image("file:Sprites\\shapes\\" + shapeIconID + ".png");
    }


    public void initStats(String[] attributes) {
        this.number = Integer.parseInt(attributes[1]);
        this.gen = Integer.parseInt(attributes[2]);
        this.japaneseName = attributes[4];
        this.type1 = new Type(attributes[5]);
        this.type2 = new Type(attributes[6]);
        this.species = attributes[7].replace("\"", "");
        double heightNum = Double.parseDouble(attributes[8]) * 0.328 + .05;                 // convert height from .1 meters to feet and inches
        String feet = String.valueOf((int)(heightNum));   
        String inches = String.valueOf((int)(((heightNum) - (int)(heightNum)) * 12));                           
        this.height = feet + "' " + inches + "\"";
        this.weight = String.valueOf(Double.parseDouble(attributes[9]) * 0.22) + " lbs";    // convert weight from .1 kilograms to lbs
        // use replace() to remove the quotes that surround certain attributes
        this.highestStat = attributes[10].replace("\"", "");
        this.lowestStat = attributes[11].replace("\"", "");
        this.BST = Integer.parseInt(attributes[12]);
        this.abilities = attributes[13].replace("\"", "").split(":");
        this.lastMove = attributes[14].replace("\"", "");
        this.color = attributes[15];
        this.shape = attributes[16];
        //this.growthRate = attributes[15];
        this.eggGroups = attributes[17].replace("\"", "").split(":");
        attributes[18] = attributes[18].replace("\"", "");
        attributes[18] = attributes[18].replace("\\n", "\n");
        int n = attributes[18].length();
        int i = 0;
        int maxLineLenght = 80;
        while (i < n) {
                if ( i + maxLineLenght < n) {
                    String sub = attributes[18].substring(i, i + maxLineLenght);
                    if (sub.contains("\n")) {
                        this.dexEntries += (sub.substring(0, sub.indexOf("\n")+1) + "\t");
                        i += sub.indexOf("\n") + 2;
                        numOfDexEntries++;
                    }
                    else {
                        String end = sub.substring(sub.length() - 8);
                        int distanceToSpace = sub.length() - 8 + breakOnSpace(end);
                        this.dexEntries += (sub.substring(0, distanceToSpace) + "\n");
                        i += distanceToSpace + 1;
                    }

                }
                else {
                    this.dexEntries += (attributes[18].substring(i));
                    break;
                }

        }
        switch (shape) {
            case "ball":
                this.shapeIconID = 1;
                break;
            case "squiggle":
                this.shapeIconID = 2;
                break;
        
            case "fish":
                this.shapeIconID = 3;
                break;
        
            case "arms":
                this.shapeIconID = 4;
                break;
            case "blob":
                this.shapeIconID = 5;
                break;
        
            case "upright":
                this.shapeIconID = 6;
                break;
        
            case "legs":
                this.shapeIconID = 7;
                break;
            case "quadruped":
                this.shapeIconID = 8;
                break;
        
            case "wings":
                this.shapeIconID = 9;
                break;
        
            case "tentacles":
                this.shapeIconID = 10;
                break;
            case "heads":
                this.shapeIconID = 11;
                break;
        
            case "humanoid":
                this.shapeIconID = 12;
                break;
        
            case "bug-wings":
                this.shapeIconID = 13;
                break;

            case "armor":
                this.shapeIconID = 14;
                break;
        
            default:
                break;
        }

    }

    private static int breakOnSpace(String s) {
        int n = s.length();
        // check if the substring contains a space
        if (s.contains(" ")) {
            // find the location of the space
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == ' ') {
                    return i;
                }
            }
        }
        return n;
    }
}