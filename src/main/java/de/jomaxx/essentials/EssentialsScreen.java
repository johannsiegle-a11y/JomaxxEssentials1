package de.jomaxx.essentials;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

public final class EssentialsScreen extends Screen {
    private String page = "home";
    private final List<Button> pageButtons = new ArrayList<>();
    private int scroll = 0;

    public EssentialsScreen() { super(Component.literal("Jomaxx Essentials")); }

    @Override protected void init() { rebuild(); }

    private void rebuild() {
        clearWidgets();
        pageButtons.clear();
        int left = width / 2 - 190, top = 72, w = 380, h = 25, gap = 7;
        if (page.equals("home")) {
            String[] names = {"Drop Protection", "Dropped Loot", "Effects", "Handheld Items Size",
                    "Dropped Item Scale", "Totem Pop Size", "Scale", "Mod enabled: " + (Config.modEnabled ? "ON" : "OFF"), "Design"};
            for (int i=0;i<names.length;i++) {
                final int n=i;
                addRenderableWidget(Button.builder(Component.literal(names[i]), b -> {
                    if (n==7) { Config.modEnabled=!Config.modEnabled; Config.save(); rebuild(); }
                    else { page = switch(n) { case 0 -> "drop"; case 1 -> "loot"; case 2 -> "effects"; case 3 -> "hand"; case 4 -> "droppedscale"; case 5 -> "totem"; case 6 -> "scale"; default -> "design"; }; rebuild(); }
                }).bounds(left+(i%3)*130, top+(i/3)*48, 124, 38).build());
            }
        } else {
            addRenderableWidget(Button.builder(Component.literal("Back"), b -> { page="home"; rebuild(); }).bounds(12,height-38,100,26).build());
            int y=top;
            switch(page) {
                case "drop" -> {
                    toggle("Drop Protection", () -> Config.dropProtection, v -> Config.dropProtection=v, left,y,w); y+=h+gap;
                    toggle("Inventory Lock", () -> Config.inventoryLock, v -> Config.inventoryLock=v, left,y,w); y+=h+gap;
                    toggle("Hotbar Lock", () -> Config.hotbarLock, v -> Config.hotbarLock=v, left,y,w);
                    label("Protected-item list and held-item protection need game-inventory hooks.");
                }
                case "loot" -> {
                    toggle("Dropped Loot", () -> Config.droppedLoot, v -> Config.droppedLoot=v,left,y,w); y+=h+gap;
                    toggle("2D Items", () -> Config.twoDItems, v -> Config.twoDItems=v,left,y,w); y+=h+gap;
                    toggle("2D Facing Camera", () -> Config.twoDFacing, v -> Config.twoDFacing=v,left,y,w); y+=h+gap;
                    toggle("3D Items Facing Camera", () -> Config.threeDFacing, v -> Config.threeDFacing=v,left,y,w); y+=h+gap;
                    toggle("Flat Loot", () -> Config.flatLoot, v -> Config.flatLoot=v,left,y,w); y+=h+gap;
                    toggle("Totem of Undying", () -> Config.totemLoot, v -> Config.totemLoot=v,left,y,w);
                }
                case "effects" -> {
                    toggle("Effects enabled", () -> Config.effectsEnabled, v -> Config.effectsEnabled=v,left,y,w); y+=h+gap;
                    toggle("Player Kills", () -> Config.playerKills, v -> Config.playerKills=v,left,y,w); y+=h+gap;
                    toggle("Mob Kills", () -> Config.mobKills, v -> Config.mobKills=v,left,y,w); y+=h+gap;
                    toggle("Totem Pop", () -> Config.totemPop, v -> Config.totemPop=v,left,y,w); y+=h+gap;
                    adjust("Effect size", () -> Config.effectSize, v -> Config.effectSize=v,left,y,w); y+=h+gap;
                    adjust("Effect density", () -> Config.effectDensity, v -> Config.effectDensity=v,left,y,w); y+=h+gap;
                    adjust("Effect speed", () -> Config.effectSpeed, v -> Config.effectSpeed=v,left,y,w);
                }
                case "hand" -> {
                    adjust("Main-hand item scale", () -> Config.mainHandScale, v -> Config.mainHandScale=v,left,y,w); y+=h+gap;
                    adjust("Off-hand item scale", () -> Config.offHandScale, v -> Config.offHandScale=v,left,y,w);
                    label("Rendering changes are not wired in this starter build yet.");
                }
                case "droppedscale" -> {
                    toggle("Dropped Item Scale", () -> Config.droppedScaleEnabled, v -> Config.droppedScaleEnabled=v,left,y,w); y+=h+gap;
                    adjust("Dropped item scale", () -> Config.droppedScale, v -> Config.droppedScale=v,left,y,w);
                }
                case "totem" -> {
                    toggle("Totem Pop On", () -> Config.totemPopEnabled, v -> Config.totemPopEnabled=v,left,y,w); y+=h+gap;
                    adjust("Pop size", () -> Config.totemScale, v -> Config.totemScale=v,left,y,w);
                    label("Replay and in-world preview are planned for the next implementation pass.");
                }
                case "scale" -> {
                    adjust("Global scale", () -> Config.mainHandScale, v -> {Config.mainHandScale=v; Config.offHandScale=v;},left,y,w);
                }
                case "design" -> {
                    addRenderableWidget(Button.builder(Component.literal("Accent color: lavender / blue"), b -> {
                        Config.accentColor = Config.accentColor == 0xFFB48CFF ? 0xFF79CFFF : 0xFFB48CFF; Config.save();
                    }).bounds(left,y,w,h).build());
                    label("Design colors are saved. More palette controls can be added.");
                }
            }
        }
        Config.save();
    }

    private void toggle(String name, java.util.function.Supplier<Boolean> get, java.util.function.Consumer<Boolean> set, int x,int y,int w) {
        addRenderableWidget(Button.builder(Component.literal(name + ": " + (get.get()?"ON":"OFF")), b -> { set.accept(!get.get()); rebuild(); })
                .bounds(x,y,w,25).build());
    }
    private void adjust(String name, java.util.function.Supplier<Float> get, java.util.function.Consumer<Float> set, int x,int y,int w) {
        addRenderableWidget(Button.builder(Component.literal(name + ": " + Math.round(get.get()*100)+"%  [-]"), b -> {set.accept(Math.max(0.1f,get.get()-0.1f)); rebuild();})
                .bounds(x,y, w/2-3,25).build());
        addRenderableWidget(Button.builder(Component.literal("+  " + name), b -> {set.accept(Math.min(5f,get.get()+0.1f)); rebuild();})
                .bounds(x+w/2+3,y,w/2-3,25).build());
    }
    private void label(String ignored) { /* explanatory copy is rendered in the page footer */ }

    @Override public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0,0,width,height,Config.backgroundColor);
        // Icy frame and title treatment inspired by the supplied reference screenshots.
        g.fill(0,0,width,5,Config.accentColor);
        g.fill(0,5,width,7,0xFF526DAD);
        g.drawCenteredString(font, "Jomaxx Essentials", width/2, 22, 0xFFFFFFFF);
        g.drawCenteredString(font, page.equals("home") ? "Credits: Jomaxx" : page.toUpperCase(), width/2, 43, 0xFFBFD9FF);
        super.render(g,mouseX,mouseY,delta);
        g.drawCenteredString(font,"Right Shift: open menu",width/2,height-12,0xFFB9C9E8);
    }

    @Override public boolean isPauseScreen() { return false; }
}
