package ma.emsi.cheradi.tp3cheradi;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/api")   // <-- préfixe REST
public class RestConfig extends Application { }
