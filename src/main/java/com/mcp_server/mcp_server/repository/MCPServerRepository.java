package com.mcp_server.mcp_server.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.mcp_server.mcp_server.model.MCPServer;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;
import software.amazon.awssdk.services.dynamodb.model.DeleteItemRequest;
import software.amazon.awssdk.services.dynamodb.model.GetItemRequest;
import software.amazon.awssdk.services.dynamodb.model.GetItemResponse;
import software.amazon.awssdk.services.dynamodb.model.PutItemRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanRequest;
import software.amazon.awssdk.services.dynamodb.model.ScanResponse;


@Repository
public class MCPServerRepository {

    @Autowired
    private DynamoDbClient dynamoDbClient;

    private final String TABLE_NAME = "MCPServers";

    public void save(MCPServer server) {

        Map<String, AttributeValue> item = new HashMap<>();

        item.put("id", AttributeValue.fromS(server.getId()));
        item.put("name", AttributeValue.fromS(server.getName()));
        item.put("description", AttributeValue.fromS(Optional.ofNullable(server.getDescription()).orElse("")));
        item.put("url", AttributeValue.fromS(server.getUrl()));
        item.put("authenticationType", AttributeValue.fromS(server.getAuthenticationType()));
        item.put("authToken", AttributeValue.fromS(server.getAuthToken()));
        item.put("createdAt", AttributeValue.fromS(server.getCreatedAt()));
        item.put("updatedAt", AttributeValue.fromS(server.getUpdatedAt()));

        dynamoDbClient.putItem(PutItemRequest.builder()
                .tableName(TABLE_NAME)
                .item(item)
                .build());
    }

    public MCPServer getById(String id) {

        Map<String, AttributeValue> key = Map.of("id", AttributeValue.fromS(id));

        GetItemResponse response = dynamoDbClient.getItem(GetItemRequest.builder()
                .tableName(TABLE_NAME)
                .key(key)
                .build());

        if (response.item() == null || response.item().isEmpty()) {
            throw new RuntimeException("MCP not found");
        }

        return mapToModel(response.item());
    }

    public List<MCPServer> getAll() {

        ScanResponse response = dynamoDbClient.scan(ScanRequest.builder()
                .tableName(TABLE_NAME)
                .build());

        List<MCPServer> list = new ArrayList<>();

        for (Map<String, AttributeValue> item : response.items()) {
            list.add(mapToModel(item));
        }

        return list;
    }

    public void deleteById(String id) {
        dynamoDbClient.deleteItem(DeleteItemRequest.builder()
                .tableName(TABLE_NAME)
                .key(Map.of("id", AttributeValue.fromS(id)))
                .build());
    }

    private MCPServer mapToModel(Map<String, AttributeValue> item) {
        return MCPServer.builder()
                .id(item.get("id").s())
                .name(item.get("name").s())
                .description(item.get("description").s())
                .url(item.get("url").s())
                .authenticationType(item.get("authenticationType").s())
                .authToken(item.get("authToken").s())
                .createdAt(item.get("createdAt").s())
                .updatedAt(item.get("updatedAt").s())
                .build();
    }


}
