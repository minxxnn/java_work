package generic;
// T : Type
// K : Key
// V : Value
// E : Element(요소)
public class Box <T> {
    private T value;

    public T get() {
        return value;
    }
    public void set(T value) {
        this.value = value;
    }
//    private String a;

//    public void setA(String a) {
//        this.a = a;
//    }
//    public String getA() {
//        return a;
//    }

}
