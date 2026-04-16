package com.mcp_server.mcp_server.service;

import java.util.List;

import com.mcp_server.mcp_server.dto.request.MCPServerRequest;
import com.mcp_server.mcp_server.dto.response.MCPServerResponse;


public interface MCPServerService {

    MCPServerResponse register(MCPServerRequest request);

    List<MCPServerResponse> getAll();

    MCPServerResponse getById(String id);

    void deleteById(String id);

}
