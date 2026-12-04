package Address.AddressBook.Repository;

import Address.AddressBook.Model.BookStore;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestAddressRepo {

    @Mock
    private AddressRepo addressRepo;

    @Test
    public void testRepositoryAnnotationAndHierarchy() {
        assertTrue(AddressRepo.class.isInterface());
        assertTrue(AddressRepo.class.isAnnotationPresent(Repository.class));
        assertTrue(JpaRepository.class.isAssignableFrom(AddressRepo.class));
    }

    @Test
    public void testSaveAndFindById() {
        BookStore book = new BookStore("Java", "James", 500.0);
        book.setId(1L);

        when(addressRepo.save(book)).thenReturn(book);
        when(addressRepo.findById(1L)).thenReturn(Optional.of(book));

        BookStore saved = addressRepo.save(book);
        Optional<BookStore> found = addressRepo.findById(1L);

        assertEquals(1L, saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Java", found.get().getBook_name());
        verify(addressRepo).save(book);
        verify(addressRepo).findById(1L);
    }

    @Test
    public void testFindAll() {
        BookStore first = new BookStore("Java", "James", 500.0);
        BookStore second = new BookStore("Python", "Guido", 400.0);

        when(addressRepo.findAll()).thenReturn(List.of(first, second));

        List<BookStore> books = addressRepo.findAll();

        assertEquals(2, books.size());
        verify(addressRepo).findAll();
    }

    @Test
    public void testDeleteById() {
        addressRepo.deleteById(1L);

        verify(addressRepo).deleteById(1L);
    }
}
