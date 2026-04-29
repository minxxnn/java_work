package rider;

// 컴포지션용 클래스
public class Rider {
    private String riderNumber;

    public Rider(String riderNumber) {
        this.riderNumber = riderNumber;
    }

    public String getRiderNumber() {
        return this.riderNumber;
    }
}
