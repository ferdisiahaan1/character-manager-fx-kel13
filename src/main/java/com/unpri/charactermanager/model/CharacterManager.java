package com.unpri.charactermanager.model;

import java.util.ArrayList;

public final class CharacterManager {

    private final ArrayList<Character> characters = new ArrayList<>();

    public boolean addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null");
        }
        if (isNameTaken(character.getName())) {
            return false;
        }
        return characters.add(character);
    }

    public ArrayList<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public boolean isNameTaken(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        String normalizedName = name.trim();
        return characters.stream()
                .anyMatch(character -> character.getName().equalsIgnoreCase(normalizedName));
    }

    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0;
        }
        return characters.stream()
                .mapToInt(Character::getLevel)
                .average()
                .orElse(0);
    }
}
