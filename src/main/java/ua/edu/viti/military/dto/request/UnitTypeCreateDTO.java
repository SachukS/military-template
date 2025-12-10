package ua.edu.viti.military.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class UnitTypeCreateDTO {

    @NotBlank(message = "Назва типу підрозділу обов'язкова")
    @Size(max = 100, message = "Назва не може бути довшою за 100 символів")
    private String name;

    @NotBlank(message = "Код типу підрозділу обов'язковий")
    @Size(max = 50, message = "Код не може бути довшим за 50 символів")
    private String code;

    @Size(max = 500, message = "Опис не може бути довшим за 500 символів")
    private String description;

    @Positive(message = "Рівень ієрархії має бути позитивним числом")
    private Integer hierarchy;

    @Positive(message = "Типова чисельність має бути позитивним числом")
    private Integer typicalSize;

    public UnitTypeCreateDTO() {
    }

    public UnitTypeCreateDTO(String name, String code, String description, Integer hierarchy, Integer typicalSize) {
        this.name = name;
        this.code = code;
        this.description = description;
        this.hierarchy = hierarchy;
        this.typicalSize = typicalSize;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getHierarchy() {
        return hierarchy;
    }

    public void setHierarchy(Integer hierarchy) {
        this.hierarchy = hierarchy;
    }

    public Integer getTypicalSize() {
        return typicalSize;
    }

    public void setTypicalSize(Integer typicalSize) {
        this.typicalSize = typicalSize;
    }

    @Override
    public String toString() {
        return "UnitTypeCreateDTO{" +
                "name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", description='" + description + '\'' +
                ", hierarchy=" + hierarchy +
                ", typicalSize=" + typicalSize +
                '}';
    }
}
