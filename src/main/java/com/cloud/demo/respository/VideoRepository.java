package com.cloud.demo.respository;

import com.cloud.demo.entity.Video;
import com.cloud.demo.enums.Visibility;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface VideoRepository extends JpaRepository<Video, UUID> {
    List<Video> findByUploaderId(UUID uploaderId);

    List<Video> findByVisibility(Visibility visibility);
}
