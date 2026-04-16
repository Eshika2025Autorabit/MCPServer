package com.mcp_server.mcp_server.dto.request;

import lombok.Data;


@Data
public class MCPServerRequest {
    private String name;
    private String description;
    private String url;
    private String authenticationType;
    private String authToken;
}
