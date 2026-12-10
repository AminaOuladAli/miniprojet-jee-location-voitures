package ma.est.location.util;

import org.mindrot.jbcrypt.BCrypt;

public final class MotDePasseUtil {

    private static final int COUT_HACHAGE = 12;

    private MotDePasseUtil() {
    }

    public static String hacher(String motDePasseClair) {
        return BCrypt.hashpw(motDePasseClair, BCrypt.gensalt(COUT_HACHAGE));
    }

    public static boolean verifier(String motDePasseClair, String hash) {
        return BCrypt.checkpw(motDePasseClair, hash);
    }
}