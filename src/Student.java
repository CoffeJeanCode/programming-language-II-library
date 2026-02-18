public class Student {
    private String id;
    private String name;
    private String email;

    public Student() {}

    public Student(String id, String name, String email) {
        setId(id);
        setName(name);
        setEmail(email);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.isBlank()) return;
        this.id = id.trim();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) return;
        this.name = name.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) return;
        this.email = email.trim();
    }
}
