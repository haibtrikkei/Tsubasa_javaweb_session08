package ra.edu.model.entity;


import jakarta.validation.constraints.NotBlank;
import ra.edu.validator.ValidateExistId;

public class Student {
    @NotBlank(message = "Id is empty!")
    @ValidateExistId
    private String id;
    @NotBlank(message = "Name is emtpy")
    private String name;
    @NotBlank(message = "Address is emtpy")
    private String address;
    @NotBlank(message = "Class name is emtpy")
    private String className;

    public Student() {
    }

    public Student(String id, String name, String address, String className) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.className = className;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
