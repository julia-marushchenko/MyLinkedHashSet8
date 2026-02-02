/**
 *  Java program to clone collection from LinkedHashSet.
 */

package com.mycollections;

import java.util.HashSet;
import java.util.LinkedHashSet;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty LinkedHashSet.
        LinkedHashSet<Float> mySet = new LinkedHashSet<>();

        // Adding elements to mySet.
        mySet.add(77f);
        mySet.add(11.7f);
        mySet.add(44.8f);
        mySet.add(95.1f);
        mySet.add(54.8f);

        // Creating another collection.
        HashSet<Float> mySet1 = new HashSet<>();

        // Cloning elements of mySet to mySet1.
        mySet1 = (HashSet<Float>) mySet.clone();

        // Printing elements of mySet using iterator.
        System.out.print(mySet1); // Output: [77.0, 11.7, 44.8, 95.1, 54.8]

    }
}