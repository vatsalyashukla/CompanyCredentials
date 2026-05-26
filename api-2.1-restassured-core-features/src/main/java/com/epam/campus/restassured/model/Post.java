package com.epam.campus.restassured.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Data
@NoArgsConstructor
@RequiredArgsConstructor
@AllArgsConstructor
public class Post {
    @NonNull
    @JsonProperty("userId")
    private int userID;
    @NonNull
    @JsonProperty("id")
    private int number;
    @JsonProperty("title")
    private String heading;
    @JsonProperty("body")
    private String content;
}
