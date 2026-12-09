package org.key0.strategy.Servlet;

public class Servlet extends MiniHttpServlet {
    @Override
    protected void doGet(Request req, Response res) {
        res.write("Handling GET: " + req.getBody());
    }

    @Override
    protected void doPost(Request req, Response res) {
        res.write("Handling POST with data: " + req.getBody());
    }

    @Override
    protected void doPut(Request req, Response res) {
        res.write("Handling PUT with data: " + req.getBody());
    }

    @Override
    protected void doDelete(Request req, Response res){
        res.write("Handling DELETE with data: " + req.getBody());
    }
}
