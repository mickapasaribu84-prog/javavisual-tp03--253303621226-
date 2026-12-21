package com.unpri.charactermanager.service;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterType;
import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private List<Character> characters;

    public CharacterManager() {
        this.characters = new ArrayList<>();
    }

    // --- Bagian A: Core Methods ---
    public void addCharacter(Character c) {
        if (c == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null.");
        }

        if (characters.size() >= 20) {
            throw new IllegalArgumentException(
                "Kapasitas karakter penuh (maksimal 20)"
            );
        }

        if (isNameTaken(c.getName())) {
            throw new IllegalArgumentException(
                "Karakter dengan nama '" + c.getName() + "' sudah ada!"
            );
        }

        characters.add(c);
    }

    public Character findByName(String name) {
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public boolean removeCharacter(String name) {
        Character c = findByName(name);
        if (c != null) {
            characters.remove(c);
            return true;
        }
        return false;
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    // Defensive copy
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public boolean isNameTaken(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }

    // --- Bagian B: Mini-Challenge ---
    public double getAverageLevel() {
        if (characters.isEmpty()) {
            return 0.0;
        }

        int total = 0;
        for (Character c : characters) {
            total += c.getLevel();
        }
        return (double) total / characters.size();
    }

    public ArrayList<Character> findByType(CharacterType type) {
        ArrayList<Character> result = new ArrayList<>();

        for (Character c : characters) {
            if (c.getType() == type) {
                result.add(c);
            }
        }
        return result;
    }

    // --- Bagian C: Fitur Mandiri ---
    public boolean renameCharacter(String oldName, String newName) {
        Character target = findByName(oldName);

        if (target == null) {
            System.out.println(
                "Gagal: Karakter '" + oldName + "' tidak ditemukan."
            );
            return false;
        }

        if (isNameTaken(newName) &&
            !target.getName().equalsIgnoreCase(newName.trim())) {
            System.out.println(
                "Gagal: Nama '" + newName + "' sudah digunakan oleh karakter lain."
            );
            return false;
        }

        if (newName == null || newName.trim().isEmpty()) {
            return false;
        }

        target.setName(newName.trim());
        return true;
    }
}
