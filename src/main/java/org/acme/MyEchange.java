package org.acme;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class MyEchange<T> {
    String url;
    Map<String,String> headers;

    String token;

    T body;
    String message;
}
