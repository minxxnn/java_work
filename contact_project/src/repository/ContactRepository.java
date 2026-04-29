package repository;

import vo.Contact;

import java.util.List;
import java.util.Optional;

public interface ContactRepository {
    void save(Contact contact);  // 저장
    List<Contact> findAll();  // 전체 리스트 돌려주기
    void delete(int id);  // 삭제
    // 존재유무확인 용 1개 얻어오기 기능
    Optional<Contact> findById(int id);
    void update(int it, Contact contact);
}
