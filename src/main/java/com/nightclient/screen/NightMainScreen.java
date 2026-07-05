package com.nightclient.screen;

import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;

public class NightMainScreen extends TitleScreen {
    private static final String[] SPLASH_MESSAGES = {
        "§eGaming is life!",
        "§eFrame drops? More like frame flops!",
        "§eWhy did the creeper cross the road?",
        "§eYou miss 100% of the shots you don't take.",
        "§eNot just a game, it's a lifestyle!",
        "§eDarkness prevails!",
        "§eGet good or go home!",
        "§eNo mercy mode activated!",
        "§eRender distance? I need infinity!",
        "§eWhere we're going, we don't need roads!",
        "§eOne does not simply walk away from Minecraft!",
        "§eI see dead mobs.",
        "§eWe are many, they are few.",
        "§eCraft like a boss!",
        "§eNight falls on the weak!",
        "§eIn space, no one can hear you scream.",
        "§eThe cake is not a lie.",
        "§eJust one more block!",
        "§eMinecraft: Where architects become generals.",
        "§eThe night is dark and full of mobs.",
        "§eYou have been tamed.",
        "§eDefeat... not an option!",
        "§ePut on your big boy pants!",
        "§eEat my dust!",
        "§eThis is not a drill.",
        "§eAll your blocks are belong to us.",
        "§eForever in our hearts.",
        "§eI'm not crying, YOU'RE crying!",
        "§eEpic fail incoming!",
        "§eLet it rain!",
        "§eStay dark, stay cool.",
        "§eNo pain, no gain!",
        "§eTrust the process.",
        "§eKill them with kindness.",
        "§eBreak it down!",
        "§eThe night is young!"
    };

    @Override
    public void render(MatrixStack matrices, int mouseX, int mouseY, float delta) {
        // Dark themed main screen rendering
        super.render(matrices, mouseX, mouseY, delta);
    }
}
