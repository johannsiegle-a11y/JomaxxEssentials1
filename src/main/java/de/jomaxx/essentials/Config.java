package de.jomaxx.essentials;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;

public final class Config {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("jomaxx-essentials.json");

    public static boolean modEnabled = true;
    public static boolean dropProtection = true;
    public static boolean inventoryLock = false;
    public static boolean hotbarLock = false;
    public static boolean droppedLoot = true;
    public static boolean twoDItems = false;
    public static boolean twoDFacing = true;
    public static boolean threeDFacing = false;
    public static boolean flatLoot = false;
    public static boolean totemLoot = true;
    public static boolean effectsEnabled = true;
    public static boolean playerKills = true;
    public static boolean mobKills = true;
    public static boolean totemPop = true;
    public static boolean totemPopEnabled = true;
    public static boolean droppedScaleEnabled = true;
    public static float droppedScale = 1.0f;
    public static float mainHandScale = 1.0f;
    public static float offHandScale = 1.0f;
    public static float totemScale = 0.35f;
    public static float effectSize = 2.0f;
    public static float effectDensity = 2.0f;
    public static float effectSpeed = 1.0f;
    public static int accentColor = 0xFFB48CFF;
    public static int backgroundColor = 0xCC11152D;

    private Config() {}
    public static void save() {
        try { Files.createDirectories(FILE.getParent()); Files.writeString(FILE, GSON.toJson(new Snapshot())); }
        catch (Exception e) { System.err.println("[Jomaxx Essentials] Could not save config: " + e.getMessage()); }
    }
    public static void load() {
        try {
            if (!Files.exists(FILE)) return;
            Snapshot s = GSON.fromJson(Files.readString(FILE), Snapshot.class);
            if (s == null) return;
            modEnabled=s.modEnabled; dropProtection=s.dropProtection; inventoryLock=s.inventoryLock;
            hotbarLock=s.hotbarLock; droppedLoot=s.droppedLoot; twoDItems=s.twoDItems;
            twoDFacing=s.twoDFacing; threeDFacing=s.threeDFacing; flatLoot=s.flatLoot;
            totemLoot=s.totemLoot; effectsEnabled=s.effectsEnabled; playerKills=s.playerKills;
            mobKills=s.mobKills; totemPop=s.totemPop; totemPopEnabled=s.totemPopEnabled;
            droppedScaleEnabled=s.droppedScaleEnabled; droppedScale=s.droppedScale;
            mainHandScale=s.mainHandScale; offHandScale=s.offHandScale; totemScale=s.totemScale;
            effectSize=s.effectSize; effectDensity=s.effectDensity; effectSpeed=s.effectSpeed;
            accentColor=s.accentColor; backgroundColor=s.backgroundColor;
        } catch (Exception e) { System.err.println("[Jomaxx Essentials] Could not load config: " + e.getMessage()); }
    }
    private static final class Snapshot {
        boolean modEnabled=Config.modEnabled, dropProtection=Config.dropProtection, inventoryLock=Config.inventoryLock,
            hotbarLock=Config.hotbarLock, droppedLoot=Config.droppedLoot, twoDItems=Config.twoDItems,
            twoDFacing=Config.twoDFacing, threeDFacing=Config.threeDFacing, flatLoot=Config.flatLoot,
            totemLoot=Config.totemLoot, effectsEnabled=Config.effectsEnabled, playerKills=Config.playerKills,
            mobKills=Config.mobKills, totemPop=Config.totemPop, totemPopEnabled=Config.totemPopEnabled,
            droppedScaleEnabled=Config.droppedScaleEnabled;
        float droppedScale=Config.droppedScale, mainHandScale=Config.mainHandScale, offHandScale=Config.offHandScale,
            totemScale=Config.totemScale, effectSize=Config.effectSize, effectDensity=Config.effectDensity, effectSpeed=Config.effectSpeed;
        int accentColor=Config.accentColor, backgroundColor=Config.backgroundColor;
    }
}
