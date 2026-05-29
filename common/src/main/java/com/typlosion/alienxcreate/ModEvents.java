package com.typlosion.alienxcreate;

import java.util.Set;

public class ModEvents {
    public static final String AlienTransformedTag = "AlienEvo.Transformation";
    public static final String FourArmsTag = "Tetramand";
    public static final String HumungousaurTag = "Vaxasaurian";
    public static final String SwampfireTag = "afomni.vineprot";
    public static final String HeatBlastTag = "Pyronite";
    public static final String[] HeatAlien = {HeatBlastTag, SwampfireTag};
    public static final String[] StrongAlien = {FourArmsTag, HumungousaurTag};

    public static boolean setContainsArray(Set<String> set, String[] strArray) {
        for (String key : strArray) {
            if (set.contains(key)) return true;
        }
        return false;
    }
}
