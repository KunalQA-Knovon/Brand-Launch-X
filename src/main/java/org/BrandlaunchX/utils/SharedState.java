package org.BrandlaunchX.utils;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class SharedState {
    @Setter
    @Getter
    private static Map<String, Integer> tid = new HashMap<>();


    @Getter
    @Setter
    private static List<String> list = new ArrayList<>();

}
