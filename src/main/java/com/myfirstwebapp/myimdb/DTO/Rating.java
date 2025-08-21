package com.myfirstwebapp.myimdb.DTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.myfirstwebapp.myimdb.model.MyMoviesDetails;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class Rating{
    @JsonProperty("Source") 
    public String source;
    @JsonProperty("Value") 
    public String value;



    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
