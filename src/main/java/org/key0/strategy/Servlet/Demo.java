package org.key0.strategy.Servlet;

public class Demo {
    public static void main(String[] args) {
        MiniHttpServlet servlet = new Servlet();
        Request getRequest = new Request("GET", "fetch users");
        Request postRequest = new Request("POST", "new user data");
        Request deleteRequest = new Request("DELETE", "user = 5");
        Response response = new Response();

        servlet.service(getRequest, response);
        servlet.service(postRequest, response);
        servlet.service(deleteRequest, response);
    }
}
