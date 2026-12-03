package ma.est.location.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class Configuration {

    private static final String FICHIER_BASE_DE_DONNEES = "db.properties";

    private Configuration() {
    }

    public static Properties chargerBaseDeDonnees() {
        try (InputStream flux = Configuration.class.getClassLoader()
                .getResourceAsStream(FICHIER_BASE_DE_DONNEES)) {
            if (flux == null) {
                throw new IllegalStateException("Fichier " + FICHIER_BASE_DE_DONNEES
                        + " introuvable : copiez db.properties.example en db.properties");
            }
            Properties proprietes = new Properties();
            proprietes.load(flux);
            return proprietes;
        } catch (IOException e) {
            throw new IllegalStateException("Lecture de " + FICHIER_BASE_DE_DONNEES + " impossible", e);
        }
    }
}