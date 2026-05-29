package com.typlosion.alienxcreate;

public class AlienXCreateCommon {
    public static void init() {
        // Initialisation commune non liée aux registres.
        // L'enregistrement des blocs/items/onglets est fait par chaque loader
        // (Forge via RegisterEvent, Fabric via Registry.register) car les
        // registres vanilla sont verrouillés sur Forge pendant le chargement.
        ModRegistry.touch();
    }
}
