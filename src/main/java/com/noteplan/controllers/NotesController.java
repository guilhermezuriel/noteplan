package com.noteplan.controllers;

import com.noteplan.domain.Notes;
import com.noteplan.services.NotesService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;

@Path("/notes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class NotesController {

    @Inject
    NotesService notesService;

    @POST
    public Response createNote(Notes note) {
        try {
            Notes createdNote = notesService.createNote(note);
            return Response.status(Response.Status.CREATED).entity(createdNote).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    public Response getNoteById(@PathParam("id") UUID id) {
        try {
            Notes note = notesService.getNoteById(id);
            return Response.ok(note).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @GET
    public Response getAllNotes() {
        List<Notes> notes = notesService.getAllNotes();
        return Response.ok(notes).build();
    }

    @GET
    @Path("/user/{userId}")
    public Response getNotesByUserId(@PathParam("userId") UUID userId) {
        List<Notes> notes = notesService.getNotesByUserId(userId);
        return Response.ok(notes).build();
    }

    @GET
    @Path("/search")
    public Response searchNotesByTitle(@QueryParam("title") String title) {
        List<Notes> notes = notesService.searchNotesByTitle(title);
        return Response.ok(notes).build();
    }

    @GET
    @Path("/user/{userId}/search")
    public Response searchNotesByUserIdAndTitle(@PathParam("userId") UUID userId, @QueryParam("title") String title) {
        List<Notes> notes = notesService.searchNotesByUserIdAndTitle(userId, title);
        return Response.ok(notes).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateNote(@PathParam("id") UUID id, Notes note) {
        try {
            Notes updatedNote = notesService.updateNote(id, note);
            return Response.ok(updatedNote).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteNote(@PathParam("id") UUID id) {
        try {
            notesService.deleteNote(id);
            return Response.noContent().build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.NOT_FOUND).entity(e.getMessage()).build();
        }
    }
}
