package com.ai.Spring_ai.entity;

public record Response(String title, String content) {
    // Jackson reads records natively, no getters needed!
}
