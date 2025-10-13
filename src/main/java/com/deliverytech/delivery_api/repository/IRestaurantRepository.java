package com.deliverytech.delivery_api.repository;

//import java.security.PublicKey;
//import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.deliverytech.delivery_api.entity.Restaurant;

@Repository
public interface IRestaurantRepository extends JpaRepository<Restaurant, Long> {
 //public Restaurant findByName(String name);
 //public boolean existsByName(String name);
}

