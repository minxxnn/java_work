package repository;

import main.Main;
import vo.Contact;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ContactRepository {
    public void save(Contact contact) {
        // contactList에 추가
        //System.out.println(contact);
        Main.contactList.add(contact);
        System.out.println("저장했습니다.");
    }

    public List<Contact> findAll() {
        return Main.contactList;
    }

    public Optional<Contact> findById(int deleteNumber) {
        // 1. Main.contactList에서 id = deleteNumber 있는지 검색
        // 있으면 찾은 주소록 리턴, 없으면 null 리턴
        // 전체 리스트를 순회하면서 id = deleteNumber인 Contact 찾아야
        for (Contact contact : Main.contactList) {
            if (contact.getId() == deleteNumber) {
                return Optional.of(contact);  // 확실히 존재한 경우
            }
        }
        // 일치하는 데이터가 존재하지 않음.
        return Optional.empty();
    }

    public void delete(Contact deleteContact) {
        Main.contactList.remove(deleteContact);
    }

    public void update(int updateNumber, Contact afterContact) {
        int updateIndex = Main.contactList.indexOf(afterContact);
        Main.contactList.set(updateIndex, afterContact);
    }

    public List<Contact> search(String searchName) {
        // 검색한 결과를 리턴할 비어 있는 리스트를 하나 만든다.
        List<Contact> searchResult = new ArrayList<>();
        // 전체 리스트를 순회하면서 검색한 이름이 포함되어 있으면
        // 빈 리스트에 추가한다.
        for (Contact contact : Main.contactList) {
            if (contact.getName().contains(searchName)) {
                searchResult.add(contact);
            }
        }
        // 만들어진 검색 결과 리스트를 리턴한다.
        return searchResult;
    }
}
