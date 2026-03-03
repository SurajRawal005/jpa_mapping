@Override
public void changeLaptopForStudent(int studentId, int newLaptopId) {

    EntityTransaction tx = em.getTransaction();
    tx.begin();

    Student student = em.find(Student.class, studentId);
    if (student == null) {
        tx.rollback();
        throw new IllegalArgumentException("Student not found");
    }

    Laptop newLaptop = em.find(Laptop.class, newLaptopId);

    // If laptop does not exist → create new    if (newLaptop == null) {
        newLaptop = new Laptop();
        newLaptop.setBrand("AutoCreated");
        newLaptop.setPrice(50000);
        em.persist(newLaptop);
    }

    // Detach old laptop from student
    Laptop oldLaptop = student.getLaptop();
    if (oldLaptop != null) {
        oldLaptop.setStudent(null);
    }

    // If new laptop already has a student → detach that student
    Student existingStudent = newLaptop.getStudent();
    if (existingStudent != null) {
        existingStudent.setLaptop(null);
    }

    // Assign new relationship
    student.setLaptop(newLaptop);
    newLaptop.setStudent(student);

    tx.commit();
}