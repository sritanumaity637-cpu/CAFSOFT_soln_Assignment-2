package com.example.pricing.controller;

import com.example.pricing.model.Offer;
import com.example.pricing.service.TsvLoaderService;
import com.example.pricing.store.OfferStore;
import com.example.pricing.util.TimeUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.util.*;

@RestController
public class OfferController {

    @Autowired
    private TsvLoaderService loaderService;

    @PostMapping("/upload")
    public Map<String, Object> upload(@RequestParam("file") MultipartFile file) throws Exception {

        File temp = File.createTempFile("offers", ".tsv");
        file.transferTo(temp);

        loaderService.load(temp);

        return Map.of(
                "message", "TSV uploaded successfully",
                "skus_loaded", OfferStore.OFFERS.size()
        );
    }

    @GetMapping("/price")
    public Map<String, Object> getPrice(
            @RequestParam String skuid,
            @RequestParam(required = false) String time
    ) {

        if (!OfferStore.OFFERS.containsKey(skuid) || time == null) {
            return Map.of("skuid", skuid, "price", "NOT SET");
        }

        int queryTime;
        try {
            queryTime = TimeUtil.toMinutes(time);
        } catch (Exception e) {
            return Map.of("error", "Invalid time format");
        }

        Integer price = null;
        int latestStart = -1;

        for (Offer o : OfferStore.OFFERS.get(skuid)) {
            if (o.getStart() <= queryTime && queryTime < o.getEnd()) {
                if (o.getStart() > latestStart) {
                    latestStart = o.getStart();
                    price = o.getPrice();
                }
            }
        }

        if (price == null) {
            return Map.of("skuid", skuid, "time", time, "price", "NOT SET");
        }

        return Map.of("skuid", skuid, "time", time, "price", price);
    }
}
