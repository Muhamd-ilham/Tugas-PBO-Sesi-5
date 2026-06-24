public class Teacher extends Person {
    private int numCourses = 0;
    private String[] courses = new String[30];

    // Constructor
    public Teacher(String name, String address) {
        super(name, address);
    }

    // Menambahkan mata kuliah
    public boolean addCourse(String course) {
        // Cek apakah mata kuliah sudah ada
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                return false; // Return false jika sudah ada
            }
        }
        courses[numCourses] = course;
        numCourses++;
        return true; // Return true jika berhasil ditambah
    }

    // Menghapus mata kuliah
    public boolean removeCourse(String course) {
        boolean found = false;
        int index = -1;
        // Cari index mata kuliah
        for (int i = 0; i < numCourses; i++) {
            if (courses[i].equalsIgnoreCase(course)) {
                found = true;
                index = i;
                break;
            }
        }
        
        if (found) {
            // Geser elemen array untuk menimpa data yang dihapus
            for (int i = index; i < numCourses - 1; i++) {
                courses[i] = courses[i + 1];
            }
            numCourses--;
            return true; // Return true jika berhasil dihapus
        }
        return false; // Return false jika mata kuliah tidak ditemukan
    }

    // toString method
    @Override
    public String toString() {
        return "Teacher: " + super.toString();
    }
}