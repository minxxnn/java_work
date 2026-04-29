package interfaceTest;

public interface CrudInterface {
    // Db 접속
    void dbConnect();
    // Create
    void createData(String name, long age);
    // Read
    String selectName(int id);
    // Update
    void updateData(String name, int age);
    // Delete
    void deleteData(int id);
}
