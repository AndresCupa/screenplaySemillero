package com.youtube.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class YtHomeUI {
    public static final Target TXT_BARRA_BUSCAR = Target.the("barra de busqueda del home").locatedBy("//input[@id='search']");
    public static final Target BTN_BUSCAR = Target.the("Lupa de busqueda").locatedBy("//button[@id='search-icon-legacy']");
    public static final Target BTN_ACCEDER = Target.the("Boton de login en el home").locatedBy("//a[@href='https://accounts.google.com/ServiceLogin?service=youtube&uilel=3&passive=true&continue=https%3A%2F%2Fwww.youtube.com%2Fsignin%3Faction_handle_signin%3Dtrue%26app%3Ddesktop%26hl%3Des-419%26next%3Dhttps%253A%252F%252Fwww.youtube.com%252F&hl=es-419&ec=65620']");
    public static final Target BTN_VIDEO_RANDOM = Target.the("Video aleatorio del home").locatedBy("//a[@id='video-title-link']");
}
