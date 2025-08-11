package org.acme.resource;

import org.acme.entity.Buku;
import org.acme.service.PerpustakaanService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("api/buku/")
public class PerpustakaanResource {
    @Inject
    PerpustakaanService perpustakaanService;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ "User", "Admin" })
    public Response getAll() {
        return Response.ok(perpustakaanService.getAllBuku()).build();
    }

    @GET
    @Path("id")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ "User", "Admin" })
    public Response getBukuById(@PathParam("id") Long id) {
        return Response.ok(perpustakaanService.getBukuById(id)).build();
    }

    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed({ "User", "Admin" })
    public Response createBuku(@Valid Buku newBuku) {
        Buku book = perpustakaanService.createBuku(newBuku);
        return Response.status(Response.Status.CREATED).entity(book).build();
    }

    @PUT
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    @RolesAllowed({ "User", "Admin" })
    public Response updateBuku(@PathParam("id") Long id, @Valid Buku updateBuku) {
        Buku book = perpustakaanService.updateBuku(id, updateBuku);
        return Response.ok(book).build();
    }

    @DELETE
    @Path("{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @RolesAllowed({ "User", "Admin" })
    public Response deleteBuku(@PathParam("id") Long id) {
        perpustakaanService.deleteBuku(id);
        return Response.ok().build();
    }
}
