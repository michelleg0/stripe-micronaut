package com.example;

import io.micronaut.http.annotation.*;

@Controller("/stripe-micronaut")
public class StripeMicronautController {

    @Get(uri="/", produces="text/plain")
    public String index() {
        return "Example Response";
    }
}