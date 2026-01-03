package com.keylent.space.service;

import com.keylent.space.client.ExternalEndpointClient;
import com.keylent.space.store.RedisMinuteBucketStore;
import org.springframework.stereotype.Service;

@Service
public class RequestIngestionService {

    private final RedisMinuteBucketStore bucketStore;
    private final ExternalEndpointClient endpointClient;

    public RequestIngestionService(
            RedisMinuteBucketStore bucketStore,
            ExternalEndpointClient endpointClient) {
        this.bucketStore = bucketStore;
        this.endpointClient = endpointClient;
    }

    public void process(String id, String endpoint) {

        bucketStore.record(id);

        if (endpoint != null && !endpoint.isBlank()) {
            endpointClient.call(endpoint);
        }
    }
}
