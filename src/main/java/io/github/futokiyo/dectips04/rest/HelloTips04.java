/*
 */
package io.github.futokiyo.dectips04.rest;




import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.github.futokiyo.dectips04.util.TimerUtils;



/**
 * 
 *
 */

@Path("/")
@ApplicationScoped
public class HelloTips04 {

    private static Logger logger = LoggerFactory.getLogger(HelloTips04.class);



    @GET
    @Path("/started1st")
    @Produces(MediaType.TEXT_HTML)
    public String started1st() {

        StringBuilder returningSb = new StringBuilder("<html><body>")
        .append("HelloTipsDec04 ")
        .append("isSetTimeoutExample ? -> " + TimerUtils.isSetTimeoutExample() )
        .append(" isFirstExecutionStarted ? -> " + TimerUtils.isFirstExecutionStarted());

        returningSb.append("</body></html>");

        return returningSb.toString();
    }

    @GET
    @Path("/mns")
    @Produces(MediaType.TEXT_HTML)
    public String makeNoSense() {

        StringBuilder returningSb = new StringBuilder("<html><body>")
        .append("HelloTipsDec04 ")
        .append("makeNoSense  -> " + TimerUtils.makeNoSense() );

        returningSb.append("</body></html>");

        return returningSb.toString();
    }



}
