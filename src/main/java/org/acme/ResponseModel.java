package org.acme;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonIncludeProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.ALWAYS)
@NoArgsConstructor
public class ResponseModel extends RequestModel{
     Long personalId;
    Long lastId;
    String marca;
    public ResponseModel(String nume, String pren, Long personalId, String marca) {
        super(nume, pren);
        this.personalId = personalId;
        this.marca = marca;
    }

    public ResponseModel(Long personalId, String marca) {

        this.personalId = personalId;
        this.marca = marca;
    }

    public  ResponseModel(RequestModel req){
        super(req.nume, req.pren);
        personalId=++lastId;
    }


}
