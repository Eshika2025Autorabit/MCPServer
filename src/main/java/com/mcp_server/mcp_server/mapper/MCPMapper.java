package com.mcp_server.mcp_server.mapper;

import com.mcp_server.mcp_server.dto.request.MCPServerRequest;
import com.mcp_server.mcp_server.dto.response.MCPServerResponse;
import com.mcp_server.mcp_server.model.MCPServer;


public class MCPMapper {

    public static MCPServer toEntity(MCPServerRequest request) {
        return MCPServer.create(
                MCPServer.builder()
                        .name(request.getName())
                        .description(request.getDescription())
                        .url(request.getUrl())
                        .authenticationType(request.getAuthenticationType())
                        .authToken(request.getAuthToken())
                        .build()
        );
    }

    public static MCPServerResponse toResponse(MCPServer entity) {
        return MCPServerResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .url(entity.getUrl())
                .authenticationType(entity.getAuthenticationType())
                .createdAt(entity.getCreatedAt())
                .build();
    }

}
