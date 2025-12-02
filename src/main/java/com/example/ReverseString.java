package com.example;

public class ReverseString {

    public static void reverse(String text) {
        StringBuilder sb = new StringBuilder(text);
        System.out.println("Reverse = " + sb.reverse());
    }
}

