package catoritech.services.login.presentation;

import catoritech.services.login.data.LoginRequest;
import catoritech.services.login.service.LoginService;
import jakarta.inject.Inject;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/login")
public class LoginController {

    @Inject
    LoginService loginService;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response login(LoginRequest request) {
        boolean authenticated = loginService.authenticateUser(request);

        if (authenticated) {
            // Trigger Kafka event for login and return success response
            loginService.triggerLoginEvent(request.playerId);
            return Response.ok().entity("Login successful").build();
        } else {
            // Return an unauthorized response
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Invalid credentials").build();
        }
    }
}
