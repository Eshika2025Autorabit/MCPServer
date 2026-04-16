package com.mcp_server.mcp_server.model;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MCPServer {

    private String id;
    private String name;
    private String description;
    private String url;
    private String authenticationType;
    private String authToken;
    private String createdAt;
    private String updatedAt;

    public static MCPServer create(MCPServer request){
        return MCPServer.builder()
                .id(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .url(request.getUrl())
                .authenticationType(request.getAuthenticationType())
                .authToken(request.getAuthToken())
                .createdAt(LocalDateTime.now().toString())
                .updatedAt(LocalDateTime.now().toString())
                .build();
    }

}
