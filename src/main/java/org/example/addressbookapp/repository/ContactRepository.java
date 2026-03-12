package org.example.addressbookapp.repository;

import org.example.addressbookapp.entity.ContactEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


/*
here jpa repositoty provide the implementaion of predifined memthods like
save, delete, find and many more
here JpaRepository<EntityName,PrimaryKey> to identify the table in sql
 */
@Repository
public interface ContactRepository extends JpaRepository<ContactEntity,Long> {


}
