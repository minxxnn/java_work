package chef;

public class Chef {
    private String name;  // 셰프의 이름
    private String specialty;  // 대표 메뉴..

    public Chef() {}  // 기본 생성자

    public Chef(String name, String specialty) {
        this.name = name;
        this.specialty = specialty;
    }

    // 사용자 메서드 구현
    public void introduce() {
        System.out.println("저는 " + name + " 요리사 입니다.");
        System.out.println("대표 메뉴 : " + specialty);
    }

    public void work() {
        System.out.println(name + " 셰프가 요리를 시작합니다.");
    }


    // Getter
    public String getName() {
        return this.name;
    }

    public String getSpecialty() {
        return this.specialty;
    }

    // Setter
    public void setName(String name) {
        this.name = name;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }
    // toString()

    @Override
    public String toString() {
        return "Chef{" +
                "name='" + name + '\'' +
                ", specialty='" + specialty + '\'' +
                '}';
    }
}
