package interfaceTset;

public class OracleCRUD implements CrudInterface{
    @Override
    public void dbConnect() {
        System.out.println("ORACLE DB 접속");
    }

    @Override
    public void createData(String name, int age) {
        System.out.println("오라클 : create");

    }

    @Override
    public String selectName(int id) {
        return "오라클 : select";
    }

    @Override
    public void updateData(String name, int age) {
        System.out.println("오라클 : update");

    }

    @Override
    public void deleteData(int id) {
        System.out.println("오라클 : dlelte");

    }
}
