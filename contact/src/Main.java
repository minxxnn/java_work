import repository.ContactRepository;
import repository.ContactRepositoryImpl;
import service.ContactService;
import service.ContactServiceImpl;
import state.ContactState;
import view.ContactView;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // 전체 자료를 저장관리하는 state 생성하기
        ContactState state = new ContactState();
        // 리포지토리 인스턴스 생성
        ContactRepository repository = new ContactRepositoryImpl(state);
        // 서비스 인스턴스 생성
        ContactService service = new ContactServiceImpl(repository, state);

        ContactView view = new ContactView(sc, service);
        view.run();
    }
}
