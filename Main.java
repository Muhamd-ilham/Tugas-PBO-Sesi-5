import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SIMULASI SISTEM AKADEMIK ===");
        
        // ================= INPUT DATA DOSEN =================
        System.out.println("\n[1. Input Data Dosen]");
        System.out.print("Masukkan Nama Dosen: ");
        String teacherName = scanner.nextLine();
        System.out.print("Masukkan Alamat Dosen: ");
        String teacherAddress = scanner.nextLine();
        
        Teacher teacher = new Teacher(teacherName, teacherAddress);
        
        System.out.print("Berapa mata kuliah yang ingin diampu oleh " + teacherName + "? ");
        int tCourses = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        for (int i = 0; i < tCourses; i++) {
            System.out.print("Masukkan nama mata kuliah ke-" + (i+1) + ": ");
            String course = scanner.nextLine();
            if (teacher.addCourse(course)) {
                System.out.println("-> Mata kuliah " + course + " berhasil ditambahkan.");
            } else {
                System.out.println("-> Gagal! Mata kuliah " + course + " sudah ada.");
            }
        }

        // ================= INPUT DATA MAHASISWA =================
        System.out.println("\n[2. Input Data Mahasiswa]");
        System.out.print("Masukkan Nama Mahasiswa: ");
        String studentName = scanner.nextLine();
        System.out.print("Masukkan Alamat (Cth: Universitas Nusa Putra, dll): ");
        String studentAddress = scanner.nextLine();
        
        Student student = new Student(studentName, studentAddress);
        
        System.out.print("Berapa mata kuliah yang diambil oleh " + studentName + "? ");
        int sCourses = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        for (int i = 0; i < sCourses; i++) {
            System.out.print("Masukkan nama mata kuliah ke-" + (i+1) + ": ");
            String course = scanner.nextLine();
            System.out.print("Masukkan nilai untuk " + course + ": ");
            int grade = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            student.addCourseGrade(course, grade);
        }

        // ================= OUTPUT HASIL SIMULASI =================
        System.out.println("\n=== HASIL REKAP DATA ===");
        System.out.println(teacher.toString());
        System.out.println(student.toString());
        
        System.out.println("\nDetail Nilai Mahasiswa:");
        student.printGrades();
        System.out.println("Rata-rata nilai: " + student.getAverageGrade());

        scanner.close();
    }
}