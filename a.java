
    class Student {
        int id;
        String name;
        float stipend;

        // Default constructor
        Student() {
        }

        // Constructor with 2 parameters
        Student(int id, String name) {
            this.id = id;
            this.name = name;
        }

        // Constructor with 3 parameters
        Student(int id, String name, float stipend) {
            this.id = id;
            this.name = name;
            this.stipend = stipend;
        }

        // Method to display student details
        void displayDetails() {
            System.out.println(this.id + " | " + this.name + " | " + this.stipend);
        }
    }

    public class a {
        public static void main(String[] args) {
            Student st1 = new Student(); // Default constructor
            Student st2 = new Student(45, "Aashish"); // Constructor with 2 parameters
            Student st3 = new Student(234, "Cody", 10000); // Constructor with 3 parameters

            st1.displayDetails();
            st2.displayDetails();
            st3.displayDetails();
        }
    }
  

