package interfaceTset;

public class CrudinterfaceImpl implements CrudInterface{
    @Override
    public void dbConnect() {
        System.out.println("MYSQL 접속 성공");
    }

    @Override
    public void createData(String name, int age) {
        System.out.println("MySQL : create");

    }

    @Override
    public String selectName(int id) {
        return "MySQL : select";
    }

    @Override
    public void updateData(String name, int age) {
        System.out.print("MySQL : update");
    }

    @Override
    public void deleteData(int id) {
        System.out.println("MySQL : delete");

    }
}
