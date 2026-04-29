package service;

import main.Main;
import repository.ContactRepository;
import vo.Contact;

import java.util.List;
import java.util.Optional;

public class ContactService {
    private ContactRepository contactRepository = new ContactRepository();

    public void create(String name, String phone) {
        // 옳바른 데이터가 왔다고 가정
        // Contact 객체를 만든다.
        // id : nextId , name = name, phone = phone
        Contact contact = new Contact(Main.nextId, name, phone);
        // nextId 한 개 증가시키기
        Main.nextId ++;
        //System.out.println(contact);
        // 리포지토리에게 contact를 저장요청
        contactRepository.save(contact);
    }

    public List<Contact> findAll() {
        return contactRepository.findAll();
    }

    public void delete(int deleteNumber) {
        // 1. 삭제할 번호가 존재하는지 리포지토리에게 확인 요청
        Optional<Contact> findContact = contactRepository.findById(deleteNumber);
        // 2. 만약에 존재하면 삭제 요청
        if (findContact.isPresent()) {
            // 삭제할 대상을 새로운 Contact 에다 넣어서 삭제 요청
            Contact deleteContact = findContact.get();
            // 리포지토리에게 삭제요청
            contactRepository.delete(deleteContact);
            System.out.println("정상적으로 삭제되었습니다.");
        } else {
            // 3. 존재하지 않는 ID 입니다. 출력 후 종료...
            System.out.println("존재하지 않은 ID입니다. 다시 확인해주세요.");
        }
    }

    public Optional<Contact> findById(int id) {
        return contactRepository.findById(id);
    }

    public void update(int updateNumber, Contact afterContact) {
        contactRepository.update(updateNumber, afterContact);
    }

    public List<Contact> search(String searchName) {
        return contactRepository.search(searchName);
    }
}
