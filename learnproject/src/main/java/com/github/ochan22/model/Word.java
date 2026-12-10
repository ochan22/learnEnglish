package com.github.ochan22.model;

public record Word(String english, String japanese) {
    private static final String[] headers = { "english", "japanese" };

    public static String[] getHeaders() {
        return headers;
    }

    public String[] toRow() {
        return new String[] { english, japanese };
    }
}
