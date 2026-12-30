package com.hollowsmp.hollowvisuals.gui;

import com.hollowsmp.hollowvisuals.config.HollowConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public class HollowConfigScreen extends Screen {
    private enum Page { HOME, SKY, KILLS, HITS, MOVEMENT, SETTINGS }
    private final Screen parent;
    private Page page = Page.HOME;
    private final List<ButtonWidget> navButtons = new ArrayList<>();
    private final List<net.minecraft.client.gui.widget.ClickableWidget> controls = new ArrayList<>();

    public HollowConfigScreen(Screen parent) {
        super(Text.literal("HollowVisuals"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        navButtons.clear();
        controls.clear();
        int left = Math.max(12, width / 2 - 205);
        int top = Math.max(12, height / 2 - 125);
        String[] labels = {"Главная", "Небо", "Убийства", "Удары", "Движение", "Настройки"};
        Page[] pages = Page.values();
        for (int i = 0; i < labels.length; i++) {
            final Page target = pages[i];
            ButtonWidget button = ButtonWidget.builder(Text.literal(labels[i]), b -> {
                page = target;
                clearAndInit();
            }).dimensions(left + 12, top + 54 + i * 29, 112, 24).build();
            navButtons.add(button);
            addDrawableChild(button);
        }
        buildPage(left, top);
    }

    private void buildPage(int left, int top) {
        HollowConfig c = HollowConfig.get();
        int x = left + 145;
        int y = top + 58;
        switch (page) {
            case HOME -> {
                addToggle("Skyboxes", c.skyboxEnabled, v -> c.skyboxEnabled = v, x, y);
                addToggle("Kill Effects", c.killEffectsEnabled, v -> c.killEffectsEnabled = v, x, y + 34);
                addToggle("Hit Effects", c.hitEffectsEnabled, v -> c.hitEffectsEnabled = v, x, y + 68);
                addToggle("Landing Wave", c.landingWaveEnabled, v -> c.landingWaveEnabled = v, x, y + 102);
            }
            case SKY -> addInfo("Skybox settings are coming next.", x, y);
            case KILLS -> addInfo("Kill effect settings are coming next.", x, y);
            case HITS -> addInfo("Hit effect settings are coming next.", x, y);
            case MOVEMENT -> {
                addToggle("Landing Wave", c.landingWaveEnabled, v -> c.landingWaveEnabled = v, x, y);
                addSlider("Wave size", c.waveSize, 0.2f, 3.0f, v -> c.waveSize = v, x, y + 38);
                addSlider("Wave opacity", c.waveOpacity, 0.1f, 1.0f, v -> c.waveOpacity = v, x, y + 82);
                addSlider("Wave duration", c.waveDuration, 0.2f, 3.0f, v -> c.waveDuration = v, x, y + 126);
            }
            case SETTINGS -> {
                addInfo("Menu key: Right Shift (rebind in Controls).", x, y);
                addInfo("Settings save automatically.", x, y + 28);
            }
        }
    }

    private void addToggle(String label, boolean value, java.util.function.Consumer<Boolean> setter, int x, int y) {
        ButtonWidget b = ButtonWidget.builder(Text.literal(label + ": " + (value ? "ON" : "OFF")), button -> {
            boolean next = !setterValue(label);
            setter.accept(next);
            button.setMessage(Text.literal(label + ": " + (next ? "ON" : "OFF")));
            HollowConfig.save();
        }).dimensions(x, y, 190, 25).build();
        addDrawableChild(b);
        controls.add(b);
    }

    private boolean setterValue(String label) {
        HollowConfig c = HollowConfig.get();
        return switch (label) {
            case "Skyboxes" -> c.skyboxEnabled;
            case "Kill Effects" -> c.killEffectsEnabled;
            case "Hit Effects" -> c.hitEffectsEnabled;
            default -> c.landingWaveEnabled;
        };
    }

    private void addSlider(String label, float value, float min, float max, java.util.function.Consumer<Float> setter, int x, int y) {
        SliderWidget slider = new SliderWidget(x, y, 190, 20, Text.literal(label + ": " + String.format("%.1f", value)), (value - min) / (max - min)) {
            @Override
            protected void updateMessage() {
                setMessage(Text.literal(label + ": " + String.format("%.1f", min + value * (max - min))));
            }
            @Override
            protected void applyValue() {
                setter.accept((float) (min + value * (max - min)));
                HollowConfig.save();
            }
        };
        addDrawableChild(slider);
        controls.add(slider);
    }

    private void addInfo(String message, int x, int y) {
        addDrawableChild(ButtonWidget.builder(Text.literal(message), b -> {}).dimensions(x, y, 220, 24).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        int left = Math.max(12, width / 2 - 205);
        int top = Math.max(12, height / 2 - 125);
        int panelW = 410;
        int panelH = 250;
        context.fill(left, top, left + panelW, top + panelH, 0xF20D0D10);
        context.fill(left, top, left + panelW, top + 3, 0xFFE02D3D);
        context.fill(left + 132, top + 42, left + 134, top + panelH - 12, 0xFF54202A);
        context.drawText(textRenderer, "HOLLOW", left + 14, top + 12, 0xFFFF4655, false);
        context.drawText(textRenderer, "VISUALS  /  " + page.name(), left + 145, top + 25, 0xFFFFFFFF, false);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public void close() {
        HollowConfig.save();
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
