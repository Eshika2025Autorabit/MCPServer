package com.mcp_server.mcp_server.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mcp_server.mcp_server.dto.request.MCPServerRequest;
import com.mcp_server.mcp_server.dto.response.MCPServerResponse;
import com.mcp_server.mcp_server.service.MCPServerService;


@RestController
@RequestMapping("/api/mcp")
public class MCPServerController {

    @Autowired
    private MCPServerService service;

    @PostMapping
    public MCPServerResponse register(@RequestBody MCPServerRequest request) {
        return service.register(request);
    }

    @GetMapping
    public List<MCPServerResponse> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public MCPServerResponse getById(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        service.deleteById(id);
        return "Deleted successfully";
    }

}
