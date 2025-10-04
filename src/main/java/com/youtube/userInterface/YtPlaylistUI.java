package com.youtube.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class YtPlaylistUI {
    public static final Target BTN_GUARDAR_PLAYLIST = Target.the("boton para guardar la lista de reproduccion").locatedBy("//ytd-toggle-button-renderer[@class='style-scope ytd-menu-renderer style-text size-default']/a");

}
