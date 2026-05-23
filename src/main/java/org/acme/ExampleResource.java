package org.acme;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.apache.camel.ProducerTemplate;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;
import org.jboss.resteasy.reactive.RestResponse;


@Path("/api/v1")
@Produces(MediaType.APPLICATION_JSON)
public class ExampleResource {

    @Inject
    MyConfig config;

    @Inject
    ProducerTemplate producerTemplate;

    /*
    @ConfigProperty(name="vault.token", defaultValue = "nimic")
    String token;

    @ConfigProperty(name="vault.url")
    String url;
    */

    public ExampleResource(){};


    @GET
    @Path("route/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public int callRoute(@PathParam("id") int id){

        Integer result = producerTemplate.requestBody(
                "direct:increment",
                id,
                Integer.class
        );

        return result;
    }

    @GET
    @Path("/movie")
    @Produces(MediaType.TEXT_PLAIN)
    public String getMovie(){
        String ret=producerTemplate.requestBody(
                "direct:movie",
                10,
                String.class
        );
        return  ret;
    }

    @POST
    @Path("route/inbound")
    @Consumes(MediaType.APPLICATION_JSON)

    public Response callRouteReturn(RequestModel requestModel){

        MyEchange<RequestModel> exc = new MyEchange<>();
        exc.setBody(requestModel);
        exc.setUrl("https://imdb.iamidiotareyoutoo.com/search?q=Spiderman");
        //exc.setUrl("http://localhost:8080/api/v1/route/outbound");
        exc.setMessage( " rest endpoint inbound");
        var result = producerTemplate.requestBody(
                "direct:routeme",
                exc,
                Object.class
        );

        return Response.ok(result).build();
    }
    @POST
    @Path("route/outbound")
    @Produces(MediaType.APPLICATION_JSON)
    public MyEchange<RequestModel>  callRouteReturn(MyEchange<RequestModel>  req){


        req.setMessage(req.getMessage()+" rest endpoint outbound");

        return req;
    }
    @GET
    @Path("route/outbound")
    @Produces(MediaType.TEXT_PLAIN)
    public String callRouteReturnGet( ){
        //req.setMessage( req.getMessage()+" rest endpoint outbound ");
         //  return Response.ok(req).build();
        return "gggggggggg";
    }
    @PUT
    @Path("/transform/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public RestResponse<ResponseModel> transform( RequestModel request, @PathParam("id") Long id,
                                                  @QueryParam("marca") String marca)   {

        return  RestResponse.ok( new ResponseModel());
    }
    @PUT
    @Path("/config")

    public RestResponse<MyConfig> getConfig( )   {

        return  RestResponse.ok( config);
    }


}
