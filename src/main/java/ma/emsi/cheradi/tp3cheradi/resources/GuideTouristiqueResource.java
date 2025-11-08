package ma.emsi.cheradi.tp3cheradi.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.cheradi.tp3cheradi.llm.LlmClient;

@Path("/guide")
public class GuideTouristiqueResource {

    private final LlmClient llmClient = new LlmClient(); // simple pour le TP

    @GET
    @Path("lieu/{ville_ou_pays}/{nb}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response lieuAvecNb(
            @PathParam("ville_ou_pays") String lieu,
            @PathParam("nb") int nb) {

        String json = llmClient.envoyerRequete(lieu, nb);
        return Response.ok(json).build();
    }
}