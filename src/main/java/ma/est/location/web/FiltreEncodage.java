package ma.est.location.web;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import java.io.IOException;

@WebFilter("/*")
public class FiltreEncodage implements Filter {

    private static final String ENCODAGE = "UTF-8";

    @Override
    public void doFilter(ServletRequest requete, ServletResponse reponse, FilterChain chaine)
            throws IOException, ServletException {
        requete.setCharacterEncoding(ENCODAGE);
        reponse.setCharacterEncoding(ENCODAGE);
        chaine.doFilter(requete, reponse);
    }
}