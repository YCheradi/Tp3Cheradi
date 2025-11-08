package ma.emsi.cheradi.tp3cheradi;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;

import jakarta.ws.rs.PathParam;

import jakarta.ws.rs.core.Response;

    @Path("/hello-world")
    public class HelloResource {
        @GET
        @Produces("text/plain")
        public Response hello() {
            return Response.ok("Hello, World!").build();
        }

        @GET
        @Path("personne/{nom}")
        @Produces("text/plain")
        public Response helloPersonne(@PathParam("nom") String nom) {
            return Response.ok("Hello, " + nom).build();
        }

    }