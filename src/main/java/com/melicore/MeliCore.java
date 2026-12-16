package com.melicore;

import net.minecraftforge.fml.common.Mod;

/** Mod base. MeliUtils depende de este mod y no funciona sin el. */
@Mod("melicore")
public class MeliCore {
    /** MeliUtils llama a esto para comprobar que MeliCore esta cargado. */
    public static boolean isLoaded() { return true; }
}
