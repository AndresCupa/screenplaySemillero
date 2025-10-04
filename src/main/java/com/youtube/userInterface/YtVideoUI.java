package com.youtube.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class YtVideoUI {
    public static final Target BTN_SETTINGS = Target.the("boton de acceso a configuraciones").locatedBy("//button[@class='ytp-button ytp-settings-button']");
    public static final Target BTN_CALIDAD = Target.the("boton para cambiar la calidad de reproduccion").locatedBy("//div[@class='ytp-menuitem'][4]");
    public static final Target LBL_VID1 = Target.the("Titulo de video para validacion").locatedBy("//h1[@class='title style-scope ytd-video-primary-info-renderer']");
    public static final Target BTN_LIKE = Target.the("Boton like").locatedBy("(//ytd-toggle-button-renderer[@class='style-scope ytd-menu-renderer force-icon-button style-text']/a)[1]");
    public static final Target BTN_SUBSCRIBE = Target.the("Boton suscribirse").locatedBy("//ytd-button-renderer[@class='style-scope ytd-video-secondary-info-renderer style-destructive size-default']/a");
}