package com.example.communityissuereporting;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

//This class stores the main classes and branches.
public class CategoryData {
    public static HashMap<String, List<String>> categories = new HashMap<>();


    static {
        categories.put("Water", Arrays.asList("Water leak", "Broken pipe", "Low water pressure", "Other"));
        categories.put("Road", Arrays.asList("Pothole", "Road crack", "Broken sidewalk", "Other"));
        categories.put("Electricity", Arrays.asList("Power outage", "Flickering lights", "Broken streetlight", "Other"));
        categories.put("Trash", Arrays.asList("Overflowing bin", "Illegal dumping", "Other"));
    }
}

