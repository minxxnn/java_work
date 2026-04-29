package interfaceTset;

public class MainProg {
    public static void main(String[] args) {
//        CrudInterface mySQL = new CrudinterfaceImpl();
        CrudInterface mySQL = new OracleCRUD();
        mySQL.dbConnect();
        mySQL.deleteData(3);
    }
}
