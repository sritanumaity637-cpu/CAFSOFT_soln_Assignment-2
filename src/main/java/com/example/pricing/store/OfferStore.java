package com.example.pricing.store;

import com.example.pricing.model.Offer;
import java.util.*;

public class OfferStore {

    // In-memory cache
    public static final Map<String, List<Offer>> OFFERS = new HashMap<>();
}
