package com.gemelosgravedad.recursos;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public final class LocalizadorRecursos {

    private static final String PREFIJO_CLASSPATH = "/";
    private static final String CARPETA_RECURSOS = "resources/";

    private LocalizadorRecursos() {
    }

    public static URL localizar(String ruta) {
        URL url = LocalizadorRecursos.class.getResource(PREFIJO_CLASSPATH + ruta);
        if (url == null) {
            url = LocalizadorRecursos.class.getResource(
                    PREFIJO_CLASSPATH + CARPETA_RECURSOS + ruta);
        }
        if (url != null) {
            return url;
        }
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            archivo = new File(CARPETA_RECURSOS + ruta);
        }
        if (!archivo.exists()) {
            return null;
        }
        try {
            return archivo.toURI().toURL();
        } catch (MalformedURLException e) {
            return null;
        }
    }
}
