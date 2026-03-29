package com.example.rewind;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.server.ResponseStatusException;

@SpringBootTest
@DisplayName("PersonController")
class PersonControllerTest {
	@Autowired
	PersonController personController;

	@BeforeEach
	void clear () {
		personController.deletePeople();
	}

	@Test
	void getPeopleInitiallyEmpty() {
		assertEquals(0, personController.getPeople().size());
	}

	@Test
	void addPeopleAddsPeople() {
		Person person = new Person("Olek", "123");
		assertEquals(0, personController.getPeople().size());
		personController.createPerson(person);
		ArrayList<Person> peopleResponse = personController.getPeople();
		assertEquals(1, peopleResponse.size());
		assertEquals("Olek", peopleResponse.get(0).getName());
		assertEquals("123", peopleResponse.get(0).getId());
	}

	@Test
	@DisplayName("Delete Person testing")
	void deletePeopleRemovesPeople() {
		String id = "123";
		Person person = new Person("Olek", id);
		assertEquals(0, personController.getPeople().size());
		personController.createPerson(person);
		ArrayList<Person> peopleResponse = personController.getPeople();
		assertEquals(1, peopleResponse.size());
		assertEquals(id, peopleResponse.get(0).getId());
		assertEquals("Olek", peopleResponse.get(0).getName());
		personController.deletePerson(id);
		assertEquals(0, personController.getPeople().size());
	}

	@Test
	@DisplayName("Deleting non-existing person throws 404")
	void deleteUnexistedThrows() {
		String id = "123";
		Person person = new Person("Olek", id);
		assertEquals(0, personController.getPeople().size());
		personController.createPerson(person);
		assertEquals(1, personController.getPeople());
            String nonExistingID = "456";
		assertThrows(ResponseStatusException.class, () -> personController.deletePerson(nonExistingID));
	}
}
