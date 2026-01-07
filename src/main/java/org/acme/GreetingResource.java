package org.acme;

import io.quarkus.security.PermissionsAllowed;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path( "/hello" )
@PermissionsAllowed( { "x:y", "x_y" } )
public class GreetingResource
{
    
    @GET
    @Produces( MediaType.TEXT_PLAIN )
    public String hello()
    {
        return "Hello from Quarkus REST";
    }
}
