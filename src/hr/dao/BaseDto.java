package hr.dao;

import java.lang.reflect.Field;

/**
 * BaseDto
 *
 * Base class for HR DTOs to contain some common methods for DTOs.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana - Adapted for HRMS schema
 */
public class BaseDto {

    public BaseDto() {
        super();
    }

    public String toString() {
        StringBuffer output = new StringBuffer("\n");
        output.append(this.getClass().getName());
        output.append("\n");
        Field[] fields = this.getClass().getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            output.append("\n\t");
            output.append(fields[i].getName());
            output.append(": ");
            try {
                output.append(fields[i].get(this));
            } catch (Exception e) {
                System.out.println("Exception in toString: " + e.getMessage());
                throw new RuntimeException(e);
            }
            output.append("\n");
        }
        output.append("\n");
        return output.toString();
    }

    public String toJson() {
        StringBuffer json = new StringBuffer("\n{\n");
        json.append("\t\"");
        json.append(this.getClass().getName());
        json.append("\": {\n");
        Field[] fields = this.getClass().getDeclaredFields();
        for (int i = 0; i < fields.length; i++) {
            json.append("\t\t\"");
            json.append(fields[i].getName());
            json.append("\": \"");
            try {
                json.append(fields[i].get(this));
            } catch (Exception e) {
                System.out.println("Exception in toJson: " + e.getMessage());
                throw new RuntimeException(e);
            }
            json.append("\"");
            if (i < fields.length - 1) {
                json.append(",");
            }
            json.append("\n");
        }
        json.append("\t}\n");
        json.append("}");
        return json.toString();
    }
}
