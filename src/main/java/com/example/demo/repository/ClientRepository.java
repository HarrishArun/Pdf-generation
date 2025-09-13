package com.example.demo.repository;


import com.example.demo.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Integer> {

    @Query("SELECT c FROM RM r JOIN r.clients c WHERE r.rmId = :rmId ORDER BY c.name")
    List<Client> findAllClientsByRmId(Integer rmId);
}