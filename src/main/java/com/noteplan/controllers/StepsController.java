package com.noteplan.controllers;

import com.noteplan.domain.Steps;
import com.noteplan.services.StepsService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;

@Path("/steps")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StepsController {

    @Inject
    StepsService stepsService;

    @POST
    public Response createStep(Steps step) {
        try {
            Steps createdStep = stepsService.createStep(step);
            return Response.status(Response.Status.CREATED).entity(createdStep).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getStepById(@PathParam("id") UUID id) {
        try {
            Steps step = stepsService.getStepById(id);
            return Response.ok(step).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @GET
    public Response getAllSteps() {
        List<Steps> steps = stepsService.getAllSteps();
        return Response.ok(steps).build();
    }

    @GET
    @Path("/actions/{actionsId}")
    public Response getStepsByActionsId(@PathParam("actionsId") UUID actionsId) {
        List<Steps> steps = stepsService.getStepsByActionsId(actionsId);
        return Response.ok(steps).build();
    }

    @GET
    @Path("/completed/{completed}")
    public Response getStepsByCompleted(@PathParam("completed") boolean completed) {
        List<Steps> steps = stepsService.getStepsByCompleted(completed);
        return Response.ok(steps).build();
    }

    @GET
    @Path("/actions/{actionsId}/completed/{completed}")
    public Response getStepsByActionsIdAndCompleted(@PathParam("actionsId") UUID actionsId, @PathParam("completed") boolean completed) {
        List<Steps> steps = stepsService.getStepsByActionsIdAndCompleted(actionsId, completed);
        return Response.ok(steps).build();
    }

    @GET
    @Path("/overdue")
    public Response getOverdueSteps() {
        List<Steps> steps = stepsService.getOverdueSteps();
        return Response.ok(steps).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateStep(@PathParam("id") UUID id, Steps step) {
        try {
            Steps updatedStep = stepsService.updateStep(id, step);
            return Response.ok(updatedStep).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @PUT
    @Path("/{id}/complete")
    public Response completeStep(@PathParam("id") UUID id) {
        try {
            Steps completedStep = stepsService.completeStep(id);
            return Response.ok(completedStep).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteStep(@PathParam("id") UUID id) {
        try {
            stepsService.deleteStep(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }
}
