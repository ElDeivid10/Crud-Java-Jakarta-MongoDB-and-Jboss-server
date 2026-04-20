package com.example.crud;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import org.bson.types.ObjectId;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@RequestScoped
public class VersionSoftwareRepository {

    @Inject
    private MongoClientProvider mongoProvider;

    private MongoCollection<VersionSoftware> getCollection() {
        return mongoProvider.getMongoDatabase().getCollection("versiones_software", VersionSoftware.class);
    }
    // CREATE
    public void create(VersionSoftware version) {
        getCollection().insertOne(version);
    }

    // READ (Todos)
    public List<VersionSoftware> findAll() {
        return getCollection().find().into(new ArrayList<>());
    }

    // READ (Por ID)
    public VersionSoftware findById(String id) {
        return getCollection().find(Filters.eq("_id", new ObjectId(id))).first();
    }

    // UPDATE
    public void update(String id, VersionSoftware versionActualizada) {
        getCollection().replaceOne(Filters.eq("_id", new ObjectId(id)), versionActualizada);
    }

    // DELETE
    public void delete(String id) {
        getCollection().deleteOne(Filters.eq("_id", new ObjectId(id)));
    }
}
