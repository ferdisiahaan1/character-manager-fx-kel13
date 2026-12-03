package com.unpri.charactermanager.model;

public final class Character {

    private final String name;
    private final CharacterType type;
    private final int level;

    public Character(String name, CharacterType type, int level) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama wajib diisi");
        }
        if (type == null) {
            throw new IllegalArgumentException("Tipe karakter wajib dipilih");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus antara 1 dan 99");
        }

        this.name = name.trim();
        this.type = type;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public CharacterType getType() {
        return type;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        return level * 10;
    }

    public int getAttackPower() {
        return level * 2;
    }
}
