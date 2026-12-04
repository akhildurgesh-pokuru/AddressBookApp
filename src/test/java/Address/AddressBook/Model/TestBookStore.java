package Address.AddressBook.Model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestBookStore {

    @Test
    public void testDefaultConstructor() {
        BookStore bookStore = new BookStore();

        assertNull(bookStore.getId());
        assertNull(bookStore.getBook_name());
        assertNull(bookStore.getAuthor());
        assertEquals(0.0, bookStore.getPrice());
    }

    @Test
    public void testParameterizedConstructor() {
        BookStore bookStore = new BookStore("badminton", "ramu", 50.0);

        assertNull(bookStore.getId());
        assertEquals("badminton", bookStore.getBook_name());
        assertEquals("ramu", bookStore.getAuthor());
        assertEquals(50.0, bookStore.getPrice());
    }

    @Test
    public void testSettersAndGetters() {
        BookStore bookStore = new BookStore();

        bookStore.setId(122L);
        bookStore.setBook_name("cricket");
        bookStore.setAuthor("akhil");
        bookStore.setPrice(20.0);

        assertEquals(122L, bookStore.getId());
        assertEquals("cricket", bookStore.getBook_name());
        assertEquals("akhil", bookStore.getAuthor());
        assertEquals(20.0, bookStore.getPrice());
    }
}
