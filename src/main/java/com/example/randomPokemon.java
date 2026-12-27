package com.example;
//version 5.5

import java.util.ArrayList;
import java.util.Scanner;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TextField;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class randomPokemon extends Application{
    Pokedex pokedex = new Pokedex();

    @Override 
    public void start(Stage primaryStage) {
        GridPane pane = new GridPane();
        pane.setPadding(new Insets(15));
        pane.setAlignment(Pos.TOP_CENTER );
        pane.hgapProperty().bind(pane.widthProperty().divide(50));
        pane.setBackground(new Background(new BackgroundFill(Color.color(1, 1, 1), null, null)));

        ArrayList<ImageView> images = new ArrayList<>();
        images.add(new ImageView());
        images.add(new ImageView());
        images.add(new ImageView());

        ArrayList<Text> names = new ArrayList<>();
        names.add(new Text());
        names.add(new Text());
        names.add(new Text());

        ArrayList<Text> attributes = new ArrayList<>();
        attributes.add(new Text());
        attributes.add(new Text());
        attributes.add(new Text());

        ArrayList<ImageView> icons = new ArrayList<>();
        icons.add(new ImageView());
        icons.add(new ImageView());
        icons.add(new ImageView());
        
        ArrayList<VBox> columns = new ArrayList<>();
        columns.add(new VBox(15));
        columns.add(new VBox(15));
        columns.add(new VBox(15));

        ArrayList<HBox> attributeBoxes = new ArrayList<>();
        attributeBoxes.add(new HBox(10));
        attributeBoxes.add(new HBox(10));
        attributeBoxes.add(new HBox(10));

        for (ImageView image : images) {
            image.fitWidthProperty().bind(pane.widthProperty().divide(4.25));
            image.setPreserveRatio(true);
        }

        for (int i = 0; i < attributeBoxes.size(); i++) {
            attributeBoxes.get(i).setAlignment(Pos.CENTER);
            attributeBoxes.get(i).getChildren().addAll(icons.get(i), attributes.get(i));
        }

        for (int i = 0; i < columns.size(); i++) {
            VBox column = columns.get(i);
            column.getChildren().add(images.get(i));
            column.getChildren().add(names.get(i));
            icons.get(i).setPreserveRatio(true);
            column.getChildren().add(attributeBoxes.get(i));
            column.setAlignment(Pos.TOP_CENTER);
            
        }

        VBox buttonColumn1 = new VBox(10);
        VBox buttonColumn2 = new VBox(10);

        // menu button to change the background color
        MenuButton colorMenuButton = new MenuButton("Background \nColor");

        // menu item that allows a custom color to be set
        MenuItem customItem = new MenuItem("Custom");
        customItem.setOnAction(e -> {
            System.out.println("enter three values between 0 - 255");
            Scanner input = new Scanner(System.in);
            int r = input.nextInt();
            int g = input.nextInt();
            int b = input.nextInt();
            input.close();
            pane.setBackground(new Background(new BackgroundFill(Color.color(r/255.0, g/255.0, b/255.0), null, null)));
            updateFontColor(pane, names, attributes);
            });

        // create menu items with the primary colors from all mainline series games
        String[][] gameColors = {
                {"Pokémon Red", "DA3914"},
                {"Pokémon Green", "24A724"},
                {"Pokémon Blue", "2E50D8"},
                {"Pokémon Yellow", "FFD733"},
                {"Pokémon Gold", "DAA520"},
                {"Pokémon Silver", "C0C0C0"},
                {"Pokémon Crystal", "4FD9FF"},
                {"Pokémon Ruby", "CD2236"},
                {"Pokémon Sapphire", "3D51A7"},
                {"Pokémon Emerald", "009652"},
                {"Pokémon FireRed", "F15C01"},
                {"Pokémon LeafGreen", "9FDC00"},
                {"Pokémon Diamond", "90BEED"},
                {"Pokémon Pearl", "DD7CB1"},
                {"Pokémon Platinum", "A0A08D"},
                {"Pokémon HeartGold", "E8B502"},
                {"Pokémon SoulSilver", "AAB9CF"},
                {"Pokémon Black", "444444"},
                {"Pokémon White", "E1E1E1"},
                {"Pokémon Black 2", "303E51"},
                {"Pokémon White 2", "EBC5C3"},
                {"Pokémon X", "025DA6"},
                {"Pokémon Y", "EA1A3E"},
                {"Pokémon Omega Ruby", "AB2813"},
                {"Pokémon Alpha Sapphire", "26649C"},
                {"Pokémon Sun", "F1912B"},
                {"Pokémon Moon", "5599CA"},
                {"Pokémon Ultra Sun", "E95B2B"},
                {"Pokémon Ultra Moon", "226DB5"},
                {"Pokémon: Let's Go, Pikachu!", "F5DA26"},
                {"Pokémon: Let's Go, Eevee!", "D4924B"},
                {"Pokémon Sword", "00A1E9"},
                {"Pokémon Shield", "BF004F"},
                {"Pokémon Brilliant Diamond", "44BAE5"},
                {"Pokémon Shining Pearl", "DA7D99"},
                {"Pokémon Legends: Arceus", "36597B"},
                {"Pokémon Scarlet", "F34134"},
                {"Pokémon Violet", "8334B7"},
                {"Pokémon Legends: Z-A", "31CA56"},
                {"Pokémon Winds", "66E7A4"},
                {"Pokémon Waves", "096BE4"}
        };
        for (String[] gameColor : gameColors) {
            MenuItem gameColorItem = new MenuItem(gameColor[0]);
            Color backgroundColor = Color.web("#" + gameColor[1]);
            gameColorItem.setOnAction(e -> {
                pane.setBackground(new Background(new BackgroundFill(backgroundColor, null, null)));
                updateFontColor(pane, names, attributes);
            });
            colorMenuButton.getItems().add(gameColorItem);
        }
        colorMenuButton.getItems().add(customItem);

        Button filterButton = new Button("Filter");
        Button againButton = new Button("Again");

        Button primaryTypeButton= new Button("Primary \nType");
        Button numberButton = new Button("Number");
        Button genButton = new Button("Generation");
        Button japaneseNameButton = new Button("Japanese \nName");
        Button speciesButton = new Button("Species");
        Button heightButton = new Button("Height");
        Button weightButton = new Button("Weight");
        Button eggGroupsButton = new Button("Egg \nGroups");
        Button shinyButton = new Button("Shiny");

        // add the first column of buttons to the pane
        buttonColumn1.getChildren().addAll(primaryTypeButton, numberButton, genButton, japaneseNameButton, 
            speciesButton, heightButton, weightButton, eggGroupsButton, shinyButton);
        
        Button secondaryTypeButton= new Button("Secondary \nType");
        Button highestStatButton = new Button("Highest \nStat");
        Button lowestStatButton = new Button("Lowest \nStat");
        Button BSTButton = new Button("BST");
        Button abilitiesButton = new Button("Abilities");
        Button lastMoveButton = new Button("Last Move");
        Button colorButton = new Button("Color");
        Button shapeButton = new Button("Shape");
        Button dexEntriesButton = new Button("Pokedex \nEntries");

        // add the second column of buttons to the pane
        buttonColumn2.getChildren().addAll(secondaryTypeButton, highestStatButton, lowestStatButton, BSTButton, 
            abilitiesButton, lastMoveButton, colorButton, shapeButton, dexEntriesButton);

        pane.addRow(0, colorMenuButton, new Group(), filterButton, new Group(), againButton);
        Region spacer = new Region();
        spacer.setMinHeight(25);
        pane.addRow(1, spacer);
        pane.addRow(2, columns.get(0), columns.get(1), columns.get(2), buttonColumn1, buttonColumn2);
        
        EventHandler<ActionEvent> filterEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                Stage filterStage = new Stage();
                GridPane filterPane = new GridPane();
                filterPane.hgapProperty().bind(filterPane.widthProperty().divide(75));
                filterPane.setPadding(new Insets(25));
                filterPane.setPrefWidth(pane.widthProperty().doubleValue());
                filterPane.setPrefHeight(pane.heightProperty().doubleValue());
                filterPane.setBackground(pane.getBackground());

                // List which holds the current filters for each attribute
                ArrayList<ArrayList<String>> filters = new ArrayList<>();

                // lists for each attribute's filters
                ArrayList<String> idFilter = new ArrayList<>();
                ArrayList<String> numFilter = new ArrayList<>();
                ArrayList<String> genFilter = new ArrayList<>();
                ArrayList<String> nameFilter = new ArrayList<>();
                ArrayList<String> japaneseNameFilter = new ArrayList<>();
                ArrayList<String> speciesFilter = new ArrayList<>();
                ArrayList<String> highestStatFilter = new ArrayList<>();
                ArrayList<String> lowestStatFilter = new ArrayList<>();
                ArrayList<String> BSTFilter = new ArrayList<>();
                ArrayList<String> abilityFilter = new ArrayList<>();
                ArrayList<String> lastMoveFilter = new ArrayList<>();
                ArrayList<String> colorFilter = new ArrayList<>();
                ArrayList<String> shapeFilter = new ArrayList<>();
                ArrayList<String> eggGroupFilter = new ArrayList<>();
                ArrayList<String> dexEntryFilter = new ArrayList<>();
                ArrayList<String> primaryTypeFilter = new ArrayList<>();
                ArrayList<String> secondaryTypeFilter = new ArrayList<>();

                filters.add(idFilter);
                filters.add(numFilter);
                filters.add(genFilter);
                filters.add(nameFilter);
                filters.add(japaneseNameFilter);
                filters.add(speciesFilter);
                filters.add(highestStatFilter);
                filters.add(lowestStatFilter);
                filters.add(BSTFilter);
                filters.add(abilityFilter);
                filters.add(lastMoveFilter);
                filters.add(colorFilter);
                filters.add(shapeFilter);
                filters.add(eggGroupFilter);
                filters.add(dexEntryFilter);
                filters.add(primaryTypeFilter);
                filters.add(secondaryTypeFilter);

                ArrayList<VBox> filterColumns = new ArrayList<>();
                // add an VBox for each attribute that can be filtered
                for (int i = 0; i < 14; i++) {
                    filterColumns.add(new VBox(11));
                }

                // id filters: filter pokemon ids to only show default or special forms
                Text idText = new Text("ID\n");
                CheckBox idDefault = new CheckBox("Default\nform");
                CheckBox idSpecial = new CheckBox("Special\nform");
                idDefault.setOnAction(event -> {
                    if (idDefault.isSelected()) {
                        idFilter.add("Default");
                    } else {
                        idFilter.remove("Default");
                    }
                });
                idSpecial.setOnAction(event -> {
                    if (idSpecial.isSelected()) {
                        idFilter.add("Special");
                    } else {
                        idFilter.remove("Special");
                    }
                });
                filterColumns.get(0).getChildren().addAll(idText, idDefault, idSpecial);

                // number filters: filters the pokedex numbers to be between min and max values
                Text numText = new Text("Number\n");
                Text numMinText = new Text("Min");
                TextField numMin = new TextField("0");
                Text numMaxText = new Text("Max");
                TextField numMax = new TextField("1030");
                Region numSpacer = new Region();
                numSpacer.minHeightProperty().bind(filterPane.widthProperty().divide(8));
                filterColumns.get(0).getChildren().addAll(numSpacer, numText, numMinText, numMin, numMaxText, numMax);

                // name filters: filter the beginning and/or end of a name to include a substring
                Text nameText = new Text("Name\n");
                Text namepreixText = new Text("Sarts with");
                TextField namePrefix = new TextField();
                Text nameSuffixText = new Text("Ends with");
                TextField nameSuffix = new TextField();
                filterColumns.get(1).getChildren().addAll(nameText, namepreixText, namePrefix, nameSuffixText, nameSuffix);

                // Japanese name filters: filter the beginning and/or end of a name to include a substring
                Text JapaneseNameText = new Text("Japanese\nName");
                Text JapaneseNamepreixText = new Text("Sarts with");
                TextField JapaneseNamePrefix = new TextField();
                Text JapaneseNameSuffixText = new Text("Ends with");
                TextField JapaneseNameSuffix = new TextField();
                filterColumns.get(2).getChildren().addAll(
                    JapaneseNameText, JapaneseNamepreixText, JapaneseNamePrefix, JapaneseNameSuffixText, JapaneseNameSuffix);

                // species filters: filter the baginning and/or end of a species to include a substring
                Text speciesText = new Text("Species\n");
                Text speciespreixText = new Text("Sarts with");
                TextField speciesPrefix = new TextField();
                Text speciesSuffixText = new Text("Ends with");
                TextField speciesSuffix = new TextField();
                filterColumns.get(3).getChildren().addAll(
                    speciesText, speciespreixText, speciesPrefix, speciesSuffixText, speciesSuffix);

                // BST filters: filters BST to be between min and max values
                Text BSTText = new Text("BST\n");
                Text BSTMinText = new Text("Min");
                TextField BSTMin = new TextField("0");
                Text BSTMaxText = new Text("Max");
                TextField BSTMax = new TextField("1000");
                Region BSTSpacer = new Region();
                BSTSpacer.minHeightProperty().bind(filterPane.widthProperty().divide(10));
                filterColumns.get(1).getChildren().addAll(BSTSpacer, BSTText, BSTMinText, BSTMin, BSTMaxText, BSTMax);

                // abilities filters: filter the beginning and/or end of any ability to include a substring
                Text abliityText = new Text("Abliity\n");
                Text abliitypreixText = new Text("Sarts with");
                TextField abliityPrefix = new TextField();
                Text abliitySuffixText = new Text("Ends with");
                TextField abliitySuffix = new TextField();
                Region abilitySpacer = new Region();
                abilitySpacer.minHeightProperty().bind(filterPane.widthProperty().divide(10));
                filterColumns.get(2).getChildren().addAll(
                    abilitySpacer, abliityText, abliitypreixText, abliityPrefix, abliitySuffixText, abliitySuffix);

                // last move filters: filter the beginning and/or end of the last move to include a substring
                Text lastMoveText = new Text("Last Level\nUp Move");
                Text lastMovepreixText = new Text("Sarts with");
                TextField lastMovePrefix = new TextField();
                Text lastMoveSuffixText = new Text("Ends with");
                TextField lastMoveSuffix = new TextField();
                Region lastMoveSpacer = new Region();
                lastMoveSpacer.minHeightProperty().bind(filterPane.widthProperty().divide(10));
                filterColumns.get(3).getChildren().addAll(
                    lastMoveSpacer, lastMoveText, lastMovepreixText, lastMovePrefix, lastMoveSuffixText, lastMoveSuffix);

                // highest stat filters: allows the user to specify what the pokemon's highest stat is
                Text highestStatText = new Text("Highest Stat\n");
                CheckBox highestStat1 = new CheckBox("HP");
                CheckBox highestStat2 = new CheckBox("Attack");
                CheckBox highestStat3 = new CheckBox("Defense");
                CheckBox highestStat4 = new CheckBox("Special\nAttack");
                CheckBox highestStat5 = new CheckBox("Special\nDefense");
                CheckBox highestStat6 = new CheckBox("Speed");
                CheckBox[] highestStatCheckBoxes = {
                    highestStat1, highestStat2, highestStat3, highestStat4, highestStat5, highestStat6
                };
                String[] highestStatValues = {"HP", "Attack", "Defense", "Special Attack", "Special Defense", "Speed"};
                for (int i = 0; i < highestStatCheckBoxes.length; i++) {
                    int statIndex = i;
                    highestStatCheckBoxes[i].setOnAction(event -> {
                        String stat = highestStatValues[statIndex];
                        if (highestStatCheckBoxes[statIndex].isSelected()) {
                            highestStatFilter.add(stat);
                        } else {
                            highestStatFilter.remove(stat);
                        }
                    });
                }
                filterColumns.get(4).getChildren().addAll(
                    highestStatText, highestStat1, highestStat2, highestStat3, highestStat4, highestStat5, highestStat6);

                // lowest stat filters: allows the user to specify what the pokemon's lowest stat is
                Text lowestStatText = new Text("Lowest Stat\n");
                CheckBox lowestStat1 = new CheckBox("HP");
                CheckBox lowestStat2 = new CheckBox("Attack");
                CheckBox lowestStat3 = new CheckBox("Defense");
                CheckBox lowestStat4 = new CheckBox("Special\nAttack");
                CheckBox lowestStat5 = new CheckBox("Special\nDefense");
                CheckBox lowestStat6 = new CheckBox("Speed");
                CheckBox[] lowestStatCheckBoxes = {
                    lowestStat1, lowestStat2, lowestStat3, lowestStat4, lowestStat5, lowestStat6
                };
                for (int i = 0; i < lowestStatCheckBoxes.length; i++) {
                    int statIndex = i;
                    lowestStatCheckBoxes[i].setOnAction(event -> {
                        String stat = highestStatValues[statIndex];
                        if (lowestStatCheckBoxes[statIndex].isSelected()) {
                            lowestStatFilter.add(stat);
                        } else {
                            lowestStatFilter.remove(stat);
                        }
                    });
                }
                filterColumns.get(5).getChildren().addAll(
                    lowestStatText, lowestStat1, lowestStat2, lowestStat3, lowestStat4, lowestStat5, lowestStat6);

                // gen filters: allows the user to specify what gen(s) the pokemon are in
                Text genText = new Text("Generation\n");
                CheckBox gen1 = new CheckBox("Gen 1");
                CheckBox gen2 = new CheckBox("Gen 2");
                CheckBox gen3 = new CheckBox("Gen 3");
                CheckBox gen4 = new CheckBox("Gen 4");
                CheckBox gen5 = new CheckBox("Gen 5");
                CheckBox gen6 = new CheckBox("Gen 6");
                CheckBox gen7 = new CheckBox("Gen 7");
                CheckBox gen8 = new CheckBox("Gen 8");
                CheckBox gen9 = new CheckBox("Gen 9");
                CheckBox[] genCheckBoxes = {gen1, gen2, gen3, gen4, gen5, gen6, gen7, gen8, gen9};
                for (int i = 0; i < genCheckBoxes.length; i++) {
                    int generation = i + 1;
                    genCheckBoxes[i].setOnAction(event -> {
                        String generationValue = String.valueOf(generation);
                        if (genCheckBoxes[generation - 1].isSelected()) {
                            genFilter.add(generationValue);
                        } else {
                            genFilter.remove(generationValue);
                        }
                    });
                }
                filterColumns.get(6).getChildren().addAll(
                    genText, gen1, gen2, gen3, gen4, gen5, gen6, gen7, gen8, gen9);

                // color filters: allows the user to specify what the pokemon's color is
                Text colorText = new Text("Color\n");
                CheckBox black = new CheckBox("Black");
                CheckBox blue = new CheckBox("Blue");
                CheckBox brown = new CheckBox("Brown");
                CheckBox gray = new CheckBox("Gray");
                CheckBox green = new CheckBox("Green");
                CheckBox pink = new CheckBox("Pink");
                CheckBox purple = new CheckBox("Purple");
                CheckBox red = new CheckBox("Red");
                CheckBox white = new CheckBox("White");
                CheckBox yellow = new CheckBox("Yellow");
                CheckBox[] colorCheckBoxes = {black, blue, brown, gray, green, pink, purple, red, white, yellow};
                String[] colorValues = {"black", "blue", "brown", "gray", "green", "pink", "purple", "red", "white", "yellow"};
                for (int i = 0; i < colorCheckBoxes.length; i++) {
                    int colorIndex = i;
                    colorCheckBoxes[i].setOnAction(event -> {
                        String color = colorValues[colorIndex];
                        if (colorCheckBoxes[colorIndex].isSelected()) {
                            colorFilter.add(color);
                        } else {
                            colorFilter.remove(color);
                        }
                    });
                }
                filterColumns.get(7).getChildren().addAll(
                    colorText, black, blue, brown, gray, green, pink, purple, red, white, yellow);

                // shape filters: allows the user to specify what the pokemon's shape is
                Text shapeText = new Text("Shape\n");
                CheckBox ball = new CheckBox("Ball");
                CheckBox squiggle = new CheckBox("Squiggle");
                CheckBox fish = new CheckBox("Fish");
                CheckBox arms = new CheckBox("Arms");
                CheckBox blob = new CheckBox("Blob");
                CheckBox upright = new CheckBox("Upright");
                CheckBox legs = new CheckBox("Legs");
                CheckBox quadruped = new CheckBox("Quadruped");
                CheckBox wings = new CheckBox("Wings");
                CheckBox tentacles = new CheckBox("Tentacles");
                CheckBox heads = new CheckBox("Heads");
                CheckBox humanoid = new CheckBox("Humanoid");
                CheckBox bug_wings = new CheckBox("Bug-wings");
                CheckBox armor = new CheckBox("Armor");
                CheckBox[] shapeCheckBoxes = {
                    ball, squiggle, fish, arms, blob, upright, legs, quadruped, wings, tentacles, heads, humanoid,
                    bug_wings, armor
                };
                String[] shapeValues = {
                    "ball", "squiggle", "fish", "arms", "blob", "upright", "legs", "quadruped", "wings",
                    "tentacles", "heads", "humanoid", "bug-wings", "armor"
                };
                for (int i = 0; i < shapeCheckBoxes.length; i++) {
                    int shapeIndex = i;
                    shapeCheckBoxes[i].setOnAction(event -> {
                        String shape = shapeValues[shapeIndex];
                        if (shapeCheckBoxes[shapeIndex].isSelected()) {
                            shapeFilter.add(shape);
                        } else {
                            shapeFilter.remove(shape);
                        }
                    });
                }
                filterColumns.get(8).getChildren().addAll(
                    shapeText, ball, squiggle, fish, arms, blob, upright, legs, quadruped, wings, tentacles, heads, humanoid, bug_wings, armor);

                // egg group filters: allows the user to specify what one of the pokemon's egg group is
                Text eggGroupText = new Text("Egg Group\n");
                CheckBox monster = new CheckBox("Monster");
                CheckBox water1 = new CheckBox("Water 1");
                CheckBox bug = new CheckBox("Bug");
                CheckBox flying = new CheckBox("Flying");
                CheckBox ground = new CheckBox("Ground");
                CheckBox fairy = new CheckBox("Fairy");
                CheckBox plant = new CheckBox("Plant");
                CheckBox humanshape = new CheckBox("Humanshape");
                CheckBox water3 = new CheckBox("Water 3");
                CheckBox mineral = new CheckBox("Mineral");
                CheckBox indeterminate = new CheckBox("Indeterminate");
                CheckBox water2 = new CheckBox("Water 2");
                CheckBox ditto = new CheckBox("Ditto");
                CheckBox dragon = new CheckBox("Dragon");
                CheckBox no_eggs = new CheckBox("No-eggs");
                CheckBox[] eggGroupCheckBoxes = {
                    monster, water1, bug, flying, ground, fairy, plant, humanshape, water3, mineral, indeterminate,
                    water2, ditto, dragon, no_eggs
                };
                String[] eggGroupValues = {
                    "monster", "water1", "bug", "flying", "ground", "fairy", "plant", "humanshape", "water3",
                    "mineral", "indeterminate", "water2", "ditto", "dragon", "no-eggs"
                };
                for (int i = 0; i < eggGroupCheckBoxes.length; i++) {
                    int eggGroupIndex = i;
                    eggGroupCheckBoxes[i].setOnAction(event -> {
                        String eggGroup = eggGroupValues[eggGroupIndex];
                        if (eggGroupCheckBoxes[eggGroupIndex].isSelected()) {
                            eggGroupFilter.add(eggGroup);
                        } else {
                            eggGroupFilter.remove(eggGroup);
                        }
                    });
                }
                filterColumns.get(9).getChildren().addAll(
                    eggGroupText, monster, water1, bug, flying, ground, fairy, plant, humanshape, water3, mineral, indeterminate, water2, ditto, dragon, no_eggs);

                // primary type filters: filter the pokemon based on their primary types
                Text primaryTypeText = new Text("Primary\nType");
                CheckBox normalPType = new CheckBox("Normal");
                CheckBox grassPType = new CheckBox("Grass");
                CheckBox firePType = new CheckBox("Fire");
                CheckBox waterPType = new CheckBox("Water");
                CheckBox electricPType = new CheckBox("Electric");
                CheckBox bugPType = new CheckBox("Bug");
                CheckBox flyingPType = new CheckBox("Flying");
                CheckBox rockPType = new CheckBox("Rock");
                CheckBox poisonPType = new CheckBox("Poison");
                CheckBox groundPType = new CheckBox("Ground");
                CheckBox icePType = new CheckBox("Ice");
                CheckBox fightingPType = new CheckBox("Fighting");
                CheckBox psychicPType = new CheckBox("Psychic");
                CheckBox ghostPType = new CheckBox("Ghost");
                CheckBox dragonPType = new CheckBox("Dragon");
                CheckBox darkPType = new CheckBox("Dark");
                CheckBox steelPType = new CheckBox("Steel");
                CheckBox fairyPType = new CheckBox("Fairy");
                CheckBox[] primaryTypeCheckBoxes = {
                    normalPType, grassPType, firePType, waterPType, electricPType, bugPType, flyingPType, rockPType,
                    poisonPType, groundPType, icePType, fightingPType, psychicPType, ghostPType, dragonPType, darkPType,
                    steelPType, fairyPType
                };
                String[] primaryTypeValues = {
                    "normal", "grass", "fire", "water", "electric", "bug", "flying", "rock", "poison", "ground",
                    "ice", "fighting", "psychic", "ghost", "dragon", "dark", "steel", "fairy"
                };
                for (int i = 0; i < primaryTypeCheckBoxes.length; i++) {
                    int typeIndex = i;
                    primaryTypeCheckBoxes[i].setOnAction(event -> {
                        String type = primaryTypeValues[typeIndex];
                        if (primaryTypeCheckBoxes[typeIndex].isSelected()) {
                            primaryTypeFilter.add(type);
                        } else {
                            primaryTypeFilter.remove(type);
                        }
                    });
                }
                filterColumns.get(11).getChildren().addAll( primaryTypeText,
                    normalPType, grassPType, firePType, waterPType, electricPType, bugPType, flyingPType, rockPType, poisonPType,
                    groundPType, icePType, fightingPType, psychicPType, ghostPType, dragonPType, darkPType, steelPType, fairyPType
                );

                // secondary type filters: filter the pokemon based on their secondary types
                Text secondaryTypeText = new Text("Secondary\nType");
                CheckBox normalSType = new CheckBox("Normal");
                CheckBox grassSType = new CheckBox("Grass");
                CheckBox fireSType = new CheckBox("Fire");
                CheckBox waterSType = new CheckBox("Water");
                CheckBox electricSType = new CheckBox("Electric");
                CheckBox bugSType = new CheckBox("Bug");
                CheckBox flyingSType = new CheckBox("Flying");
                CheckBox rockSType = new CheckBox("Rock");
                CheckBox poisonSType = new CheckBox("Poison");
                CheckBox groundSType = new CheckBox("Ground");
                CheckBox iceSType = new CheckBox("Ice");
                CheckBox fightingSType = new CheckBox("Fighting");
                CheckBox psychicSType = new CheckBox("Psychic");
                CheckBox ghostSType = new CheckBox("Ghost");
                CheckBox dragonSType = new CheckBox("Dragon");
                CheckBox darkSType = new CheckBox("Dark");
                CheckBox steelSType = new CheckBox("Steel");
                CheckBox fairySType = new CheckBox("Fairy");
                CheckBox[] secondaryTypeCheckBoxes = {
                    normalSType, grassSType, fireSType, waterSType, electricSType, bugSType, flyingSType, rockSType,
                    poisonSType, groundSType, iceSType, fightingSType, psychicSType, ghostSType, dragonSType, darkSType,
                    steelSType, fairySType
                };
                for (int i = 0; i < secondaryTypeCheckBoxes.length; i++) {
                    int typeIndex = i;
                    secondaryTypeCheckBoxes[i].setOnAction(event -> {
                        String type = primaryTypeValues[typeIndex];
                        if (secondaryTypeCheckBoxes[typeIndex].isSelected()) {
                            secondaryTypeFilter.add(type);
                        } else {
                            secondaryTypeFilter.remove(type);
                        }
                    });
                }
                filterColumns.get(12).getChildren().addAll( secondaryTypeText,
                    normalSType, grassSType, fireSType, waterSType, electricSType, bugSType, flyingSType, rockSType, poisonSType,
                    groundSType, iceSType, fightingSType, psychicSType, ghostSType, dragonSType, darkSType, steelSType, fairySType
                );

                // dex entry filters: filter based on the number of pokedx entries
                Text dexEntriesText = new Text("Number of\nDex Entries");
                Text dexEntriesMinText = new Text("Min");
                TextField dexEntriesMin = new TextField("0");
                Text dexEntriesMaxText = new Text("Max");
                TextField dexEntriesMax = new TextField("30");
                Region applySpacer = new Region();
                applySpacer.minHeightProperty().bind(filterPane.heightProperty().divide(10));
                filterColumns.get(13).getChildren().addAll(dexEntriesText, dexEntriesMinText, dexEntriesMin, dexEntriesMaxText, dexEntriesMax, applySpacer);

                Button applyButton = new Button("Apply");
                applyButton.setOnAction(event -> {
                    numFilter.clear();
                    String numMinValue = numMin.getText();
                    String numMaxValue = numMax.getText();
                    numFilter.add(numMinValue);
                    numFilter.add(numMaxValue);
                    nameFilter.clear();
                    nameFilter.add(namePrefix.getText());
                    nameFilter.add(nameSuffix.getText());
                    japaneseNameFilter.clear();
                    japaneseNameFilter.add(JapaneseNamePrefix.getText());
                    japaneseNameFilter.add(JapaneseNameSuffix.getText());
                    speciesFilter.clear();
                    speciesFilter.add(speciesPrefix.getText());
                    speciesFilter.add(speciesSuffix.getText());
                    BSTFilter.clear();
                    BSTFilter.add(BSTMin.getText());
                    BSTFilter.add(BSTMax.getText());
                    abilityFilter.clear();
                    abilityFilter.add(abliityPrefix.getText());
                    abilityFilter.add(abliitySuffix.getText());
                    lastMoveFilter.clear();
                    lastMoveFilter.add(lastMovePrefix.getText());
                    lastMoveFilter.add(lastMoveSuffix.getText());
                    dexEntryFilter.clear();
                    dexEntryFilter.add(dexEntriesMin.getText());
                    dexEntryFilter.add(dexEntriesMax.getText());
                    if (pokedex.filter(filters)) {
                        filterStage.close();
                        againButton.fire();
                    }
                });
                filterColumns.get(13).getChildren().add(applyButton);

                for (int i = 0; i < filterColumns.size(); i++) {
                    filterPane.addColumn(i, filterColumns.get(i));
                }

                filterPane.widthProperty().addListener((obs, oldVal, newVal) -> {
                    Font font = new Font(newVal.doubleValue()/90);
                    double textboxMaxWidth = newVal.doubleValue()/25;

                    for (VBox filterColumn : filterColumns) {
                        for (Node filterControl : filterColumn.getChildren()) {
                            if (filterControl instanceof Text text) {
                                text.setFont(font);
                                text.setFill(attributes.getFirst().getFill());
                            } else if (filterControl instanceof CheckBox checkBox) {
                                checkBox.setFont(font);
                                checkBox.setTextFill(attributes.getFirst().getFill());
                            } else if (filterControl instanceof TextField textField) {
                                textField.setFont(font);
                                textField.setMaxWidth(textboxMaxWidth);
                            }
                        }
                    }

                    applyButton.setPrefSize(textboxMaxWidth*2, textboxMaxWidth/8);
                    applyButton.setFont(font);
                });
                
                Scene dexScene = new Scene(filterPane);
                filterStage.setTitle("Filters");
                filterStage.setScene(dexScene);
                filterStage.show();
            }
        };
        EventHandler<ActionEvent> genEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(String.valueOf(pokedex.getActivePokemon(i + 1).getGen()));
                }
            }
        };
        EventHandler<ActionEvent> heightEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getHeight());
                }
            }
        };
        EventHandler<ActionEvent> weightEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getWeight());
                }
            }
        };
        EventHandler<ActionEvent> eggGroupsEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    String[] eggGroups = pokedex.getActivePokemon(i + 1).getEggGroups();
                    String text = eggGroups[0];
                    if (eggGroups.length > 1) {
                        text += "\n" + eggGroups[1].trim();
                    }
                    attributes.get(i).setText(text);
                }
            }
        };
        EventHandler<ActionEvent> numberEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(String.valueOf(pokedex.getActivePokemon(i + 1).getNumber()));
                }
            }
        };
        EventHandler<ActionEvent> japaneseNameEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getJapaneseName());
                }
            }
        };
        EventHandler<ActionEvent> shinyEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < images.size(); i++) {
                    images.get(i).setImage(pokedex.getActivePokemon(i + 1).getShinyImage());
                }
            }
        };
        EventHandler<ActionEvent> dexEntriesEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                Stage dexStage = new Stage();
                Pane dexPane = new Pane();
                dexPane.setPrefWidth(pane.widthProperty().doubleValue());
                dexPane.setPrefHeight(pane.heightProperty().doubleValue());
                dexPane.setBackground(pane.getBackground());
                HBox dexHBox = new HBox(5);
                dexHBox.setPadding(new Insets(10));
                VBox dexCoulmn1 = new VBox();
                VBox dexCoulmn2 = new VBox();
                VBox dexCoulmn3 = new VBox();
                Text[] dexEntries = new Text[3];

                dexHBox.getChildren().addAll(dexCoulmn1, dexCoulmn2, dexCoulmn3);

                for (int i = 0; i < 3; i++) {
                dexEntries[i] = new Text(pokedex.getActivePokemon(i + 1).getDexEntries());
                dexEntries[i].setFill(attributes.getFirst().getFill());
                Text name = new Text(pokedex.getActivePokemon(i + 1).getName());
                name.setFont(new Font(20));
                name.setFill(attributes.getFirst().getFill());
                VBox column = (VBox)dexHBox.getChildren().get(i);
                column.getChildren().add(name);
                column.getChildren().add(dexEntries[i]);
                }
                
                dexPane.getChildren().add(dexHBox);

                dexPane.widthProperty().addListener((obs, oldVal, newVal) -> {
                    Font font = new Font(newVal.doubleValue()/115);
                    for (Text dexEntry : dexEntries) {
                        dexEntry.setFont(font);
                    }
                });
                
                Scene dexScene = new Scene(dexPane);
                dexStage.setTitle("Pokedex Entries");
                dexStage.setScene(dexScene);
                dexStage.show();
            }
        };
        EventHandler<ActionEvent> againEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                pokedex.again();
                reset(images, attributes, icons);

                for (int i = 0; i < names.size(); i++) {
                    names.get(i).setText(pokedex.getActivePokemon(i + 1).getName());
                }
            }
        };

        EventHandler<ActionEvent> speciesEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getSpecies());
                }
            }
        };
        EventHandler<ActionEvent> highestStatEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getHighestStat());
                }
            }
        };
        EventHandler<ActionEvent> lowestStatEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getLowestStat());
                }
            }
        };
        EventHandler<ActionEvent> BSTEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(String.valueOf(pokedex.getActivePokemon(i + 1).getBST()));
                }
            }
        };
        EventHandler<ActionEvent> abilitiesEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    String text = "";
                    for (String ability : pokedex.getActivePokemon(i + 1).getAbilities()) {
                        text += ability.trim() + "\n";
                    }
                    attributes.get(i).setText(text);
                }
            }
        };
        EventHandler<ActionEvent> lastMoveEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getLastMove());
                }
            }
        };
        EventHandler<ActionEvent> colorEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getColor());
                }
            }
        };
        EventHandler<ActionEvent> shapeEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getShape());
                    icons.get(i).setImage(pokedex.getActivePokemon(i + 1).getShapeIcon());
                    icons.get(i).setFitWidth(pane.widthProperty().getValue() / 35);
                }
            }
        };

        EventHandler<ActionEvent> primaryTypeEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getPrimaryType());
                }
            }
        };
        EventHandler<ActionEvent> secondaryTypeEvent = new EventHandler<ActionEvent>() {
            public void handle(ActionEvent e) {
                reset(images, attributes, icons);
                for (int i = 0; i < attributes.size(); i++) {
                    attributes.get(i).setText(pokedex.getActivePokemon(i + 1).getSecondaryType());
                }
            }
        };

        filterButton.setOnAction(filterEvent);
        heightButton.setOnAction(heightEvent);
        weightButton.setOnAction(weightEvent);
        numberButton.setOnAction(numberEvent);
        japaneseNameButton.setOnAction(japaneseNameEvent);
        shinyButton.setOnAction(shinyEvent);
        againButton.setOnAction(againEvent);
        speciesButton.setOnAction(speciesEvent);
        highestStatButton.setOnAction(highestStatEvent);
        lowestStatButton.setOnAction(lowestStatEvent);
        dexEntriesButton.setOnAction(dexEntriesEvent);
        genButton.setOnAction(genEvent);
        eggGroupsButton.setOnAction(eggGroupsEvent);
        BSTButton.setOnAction(BSTEvent);
        abilitiesButton.setOnAction(abilitiesEvent);
        lastMoveButton.setOnAction(lastMoveEvent);
        colorButton.setOnAction(colorEvent);
        shapeButton.setOnAction(shapeEvent);
        primaryTypeButton.setOnAction(primaryTypeEvent);
        secondaryTypeButton.setOnAction(secondaryTypeEvent);

        Button[] buttons = {
            heightButton,
            weightButton,
            numberButton,
            japaneseNameButton,
            shinyButton,
            againButton,
            speciesButton,
            highestStatButton,
            lowestStatButton,
            dexEntriesButton,
            genButton,
            eggGroupsButton,
            BSTButton,
            abilitiesButton,
            lastMoveButton,
            colorButton,
            shapeButton,
            filterButton,
            primaryTypeButton,
            secondaryTypeButton
        };

        // dynamically change the sizes of the buttons and text based on the size of the window
            pane.widthProperty().addListener((obs, oldVal, newVal) -> {
                Font buttonFont = new Font(newVal.doubleValue()/85);
                Font labelFont = new Font(newVal.doubleValue()/45);
                double width = newVal.doubleValue()/8;
                double height = newVal.doubleValue()/23;

                colorMenuButton.setFont(buttonFont);
                colorMenuButton.setPrefWidth(width);
                colorMenuButton.setPrefHeight(height);

                for (Text name : names) {
                    name.setFont(labelFont);
                }
                for (Text attribute : attributes) {
                    attribute.setFont(labelFont);
                }

                for (Button button : buttons) {
                    button.setPrefWidth(width);
                    button.setPrefHeight(height);
                    button.setFont(buttonFont);
                }
            });

        // initialize the stats of all the pokemon
        pokedex.initPokedex();

        //create a scene
        Scene scene = new Scene(pane,1280, 720);
        primaryStage.setTitle("Random Pokemon Generator");
        primaryStage.setScene(scene);
        primaryStage.show();

        againButton.fire();

    }

    // change the color of the font depending on whether the background is light or dark
    public void updateFontColor(Pane pane, ArrayList<Text> names, ArrayList<Text> attributes) {
        Color textColor;
        Paint paint = pane.getBackground().getFills().get(0).getFill();
        double rgb = ((Color) paint).getRed() + ((Color) paint).getGreen() +((Color) paint).getBlue();
        if (rgb < 1.5) {
            textColor = Color.WHITE;
        }
        else {
            textColor = Color.BLACK;
        }
        for (Text name : names) {
            name.setFill(textColor);
        }
        for (Text attribute : attributes) {
            attribute.setFill(textColor);
        }

    }

    public void reset(ArrayList<ImageView> images, ArrayList<Text> attributes, ArrayList<ImageView> icons) {
        for (int i = 0; i < images.size(); i++) {
            images.get(i).setImage(pokedex.getActivePokemon(i + 1).getNormalImage());
        }

        for (int i = 0; i < attributes.size(); i++) {
            attributes.get(i).setText(null);
        }

        for (int i = 0; i < icons.size(); i++) {
            icons.get(i).setImage(null);
            icons.get(i).setFitWidth(0);
        }

    }

    public static void main(String[] args) {
        launch(args);

    }
}
