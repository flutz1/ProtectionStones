package dev.espi.protectionstones.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;

public class MiniMessageUtil {

    private final MiniMessage mm = MiniMessage.miniMessage();

    private Component test(){
       Component parsed = mm.deserialize("");
       return parsed;
    }
}
