package com.foodMood.FoodMood.MYService;
import org.springframework.stereotype.Service;

import com.foodMood.FoodMood.EntityClass.Mood;
import com.foodMood.FoodMood.RepositoryLayer.MYRepository;

@Service
public class MYService {

    private final MYRepository repo;

    public MYService(MYRepository repo) {
        this.repo = repo;
    }

    public Mood saveInfo(Mood moode){
        return repo.save(moode);
    }

    public String recomendFood(String emotion, Long age){
    	
    	if(emotion == null) return "FRUITS";
    	
    	emotion = emotion.trim().toLowerCase();
    	
    	switch(emotion){

        case "happy": return "ICE_CREAM";
        case "sad": return "CHOCOLATE";
        case "moderate": return "MILKSHAKE";
        case "tensed": return "COFFEE";
        case "anxious": return "LIMESODA";
        case "excited": return "PIZZA";
        case "calm": return "TENDERCOCONUT";
        case "confident": return "PASTA";
        case "angry": return "NOODLES";
        case "lonely": return "BIRIYANI";

        default: return "FRUITS";
    }
    }
}
