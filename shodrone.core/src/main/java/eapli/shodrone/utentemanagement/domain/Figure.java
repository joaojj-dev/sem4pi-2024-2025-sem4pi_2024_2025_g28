package eapli.shodrone.utentemanagement.domain;

import java.util.List;
import java.util.Objects;

public class Figure {
    private final String code = "tttt"; // Identificador único
    private String category;
    private String description;
    private List<String> keywords;
    private boolean isPublic;
    private String status; // e.g., "active", "decommissioned"

    public Figure() {
        // For ORM only
    }

    public Figure(String category, String description, List<String> keywords, boolean isPublic, String status) {
        this.category = category;
        this.description = description;
        this.keywords = keywords;
        this.isPublic = isPublic;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getKeywords() {
        return keywords;
    }

    public void setKeywords(List<String> keywords) {
        this.keywords = keywords;
    }

    public boolean isPublic() {
        return isPublic;
    }

    public void setPublic(boolean aPublic) {
        isPublic = aPublic;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Figure figure = (Figure) o;
        return isPublic == figure.isPublic && Objects.equals(code, figure.code) && Objects.equals(category, figure.category) && Objects.equals(description, figure.description) && Objects.equals(keywords, figure.keywords) && Objects.equals(status, figure.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, category, description, keywords, isPublic, status);
    }
}
