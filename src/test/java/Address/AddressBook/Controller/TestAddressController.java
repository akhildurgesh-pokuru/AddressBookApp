package Address.AddressBook.Controller;

import Address.AddressBook.Model.BookStore;
import Address.AddressBook.Service.AddressService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
public class TestAddressController {

    private MockMvc mockMvc;

    @Mock
    private AddressService addressService;

    @InjectMocks
    private AddressController addressController;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(addressController).build();
    }

    @Test
    public void testHome() throws Exception {
        mockMvc.perform(get("/home"))
                .andExpect(status().isOk())
                .andExpect(content().string("This is Address Book App"));
    }

    @Test
    public void testAddBook() throws Exception {
        BookStore saved = new BookStore("badminton", "ramu", 50.0);
        saved.setId(1L);

        when(addressService.addBook(any(BookStore.class))).thenReturn(saved);

        mockMvc.perform(post("/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"book_name\":\"badminton\",\"author\":\"ramu\",\"price\":50.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.book_name").value("badminton"))
                .andExpect(jsonPath("$.author").value("ramu"))
                .andExpect(jsonPath("$.price").value(50.0));

        verify(addressService).addBook(any(BookStore.class));
    }

    @Test
    public void testGetBooks() throws Exception {
        BookStore book1 = new BookStore("Java", "James", 500.0);
        book1.setId(1L);
        BookStore book2 = new BookStore("Python", "Guido", 400.0);
        book2.setId(2L);

        when(addressService.getBooks()).thenReturn(List.of(book1, book2));

        mockMvc.perform(get("/get"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].book_name").value("Java"))
                .andExpect(jsonPath("$[1].book_name").value("Python"));

        verify(addressService).getBooks();
    }

    @Test
    public void testGetByIDFound() throws Exception {
        BookStore book = new BookStore("Java", "James", 500.0);
        book.setId(1L);

        when(addressService.getByID(1L)).thenReturn(Optional.of(book));

        mockMvc.perform(get("/getByID/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.book_name").value("Java"))
                .andExpect(jsonPath("$.author").value("James"))
                .andExpect(jsonPath("$.price").value(500.0));

        verify(addressService).getByID(1L);
    }

    @Test
    public void testGetByIDNotFound() throws Exception {
        when(addressService.getByID(99L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/getByID/99"))
                .andExpect(status().isOk())
                .andExpect(content().string("null"));

        verify(addressService).getByID(99L);
    }

    @Test
    public void testPutBook() throws Exception {
        BookStore updated = new BookStore("Advanced Python", "Guido van Rossum", 600.0);
        updated.setId(1L);

        when(addressService.change(any(BookStore.class))).thenReturn(updated);

        mockMvc.perform(put("/put")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"id\":1,\"book_name\":\"Advanced Python\",\"author\":\"Guido van Rossum\",\"price\":600.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.book_name").value("Advanced Python"))
                .andExpect(jsonPath("$.author").value("Guido van Rossum"))
                .andExpect(jsonPath("$.price").value(600.0));

        verify(addressService).change(any(BookStore.class));
    }

    @Test
    public void testPutByID() throws Exception {
        BookStore updated = new BookStore("C++", "Bjarne", 500.0);
        updated.setId(1L);

        when(addressService.putByID(eq(1L), any(BookStore.class))).thenReturn(updated);

        mockMvc.perform(put("/putByID/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"book_name\":\"C++\",\"author\":\"Bjarne\",\"price\":500.0}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.book_name").value("C++"))
                .andExpect(jsonPath("$.author").value("Bjarne"))
                .andExpect(jsonPath("$.price").value(500.0));

        verify(addressService).putByID(eq(1L), any(BookStore.class));
    }

    @Test
    public void testDelete() throws Exception {
        mockMvc.perform(delete("/delete/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Book Deleted"));

        verify(addressService).delete(1L);
    }
}
