package com.example.healthscreening.models.fhir;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * FHIR Patient Resource
 * Represents a student in the health screening program
 */
public class FHIRPatient {
    private String id;                    // Unique patient ID
    private String resourceType = "Patient";
    private List<Identifier> identifier;  // Student ID, school ID, etc.
    private List<HumanName> name;         // Student name
    private String gender;                // male | female | other | unknown
    private String birthDate;             // YYYY-MM-DD format
    private boolean active = true;
    private String photo;                 // Optional photo URL
    
    // Additional fields for school context
    private String schoolId;
    private String className;
    private String grade;
    private Date createdAt;
    private Date updatedAt;
    private String createdBy;             // Health worker ID

    public FHIRPatient() {
        this.identifier = new ArrayList<>();
        this.name = new ArrayList<>();
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    public FHIRPatient(String studentId, String fullName, String gender, String className) {
        this();
        this.id = studentId;
        
        // Add student identifier
        Identifier studentIdentifier = new Identifier();
        studentIdentifier.setSystem("urn:school:student:id");
        studentIdentifier.setValue(studentId);
        this.identifier.add(studentIdentifier);
        
        // Add name
        HumanName humanName = new HumanName();
        humanName.setText(fullName);
        this.name.add(humanName);
        
        this.gender = gender != null ? gender.toLowerCase() : "unknown";
        this.className = className;
    }

    // Nested classes for FHIR structure
    public static class Identifier {
        private String system;
        private String value;
        private String use;

        public String getSystem() { return system; }
        public void setSystem(String system) { this.system = system; }
        public String getValue() { return value; }
        public void setValue(String value) { this.value = value; }
        public String getUse() { return use; }
        public void setUse(String use) { this.use = use; }
    }

    public static class HumanName {
        private String text;
        private String family;
        private List<String> given;

        public HumanName() {
            this.given = new ArrayList<>();
        }

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getFamily() { return family; }
        public void setFamily(String family) { this.family = family; }
        public List<String> getGiven() { return given; }
        public void setGiven(List<String> given) { this.given = given; }
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }

    public List<Identifier> getIdentifier() { return identifier; }
    public void setIdentifier(List<Identifier> identifier) { this.identifier = identifier; }

    public List<HumanName> getName() { return name; }
    public void setName(List<HumanName> name) { this.name = name; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }

    public String getSchoolId() { return schoolId; }
    public void setSchoolId(String schoolId) { this.schoolId = schoolId; }

    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    // Helper method to get display name
    public String getDisplayName() {
        if (name != null && !name.isEmpty()) {
            return name.get(0).getText();
        }
        return "Unknown Patient";
    }

    // Helper method to get student ID
    public String getStudentId() {
        if (identifier != null && !identifier.isEmpty()) {
            return identifier.get(0).getValue();
        }
        return id;
    }
}
