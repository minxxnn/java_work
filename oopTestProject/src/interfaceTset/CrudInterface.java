package interfaceTset;

public interface CrudInterface {
    //DB 접속
    void dbConnect();
    //Create
    void createData(String name, int age);
    //Read
    String selectName(int id);
    //Update
    void updateData(String name, int age);
    //Deletd
    void deleteData(int id);
}
