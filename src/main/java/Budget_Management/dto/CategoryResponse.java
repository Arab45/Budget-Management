package Budget_Management.dto;

import java.util.UUID;

import Budget_Management.entity.Category.CategoryType;

public class CategoryResponse {
    private UUID id;
    private String name;
    private CategoryType type;

    public CategoryResponse() {

    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CategoryType getType() {
        return type;
    }

    public void setType(CategoryType type) {
        this.type = type;
    }

}
