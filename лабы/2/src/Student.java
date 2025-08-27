public class Student {
    private long id;
    private String name;

    public Student(long id, String name) {
        this.id = id;
        this.name = name;
    }

    public void printEl() {
        System.out.print(this.id + "-" + this.name + "\t");
    }

    public String getName() {
        return name;
    }

    public long getId() {
        return id;
    }
}
