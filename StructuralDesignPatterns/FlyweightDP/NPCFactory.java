package StructuralDesignPatterns.FlyweightDP;

import java.util.HashMap;
import java.util.Map;

public class NPCFactory {
    private static Map<String, NPCType> cache = new HashMap<>();

    public static NPCType getNPC(String name) {
        if(cache.containsKey(name)) {
            return cache.get(name);
        } else {
            if(name.equals("Vansh")) {
                cache.put(name, new Male(name, 21));
            } else {
                cache.put(name, new Female(name, 22));
            }
            return cache.get(name);
        }
    }


}
