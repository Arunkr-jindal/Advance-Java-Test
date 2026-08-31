public class StudentController {
    private StudentModel model;
    private StudentView view;

    public StudentController(StudentModel model, StudentView view) {
        this.model = model;
        this.view = view;
    }

    public void collectStudentDetails() {
        String id = view.getInput("Enter Student ID: ");
        String name = view.getInput("Enter Student Name: ");
        String course = view.getInput("Enter Student Course: ");

        model.setId(id);
        model.setName(name);
        model.setCourse(course);
        System.out.println("Student details saved successfully!");
    }

    public void printStudentDetails() {
        view.printStudentDetails(model.getId(), model.getName(), model.getCourse());
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            int choice = view.showMenu();
            switch (choice) {
                case 1:
                    collectStudentDetails();
                    break;
                case 2:
                    printStudentDetails();
                    break;
                case 3:
                    System.out.println("Exiting application...");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option. Please select 1, 2, or 3.");
            }
        }
    }
}