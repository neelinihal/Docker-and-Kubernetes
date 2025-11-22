package com.shop.service;

import com.shop.entity.Shop;
import com.shop.exceptions.ResourceNotFoundException;
import com.shop.repository.ShopRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ShopService {
	
	@Autowired
     ShopRepository shopRepository;


    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }

    public Shop getShopById(int id) {
        Optional<Shop> optionalShop = shopRepository.findById(id);
        if (optionalShop.isPresent()) {
            return optionalShop.get();
        } else {
            throw new ResourceNotFoundException("Shop not found with id " + id);
        }
    }

    public Shop saveShop(Shop shop) {
        return shopRepository.save(shop);
    }


    public void deleteShop(int id) {
    	shopRepository.deleteById(id);
    }
}



