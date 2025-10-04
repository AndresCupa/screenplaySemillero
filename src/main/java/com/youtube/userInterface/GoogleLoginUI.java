package com.youtube.userInterface;

import net.serenitybdd.screenplay.targets.Target;

public class GoogleLoginUI {
    public static final Target TXT_BARRA_CORREO = Target.the("caja de texto correo").locatedBy("//input[@id='identifierId']");
    public static final Target TXT_BARRA_PASSWORD = Target.the("caja de texto contrasenia").locatedBy("//input[@autocomplete='current-password']");

}