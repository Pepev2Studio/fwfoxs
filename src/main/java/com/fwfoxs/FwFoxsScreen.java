package com.fwfoxs;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class FwFoxsScreen extends Screen {
    public FwFoxsScreen() {
        super(Text.literal("FwFoxs"));
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(nauqLabel(), button -> {
                    FwFoxsClient.nauqMid = !FwFoxsClient.nauqMid;
                    button.setMessage(nauqLabel());
                })
                .dimensions(width / 2 - 100, height / 2 - 10, 200, 20)
                .build());
    }

    private static Text nauqLabel() {
        return Text.literal("NauqMid: " + (FwFoxsClient.nauqMid ? "AÇIK" : "KAPALI"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 40, 0xFFFFFF);
    }
}
