package org.acme;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;

import java.util.List;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.keycloak.client.KeycloakTestClient;

@QuarkusTest
class GreetingResourceTest
{
    KeycloakTestClient keycloakClient = new KeycloakTestClient();
    
    private String fetchAccessToken( String scope )
    {
        return keycloakClient.getAccessToken( "alice", "alice", "quarkus-app", "secret", List.of( scope ) );
    }
    
    @Test
    void scopeWithColon()
    {
        given()
                .auth().oauth2( fetchAccessToken( "x:y" ) )
                .when().get( "/hello" )
                .then()
                .statusCode( 200 )
                .body( is( "Hello from Quarkus REST" ) );
    }
    
    @Test
    void scopeWithUnderscore()
    {
        given()
                .auth().oauth2( fetchAccessToken( "x_y" ) )
                .when().get( "/hello" )
                .then()
                .statusCode( 200 )
                .body( is( "Hello from Quarkus REST" ) );
    }
}