package com.pluralsight;

import java.util.Scanner;

import static jdk.internal.org.jline.utils.AttributedStringBuilder.append;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder costumerList = new StringBuilder;
        System.out.println("Full name: ");
        String fullName = scanner.nextLine();
        costumerList.append(fullName).append("\n");
    }
}
}
