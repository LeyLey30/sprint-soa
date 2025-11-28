package br.com.saude.soap;

import br.com.saude.model.User;
import br.com.saude.service.UserService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.Optional;

@Endpoint
public class UserEndpoint {

    private final UserService userService;
    public UserEndpoint(UserService userService) { this.userService = userService; }

    private static final String NAMESPACE = "http://saude.com/ws/users";

    @PayloadRoot(namespace = NAMESPACE, localPart = "getUserRequest")
    @ResponsePayload
    public Object getUser(@RequestPayload GetUserRequest request) {
        Optional<User> u = userService.findById(request.getId());
        GetUserResponse resp = new GetUserResponse();
        if (u.isPresent()) {
            resp.setId(u.get().getId());
            resp.setName(u.get().getName());
            resp.setEmail(u.get().getEmail());
        } else {
            resp.setId(0L);
            resp.setName("");
            resp.setEmail("");
        }
        return resp;
    }
}
