package com.example.healthscreening.models.fhir;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * FHIR Observation Resource
 * Represents screening results (vision, height, weight, hygiene, etc.)
 */
public class FHIRObservation {
    private String id;
    private String resourceType = "Observation";
    private String status;  // registered | preliminary | final | amended
    private CodeableConcept code;  // What was observed
    private String subject;  // Reference to Patient (patient ID)
    private String encounter;  // Reference to Encounter
    private Date effectiveDateTime;  // When the observation was made
    private Date issued;  // When the observation was published
    private ValueQuantity valueQuantity;  // Actual result (for numeric values)
    private String valueString;  // Actual result (for text values)
    private CodeableConcept interpretation;  // High, low, normal, etc.
    private String note;  // Comments about the observation
    
    // Additional context fields
    private String performerId;  // Health worker who performed
    private Date createdAt;
    private Date updatedAt;

    public FHIRObservation() {
        this.status = "final";
        this.effectiveDateTime = new Date();
        this.issued = new Date();
        this.createdAt = new Date();
        this.updatedAt = new Date();
    }

    // Static factory methods for common screening types
    public static FHIRObservation createVisionObservation(String patientId, String eye, String value) {
        FHIRObservation obs = new FHIRObservation();
        obs.setSubject(patientId);
        
        CodeableConcept code = new CodeableConcept();
        code.setText(eye.equals("left") ? "Vision - Left Eye" : "Vision - Right Eye");
        code.setCode(eye.equals("left") ? "79897-4" : "79898-2");  // LOINC codes
        code.setSystem("http://loinc.org");
        obs.setCode(code);
        
        obs.setValueString(value);
        return obs;
    }

    public static FHIRObservation createHeightObservation(String patientId, double heightCm) {
        FHIRObservation obs = new FHIRObservation();
        obs.setSubject(patientId);
        
        CodeableConcept code = new CodeableConcept();
        code.setText("Body Height");
        code.setCode("8302-2");  // LOINC code
        code.setSystem("http://loinc.org");
        obs.setCode(code);
        
        ValueQuantity quantity = new ValueQuantity();
        quantity.setValue(heightCm);
        quantity.setUnit("cm");
        quantity.setSystem("http://unitsofmeasure.org");
        quantity.setCode("cm");
        obs.setValueQuantity(quantity);
        
        return obs;
    }

    public static FHIRObservation createWeightObservation(String patientId, double weightKg) {
        FHIRObservation obs = new FHIRObservation();
        obs.setSubject(patientId);
        
        CodeableConcept code = new CodeableConcept();
        code.setText("Body Weight");
        code.setCode("29463-7");  // LOINC code
        code.setSystem("http://loinc.org");
        obs.setCode(code);
        
        ValueQuantity quantity = new ValueQuantity();
        quantity.setValue(weightKg);
        quantity.setUnit("kg");
        quantity.setSystem("http://unitsofmeasure.org");
        quantity.setCode("kg");
        obs.setValueQuantity(quantity);
        
        return obs;
    }

    public static FHIRObservation createHygieneObservation(String patientId, boolean isOk) {
        FHIRObservation obs = new FHIRObservation();
        obs.setSubject(patientId);
        
        CodeableConcept code = new CodeableConcept();
        code.setText("Hygiene Assessment");
        code.setCode("hygiene-check");
        code.setSystem("urn:school:health:screening");
        obs.setCode(code);
        
        obs.setValueString(isOk ? "Satisfactory" : "Needs Attention");
        
        CodeableConcept interpretation = new CodeableConcept();
        interpretation.setText(isOk ? "Normal" : "Abnormal");
        obs.setInterpretation(interpretation);
        
        return obs;
    }

    public static FHIRObservation createDewormingObservation(String patientId, boolean done) {
        FHIRObservation obs = new FHIRObservation();
        obs.setSubject(patientId);
        
        CodeableConcept code = new CodeableConcept();
        code.setText("Deworming Status");
        code.setCode("deworming-status");
        code.setSystem("urn:school:health:screening");
        obs.setCode(code);
        
        obs.setValueString(done ? "Completed" : "Not Done");
        
        return obs;
    }

    // Nested classes for FHIR structure
    public static class CodeableConcept {
        private String text;
        private String code;
        private String system;
        private String display;

        public String getText() { return text; }
        public void setText(String text) { this.text = text; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
        public String getSystem() { return system; }
        public void setSystem(String system) { this.system = system; }
        public String getDisplay() { return display; }
        public void setDisplay(String display) { this.display = display; }
    }

    public static class ValueQuantity {
        private double value;
        private String unit;
        private String system;
        private String code;

        public double getValue() { return value; }
        public void setValue(double value) { this.value = value; }
        public String getUnit() { return unit; }
        public void setUnit(String unit) { this.unit = unit; }
        public String getSystem() { return system; }
        public void setSystem(String system) { this.system = system; }
        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public CodeableConcept getCode() { return code; }
    public void setCode(CodeableConcept code) { this.code = code; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getEncounter() { return encounter; }
    public void setEncounter(String encounter) { this.encounter = encounter; }

    public Date getEffectiveDateTime() { return effectiveDateTime; }
    public void setEffectiveDateTime(Date effectiveDateTime) { this.effectiveDateTime = effectiveDateTime; }

    public Date getIssued() { return issued; }
    public void setIssued(Date issued) { this.issued = issued; }

    public ValueQuantity getValueQuantity() { return valueQuantity; }
    public void setValueQuantity(ValueQuantity valueQuantity) { this.valueQuantity = valueQuantity; }

    public String getValueString() { return valueString; }
    public void setValueString(String valueString) { this.valueString = valueString; }

    public CodeableConcept getInterpretation() { return interpretation; }
    public void setInterpretation(CodeableConcept interpretation) { this.interpretation = interpretation; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getPerformerId() { return performerId; }
    public void setPerformerId(String performerId) { this.performerId = performerId; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    public Date getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    // Helper method to get displayable value
    public String getDisplayValue() {
        if (valueQuantity != null) {
            return valueQuantity.getValue() + " " + valueQuantity.getUnit();
        }
        return valueString != null ? valueString : "N/A";
    }
}
