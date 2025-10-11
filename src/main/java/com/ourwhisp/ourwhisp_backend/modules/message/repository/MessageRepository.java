package com.ourwhisp.ourwhisp_backend.modules.message.repository;

import com.ourwhisp.ourwhisp_backend.modules.message.entity.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MessageRepository extends MongoRepository<Message, UUID> {
    @Query("{ 'content': { $regex: ?0, $options: 'i' } }")
    Page<Message> search(String searchText, Pageable pageable);
}

