package com.mayis.DevJointProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookCategoryEntity extends JpaRepository<com.mayis.DevJointProject.model.entity.BookCategoryEntity, Long> {
}
