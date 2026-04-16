package com.mcp_server.mcp_server.dto.response;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class MCPServerResponse {
    private String id;
    private String name;
    private String description;
    private String url;
    private String authenticationType;
    private String createdAt;
}
