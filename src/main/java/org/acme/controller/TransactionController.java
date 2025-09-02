package org.acme.controller;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.acme.model.Transaction;
import org.acme.service.TransactionService;

import java.util.List;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionController {

    @Inject
    TransactionService service;

    @GET
    public List<Transaction> getAll() {
        return service.getAllTransactions();
    }

    @POST
    public Transaction create(Transaction transaction) {
        return service.createTransaction(transaction);
    }
}
