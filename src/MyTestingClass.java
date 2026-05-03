public class MyTestingClass {
    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }


    @Override
    public int hashCode() {
        int hash = 17;
        hash = hash * 31 + id;
        for (int i = 0; i < name.length(); i++) {
            hash = hash * 37 + name.charAt(i);
        }
        hash ^= (hash >>> 16);
        hash *= 0x45d9f3b;
        hash ^= (hash >>> 16);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public String toString() {
        return "MyTestingClass{id=" + id + ", name='" + name + "'}";
    }
}
