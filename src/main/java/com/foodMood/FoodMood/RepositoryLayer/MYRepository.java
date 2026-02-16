package com.foodMood.FoodMood.RepositoryLayer;

import com.foodMood.FoodMood.EntityClass.Mood;
import org.springframework.data.jpa.repository.JpaRepository;



public interface MYRepository  extends JpaRepository<Mood,Long> {


}
