package com.activityservice.activity_service.repository;

import com.activityservice.activity_service.model.ActivityDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ActivityRepository extends MongoRepository<ActivityDocument, String> {


    List<ActivityDocument> findByUsernameOrderByTimestampDesc(String username);

    List<ActivityDocument> findAllByOrderByTimestampDesc();

    long countByUsername(String username);

    long countBySuccess(boolean success);

}
