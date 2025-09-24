package com.noteplan.controllers;

import com.noteplan.domain.Actions;
import com.noteplan.services.ActionsService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;

@Path("/actions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ActionsController {

    @Inject
    ActionsService actionsService;

    @POST
    public Response createAction(Actions action) {
        try {
            Actions createdAction = actionsService.createAction(action);
            return Response.status(Response.Status.CREATED).entity(createdAction).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getActionById(@PathParam("id") UUID id) {
        try {
            Actions action = actionsService.getActionById(id);
            return Response.ok(action).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @GET
    public Response getAllActions() {
        List<Actions> actions = actionsService.getAllActions();
        return Response.ok(actions).build();
    }

    @GET
    @Path("/achievement/{achievementId}")
    public Response getActionsByAchievementId(@PathParam("achievementId") UUID achievementId) {
        List<Actions> actions = actionsService.getActionsByAchievementId(achievementId);
        return Response.ok(actions).build();
    }

    @GET
    @Path("/completed/{completed}")
    public Response getActionsByCompleted(@PathParam("completed") boolean completed) {
        List<Actions> actions = actionsService.getActionsByCompleted(completed);
        return Response.ok(actions).build();
    }

    @GET
    @Path("/achievement/{achievementId}/completed/{completed}")
    public Response getActionsByAchievementIdAndCompleted(@PathParam("achievementId") UUID achievementId, @PathParam("completed") boolean completed) {
        List<Actions> actions = actionsService.getActionsByAchievementIdAndCompleted(achievementId, completed);
        return Response.ok(actions).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateAction(@PathParam("id") UUID id, Actions action) {
        try {
            Actions updatedAction = actionsService.updateAction(id, action);
            return Response.ok(updatedAction).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @PUT
    @Path("/{id}/complete")
    public Response completeAction(@PathParam("id") UUID id) {
        try {
            Actions completedAction = actionsService.completeAction(id);
            return Response.ok(completedAction).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteAction(@PathParam("id") UUID id) {
        try {
            actionsService.deleteAction(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }
}
