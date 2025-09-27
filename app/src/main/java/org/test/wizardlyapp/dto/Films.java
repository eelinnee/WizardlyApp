package org.test.wizardlyapp.dto;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Films {

    private final String title;
    private final String summary;
    private final String release_date;
    private final String running_time;
    private final String poster;

    @JsonCreator
    public Films(@JsonProperty("title") String title, @JsonProperty("summary") String summary,
                 @JsonProperty("release_date") String release_date,
                 @JsonProperty("running_time") String running_time,
                 @JsonProperty("poster") String poster) {
        this.title = title;
        this.summary = summary;
        this.release_date = release_date;
        this.running_time = running_time;
        this.poster = poster;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getRelease_date() {
        return release_date;
    }

    public String getRunning_time() {
        return running_time;
    }


    public String getPoster() {
        return poster;
    }

}
