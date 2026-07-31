package com.example.petexam.client;

import com.example.petexam.model.PetStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PetDTO implements Serializable {

    private Long id;
    private List<String> photoUrls;
    private List<Tag> tags;
    private List<Category> category;
    private String name;
    private PetStatus status;

    @Data
    public static class Tag {
        private Long id;
        private String name;
    }

    @Data
    public static class Category {
        private Long id;
        private String name;
    }

}
