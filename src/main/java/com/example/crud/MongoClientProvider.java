package com.example.crud;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;

import static org.bson.codecs.configuration.CodecRegistries.*;

@ApplicationScoped
public class MongoClientProvider {

    private MongoClient mongoClient;
    private MongoDatabase mongoDatabase;

    @PostConstruct
    public void init(){

        CodecRegistry pojoCodecRegistry = fromRegistries(MongoClientSettings.getDefaultCodecRegistry(),
                fromProviders(PojoCodecProvider.builder().automatic(true).build()));

        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString("mongodb://127.0.0.1:27017"))
                .codecRegistry(pojoCodecRegistry)
                .build();

        mongoClient = MongoClients.create(settings);
        mongoDatabase = mongoClient.getDatabase("versiones_software");

    }

    public MongoDatabase getMongoDatabase() {
        return mongoDatabase;
    }

    public void cleanup(){

        if (mongoClient != null){
            mongoClient.close();
        }

    }
}
