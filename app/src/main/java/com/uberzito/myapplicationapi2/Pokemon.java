package com.uberzito.myapplicationapi2;

import java.util.List;

public class Pokemon {
    private String name;
    private int height;
    private int weight;
    private Sprites sprites;
    private List<Type> types;

    public String getName() {
        return name;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public Sprites getSprites() {
        return sprites;
    }

    public List<Type> getTypes() {
        return types;
    }

    public static class Sprites {
        private String front_default;

        public String getFrontDefault() {
            return front_default;
        }
    }

    public static class Type {
        private TypeInfo type;

        public TypeInfo getType() {
            return type;
        }
    }

    public static class TypeInfo {
        private String name;

        public String getName() {
            return name;
        }
    }
}
