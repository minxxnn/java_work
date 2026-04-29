package chef;

public class BusinessChef extends Chef {
    private String company;   // 회사명 : 더본코리아
    private int branches;  // 지점수 : 2500
    // 생성자
    public BusinessChef(){}

    public BusinessChef(String name, String specialty, String company, int branches) {
        super(name, specialty);  // 부모 생성자로 생성하기
        this.company = company;
        this.branches = branches;
    }

    // 사용자 메서드
    @Override
    public void introduce() {
        super.introduce();
        System.out.println("또한, " + company + "대표입니다.");
        System.out.println("전국 " + branches + "개 지점 운영");
    }

    @Override
    public void work() {
        System.out.println(getName() + " 대표가 사업 전략을 검토합니다.");
    }

    public void openBranch(String location) {
        branches++;
        System.out.println(location + "에 " + branches + "번째 지점 오픈!!");
    }

    // Getter, Setter
    public String getCompany() {
        return this.company;
    }

    public int getBranches() {
        return this.branches;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setBranches(int branches) {
        this.branches = branches;
    }
    // toString()
    @Override
    public String toString() {
        return "BusinessChef{" +
                "name='" + getName() + '\'' +
                "specialty='" + getSpecialty() + '\'' +
                "company='" + company + '\'' +
                ", branches=" + branches +
                '}';
    }
}
