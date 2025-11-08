package ma.emsi.cheradi.tp3cheradi.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import ma.emsi.cheradi.tp3cheradi.llm.LlmClient;

@Path("/guide")
public class GuideTouristiqueResource {

    @Inject
    private LlmClient llmClient;

    public GuideTouristiqueResource() {} // no-arg

    @GET
    @Path("lieu/{ville_ou_pays}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response villeOuPays(@PathParam("ville_ou_pays") String lieu) {
        String answerJson = llmClient.envoyerRequete(lieu); // JSON texte retourné par Gemini
        return Response.ok(answerJson).build();
    }
}
