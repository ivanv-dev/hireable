package com.ivan_dev.hireable.dto.external;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class JobApiResponse {
    
    @JsonProperty("status")
    private String status;
    
    @JsonProperty("request_id")
    private String requestId;
    
    @JsonProperty("parameters")
    private Object parameters;
    
    @JsonProperty("data")
    private List<ExternalJobDTO> data;
    
    @JsonProperty("num_pages")
    private Integer numPages;
}