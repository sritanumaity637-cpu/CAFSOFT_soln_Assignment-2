package com.example.pricing.service;

import com.example.pricing.model.Offer;
import com.example.pricing.store.OfferStore;
import com.example.pricing.util.TimeUtil;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.*;

@Service
public class TsvLoaderService {

    public void load(File file) throws IOException {

        OfferStore.OFFERS.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] cols = line.split("\t");

                String skuid = cols[0].trim();
                int start = TimeUtil.toMinutes(cols[1]);
                int end = TimeUtil.toMinutes(cols[2]);
                int price = Integer.parseInt(cols[3]);

                OfferStore.OFFERS
                        .computeIfAbsent(skuid, k -> new ArrayList<>())
                        .add(new Offer(start, end, price));
            }
        }
    }
}
