package com.example.shaderloader;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.util.Util;

import java.util.ArrayList;
import java.util.List;

public class ShaderPackScreen extends Screen {
    private final Screen parent;

    public ShaderPackScreen(Screen parent) {
        super(Text.literal("Shader Packs"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        List<String> entries = new ArrayList<>();
        entries.add(ShaderPackManager.NONE);
        entries.addAll(ShaderPackManager.list());

        int w = 220, h = 20, x = (width - w) / 2, y = 40;
        int maxRows = Math.max(1, (height - 100) / 24);
        for (int i = 0; i < Math.min(entries.size(), maxRows); i++) {
            String name = entries.get(i);
            boolean selected = name.equals(ShaderPackManager.getActive());
            Text label = Text.literal((selected ? "> " : "") + name);
            addDrawableChild(ButtonWidget.builder(label, b -> {
                ShaderPackManager.setActive(name);
                client.setScreen(new ShaderPackScreen(parent));
            }).dimensions(x, y + i * 24, w, h).build());
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Open shaderpacks folder"),
                b -> Util.getOperatingSystem().open(ShaderPackManager.getPackDir().toFile()))
                .dimensions(x, height - 52, w, h).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> close())
                .dimensions(x, height - 28, w, h).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, 15, 0xFFFFFF);
    }

    @Override
    public void close() {
        client.setScreen(parent);
    }
}
