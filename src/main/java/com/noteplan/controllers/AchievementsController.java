package com.noteplan.controllers;

import com.noteplan.domain.Achievements;
import com.noteplan.services.AchievementsService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;

@Path("/achievements")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AchievementsController {

    @Inject
    AchievementsService achievementsService;

    @POST
    public Response createAchievement(Achievements achievement) {
        try {
            Achievements createdAchievement = achievementsService.createAchievement(achievement);
            return Response.status(Response.Status.CREATED).entity(createdAchievement).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getAchievementById(@PathParam("id") UUID id) {
        try {
            Achievements achievement = achievementsService.getAchievementById(id);
            return Response.ok(achievement).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @GET
    public Response getAllAchievements() {
        List<Achievements> achievements = achievementsService.getAllAchievements();
        return Response.ok(achievements).build();
    }

    @GET
    @Path("/user/{userId}")
    public Response getAchievementsByUserId(@PathParam("userId") UUID userId) {
        List<Achievements> achievements = achievementsService.getAchievementsByUserId(userId);
        return Response.ok(achievements).build();
    }

    @GET
    @Path("/user/{userId}/conquered/{conquered}")
    public Response getAchievementsByUserIdAndConquered(@PathParam("userId") UUID userId, @PathParam("conquered") boolean conquered) {
        List<Achievements> achievements = achievementsService.getAchievementsByUserIdAndConquered(userId, conquered);
        return Response.ok(achievements).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateAchievement(@PathParam("id") UUID id, Achievements achievement) {
        try {
            Achievements updatedAchievement = achievementsService.updateAchievement(id, achievement);
            return Response.ok(updatedAchievement).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @PUT
    @Path("/{id}/conquer")
    public Response conquerAchievement(@PathParam("id") UUID id) {
        try {
            Achievements conqueredAchievement = achievementsService.conquerAchievement(id);
            return Response.ok(conqueredAchievement).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteAchievement(@PathParam("id") UUID id) {
        try {
            achievementsService.deleteAchievement(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }
}
