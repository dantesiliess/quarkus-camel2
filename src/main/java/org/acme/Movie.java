package org.acme;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Movie {

    @JsonProperty("#TITLE")
    private String title;

    @JsonProperty("#YEAR")
    private int year;

    @JsonProperty("#IMDB_ID")
    private String imdbId;

    @JsonProperty("#RANK")
    private int rank;

    @JsonProperty("#ACTORS")
    private String actors;

    @JsonProperty("#AKA")
    private String aka;

    @JsonProperty("#IMDB_URL")
    private String imdbUrl;

    @JsonProperty("#IMDB_IV")
    private String imdbIv;

    @JsonProperty("#IMG_POSTER")
    private String imgPoster;

    @JsonProperty("photo_width")
    private int photoWidth;

    @JsonProperty("photo_height")
    private int photoHeight;
}
