package service;

import repository.ContactRepository;
import state.ContactState;
import vo.Contact;

import java.util.List;
import java.util.Optional;

public class ContactServiceImpl implements ContactService{
    private final ContactRepository repository;
    private final ContactState state;

    public ContactServiceImpl(ContactRepository repository, ContactState state) {
        this.repository = repository;
        this.state = state;
    }

    @Override
    public void create(String name, String phone) {
        System.out.println("Service : Create");
        repository.save(null);
    }

    @Override
    public List<Contact> readAll() {
        System.out.println("Service : ReadAll");
        repository.findAll();
        return null;
    }

    @Override
    public Optional<Contact> findById(int id) {
        System.out.println("Service : FindById");
        repository.findById(0);
        return Optional.empty();
    }

    @Override
    public void update(int id, String name, String phone) {
        System.out.println("Service : Update");
        repository.update(0, null);
    }

    @Override
    public void delete(int id) {
        System.out.println("Service : Delete");
        repository.delete(0);
    }
}
