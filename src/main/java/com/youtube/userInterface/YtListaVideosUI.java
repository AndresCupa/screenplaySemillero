package com.youtube.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class YtListaVideosUI {
    public static final Target BTN_VID1 = Target.the("boton para dar click al video").locatedBy("//a[@id='video-title']");
    public static final Target BTN_PLAYLIST_COMPLETA = Target.the("boton para ver la lista de reproduccion").locatedBy("(//yt-formatted-string[@id='view-more']/a)[2]");
}