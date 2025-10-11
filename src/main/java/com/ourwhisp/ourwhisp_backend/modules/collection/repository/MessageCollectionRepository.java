package com.ourwhisp.ourwhisp_backend.modules.collection.repository;

import com.ourwhisp.ourwhisp_backend.modules.collection.entity.MessageCollection;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MessageCollectionRepository extends MongoRepository<MessageCollection, UUID> {

}

