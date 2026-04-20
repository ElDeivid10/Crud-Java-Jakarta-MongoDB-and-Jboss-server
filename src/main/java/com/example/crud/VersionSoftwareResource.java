package com.example.crud;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/versiones")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VersionSoftwareResource {

    @Inject
    private VersionSoftwareRepository repository;

    @GET
    public List<VersionSoftware> getAll() {
        return repository.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") String id) {
        VersionSoftware version = repository.findById(id);
        if (version == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(version).build();
    }

    @POST
    public Response create(VersionSoftware version) {
        repository.create(version);
        return Response.status(Response.Status.CREATED).build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") String id, VersionSoftware version) {
        // Aseguramos que el objeto tenga el ID correcto antes de actualizar
        version.setId(new org.bson.types.ObjectId(id));
        repository.update(id, version);
        return Response.ok().build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") String id) {
        repository.delete(id);
        return Response.noContent().build();
    }

}
