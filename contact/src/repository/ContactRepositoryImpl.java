package repository;

import state.ContactState;
import vo.Contact;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ContactRepositoryImpl implements ContactRepository{
    private final ContactState state;

    public ContactRepositoryImpl(ContactState state) {
        this.state = state;
    }

    @Override
    public void save(Contact contact) {
        System.out.println("Repository : Save");
    }

    @Override
    public List<Contact> findAll() {
        System.out.println("Repository : FindAll");
        return null;
    }

    @Override
    public void delete(int id) {
        System.out.println("Repository : Delete");
    }

    @Override
    public Optional<Contact> findById(int id) {
        System.out.println("Repository : FindById");
        return Optional.empty();
    }

    @Override
    public void update(int it, Contact contact) {
        System.out.println("Repository : Update");
    }
}
