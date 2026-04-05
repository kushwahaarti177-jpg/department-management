package com.learning.inbound.department;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

@Path("/Department")
@Tag(name = "Department Management", description = "API for managing Department")
public interface DepartmentApi {

    @Operation(
            summary = "Add a new Department",
            description = "Creates a new Department entity based on the provided request data."
    )
    @RequestBody(
            description = "Details of the Department to be added",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = DepartmentRequest.class)
            )
    )
    @APIResponse (
            responseCode = "201",
            description = "Department successfully created",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse (
            responseCode = "400",
            description = "Invalid input data",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse (
            responseCode = "415",
            description = "Bad Request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @POST
    @Path("/add")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Response addDepartment(DepartmentRequest request);

    @Operation(
            summary = "Update a Department",
            description = "Updates a Department entity based on the provided Department Id."
    )
    @RequestBody(
            description = "Details of the Department to be added",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = DepartmentRequest.class)
            )
    )
    @APIResponse (
            responseCode = "200",
            description = "Department successfully updated.",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse (
            responseCode = "400",
            description = "Invalid input data",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse (
            responseCode = "415",
            description = "Bad Request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    //Add request header for Department id

    @PUT
    @Path("/{department}/update")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Response updateDepartment(@PathParam("Department") String name, DepartmentRequest request);

    @Operation(
            summary = "Delete a Department",
            description = "Deletes a Department entity based on the provided Department name."
    )
    @APIResponse (
            responseCode = "200",
            description = "Department successfully deleted.",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse (
            responseCode = "400",
            description = "Invalid input data",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse (
            responseCode = "415",
            description = "Bad Request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @DELETE
    @Path("/{department}/delete")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    Response deleteDepartment(@PathParam("department") String name);

    @Operation(
            summary = "Retrieve Department",
            description = "Retrieve a Department if Department Id is provided."
    )
    @APIResponse (
            responseCode = "200",
            description = "Department Fetched",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse (
            responseCode = "400",
            description = "Invalid input data",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse (
            responseCode = "415",
            description = "Bad Request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @GET
    @Path("{department}/retrieve")
    @Produces(MediaType.APPLICATION_JSON)
    Response retrieve(@PathParam("Department") String name);

    @Operation(
            summary = "Retrieve All Departments",
            description = "Retrieves all Departments."
    )
    @APIResponse (
            responseCode = "200",
            description = "Department Fetched",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse (
            responseCode = "400",
            description = "Invalid input data",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @APIResponse (
            responseCode = "415",
            description = "Bad Request",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON,
                    schema = @Schema(implementation = Response.class)
            )
    )
    @APIResponse(
            responseCode = "500",
            description = "Internal Server Error",
            content = @Content(mediaType = MediaType.APPLICATION_JSON)
    )
    @GET
    @Path("/retrieve")
    @Produces(MediaType.APPLICATION_JSON)
    Response retrieveAll();
}
