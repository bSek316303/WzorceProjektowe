package org.key0.strategy.Servlet;

@FunctionalInterface
public interface RequestHandler {
    void handle(Request req, Response res);
}
