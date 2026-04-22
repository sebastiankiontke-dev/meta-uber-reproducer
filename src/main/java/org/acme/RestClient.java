package org.acme;

import io.smallrye.mutiny.Uni;
import jakarta.json.JsonObject;
import jakarta.ws.rs.*;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient
public interface RestClient {

	@GET
	@Path("/simple/example/{example-id}")
	Uni<String> timeSeriesIdsByMeteringPoint(@PathParam("meteringpoint-id") String meteringPointId);

}
