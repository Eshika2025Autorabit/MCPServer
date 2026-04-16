package com.mcp_server.mcp_server.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mcp_server.mcp_server.dto.request.MCPServerRequest;
import com.mcp_server.mcp_server.dto.response.MCPServerResponse;
import com.mcp_server.mcp_server.mapper.MCPMapper;
import com.mcp_server.mcp_server.model.MCPServer;
import com.mcp_server.mcp_server.repository.MCPServerRepository;


@Service
public class MCPServerServiceImpl implements MCPServerService {

    @Autowired
    private MCPServerRepository repository;

    @Override
    public MCPServerResponse register(MCPServerRequest request) {
        MCPServer server = MCPMapper.toEntity(request);
        repository.save(server);
        return MCPMapper.toResponse(server);
    }

    @Override
    public List<MCPServerResponse> getAll() {
        return repository.getAll()
                .stream()
                .map(MCPMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MCPServerResponse getById(String id) {
        return MCPMapper.toResponse(repository.getById(id));
    }

    @Override
    public void deleteById(String id) {
        repository.deleteById(id);
    }


}
