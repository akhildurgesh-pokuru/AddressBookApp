package Address.AddressBook.Service;

import Address.AddressBook.Model.BookStore;
import Address.AddressBook.Repository.AddressRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TestAddressService {

    @Mock
    private AddressRepo addressRepo;

    @InjectMocks
    private AddressService addressService;

    @Test
    public void testAddBook() {
        BookStore book = new BookStore("badminton", "ramu", 50.0);
        BookStore saved = new BookStore("badminton", "ramu", 50.0);
        saved.setId(1L);

        when(addressRepo.save(book)).thenReturn(saved);

        BookStore result = addressService.addBook(book);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("badminton", result.getBook_name());
        assertEquals("ramu", result.getAuthor());
        assertEquals(50.0, result.getPrice());
        verify(addressRepo).save(book);
    }

    @Test
    public void testGetBooks() {
        BookStore book1 = new BookStore("Java", "James", 500.0);
        BookStore book2 = new BookStore("Python", "Guido", 400.0);

        when(addressRepo.findAll()).thenReturn(List.of(book1, book2));

        List<BookStore> result = addressService.getBooks();

        assertEquals(2, result.size());
        assertEquals("Java", result.get(0).getBook_name());
        assertEquals("Python", result.get(1).getBook_name());
        verify(addressRepo).findAll();
    }

    @Test
    public void testGetByIdFound() {
        BookStore book = new BookStore("Java", "James", 500.0);
        book.setId(1L);

        when(addressRepo.findById(1L)).thenReturn(Optional.of(book));

        Optional<BookStore> result = addressService.getByID(1L);

        assertTrue(result.isPresent());
        assertEquals(1L, result.get().getId());
        assertEquals("Java", result.get().getBook_name());
        verify(addressRepo).findById(1L);
    }

    @Test
    public void testGetByIdNotFound() {
        when(addressRepo.findById(99L)).thenReturn(Optional.empty());

        Optional<BookStore> result = addressService.getByID(99L);

        assertFalse(result.isPresent());
        verify(addressRepo).findById(99L);
    }

    @Test
    public void testChangeWhenBookExists() {
        BookStore existing = new BookStore("Python", "Guido", 400.0);
        existing.setId(1L);

        BookStore updateRequest = new BookStore("Advanced Python", "Guido van Rossum", 600.0);
        updateRequest.setId(1L);

        when(addressRepo.findById(1L)).thenReturn(Optional.of(existing));
        when(addressRepo.save(existing)).thenReturn(existing);

        BookStore result = addressService.change(updateRequest);

        assertEquals(1L, result.getId());
        assertEquals("Advanced Python", result.getBook_name());
        assertEquals("Guido van Rossum", result.getAuthor());
        assertEquals(600.0, result.getPrice());
        verify(addressRepo).findById(1L);
        verify(addressRepo).save(existing);
    }

    @Test
    public void testChangeWhenBookNotFound() {
        BookStore newBook = new BookStore("Go", "Rob Pike", 350.0);
        newBook.setId(10L);

        when(addressRepo.findById(10L)).thenReturn(Optional.empty());
        when(addressRepo.save(any(BookStore.class))).thenAnswer(invocation -> invocation.getArgument(0));

        BookStore result = addressService.change(newBook);

        assertNull(result.getId());
        assertEquals("Go", result.getBook_name());
        assertEquals("Rob Pike", result.getAuthor());
        assertEquals(350.0, result.getPrice());
        verify(addressRepo).findById(10L);
        verify(addressRepo).save(any(BookStore.class));
    }

    @Test
    public void testPutByIdWhenBookExists() {
        BookStore existing = new BookStore("C", "Dennis", 300.0);
        existing.setId(2L);

        BookStore updateRequest = new BookStore("C++", "Bjarne", 500.0);

        when(addressRepo.findById(2L)).thenReturn(Optional.of(existing));
        when(addressRepo.save(existing)).thenReturn(existing);

        BookStore result = addressService.putByID(2L, updateRequest);

        assertEquals(2L, result.getId());
        assertEquals("C++", result.getBook_name());
        assertEquals("Bjarne", result.getAuthor());
        assertEquals(500.0, result.getPrice());
        verify(addressRepo).findById(2L);
        verify(addressRepo).save(existing);
    }

    @Test
    public void testPutByIdWhenBookNotFound() {
        BookStore updateRequest = new BookStore("Rust", "Graydon", 550.0);

        when(addressRepo.findById(50L)).thenReturn(Optional.empty());
        when(addressRepo.save(any(BookStore.class))).thenAnswer(invocation -> invocation.getArgument(0));

        BookStore result = addressService.putByID(50L, updateRequest);

        assertEquals("Rust", result.getBook_name());
        assertEquals("Graydon", result.getAuthor());
        assertEquals(550.0, result.getPrice());
        verify(addressRepo).findById(50L);
        verify(addressRepo).save(any(BookStore.class));
    }

    @Test
    public void testDelete() {
        addressService.delete(1L);

        verify(addressRepo).deleteById(1L);
    }
}
