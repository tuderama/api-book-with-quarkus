package org.acme.resource;

import java.util.Arrays;
import java.util.HashSet;

import org.acme.dto.UserData;
import org.acme.entity.User;
import org.acme.repository.UserRepository;

import io.smallrye.jwt.build.Jwt;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/auth")
public class AuthResource {
    @Inject
    UserRepository userRepository;

    @POST
    @Path("login")
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(@Valid UserData userData) {
        String username = userData.getUsername();
        String password = userData.getPassword();

        User user = userRepository.findByUsername(username);
        if (user != null && password.equals(user.getPassword())) {
            String token = Jwt.issuer("tude-rama")
                    .subject(user.getUsername())
                    .groups(new HashSet<>(Arrays.asList("User", "Admin")))
                    .expiresAt(System.currentTimeMillis() + 3600)
                    .sign();
            return Response.ok(token).build();
        }
        return Response.status(Response.Status.UNAUTHORIZED).entity("Username atau Password salah").build();
    }
}
