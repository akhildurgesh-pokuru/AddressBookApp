package Address.AddressBook;

import Address.AddressBook.Repository.AddressRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TestAddressBook {

	@MockitoBean
	private AddressRepo addressRepo;

	@Autowired
	private ApplicationContext applicationContext;

	@Test
	void contextLoads() {
		assertNotNull(applicationContext);
		assertTrue(applicationContext.containsBean("addressBook"));
		assertTrue(applicationContext.containsBean("addressController"));
		assertTrue(applicationContext.containsBean("addressService"));
	}
}
