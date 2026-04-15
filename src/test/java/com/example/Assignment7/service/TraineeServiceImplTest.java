package com.example.Assignment7.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.notNull;

import java.util.Optional;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.Assignment7.entities.Trainee;
import com.example.Assignment7.exceptions.TraineeNotFoundException;
import com.example.Assignment7.repositories.ITraineeRepository;
import com.example.Assignment7.services.ITraineeService;



@SpringBootTest
@ExtendWith(MockitoExtension.class)
class TraineeServiceImplTest {
	
	
	@Mock
	ITraineeRepository iTraineeRepository;
	
	@Autowired
	@InjectMocks
	ITraineeService iTraineeService;
	
	@Disabled
	@Test
	void test() {
		fail("Not yet implemented");
	}
	
	@Test
	void testfindByTraineeId() {

	    Trainee t1 = new Trainee();
	    t1.setTraineeId(1);
	    t1.setTraineeName("North");
	    t1.setTraineeDomain("DataScience");
	    t1.setTraineeLocation("Kanpur");

	    Optional<Trainee> opt1 = Optional.of(t1);

	    Mockito.when(iTraineeRepository.findById(1))
	           .thenReturn(opt1);

	    Trainee result = iTraineeService.findByTraineeId(1);

	    assertNotNull(result);
	    assertEquals("North", result.getTraineeName());
	    assertEquals(1,result.getTraineeId());
	    
	    Mockito.verify(iTraineeRepository).findById(1);
	    
	    
	}
	
	@Test
	void testfindByTraineeName() {
		
		Trainee t2= new Trainee();
		t2.setTraineeId(2);
		t2.setTraineeName("Akshita");
		t2.setTraineeDomain("Tester");
		
		Optional<Trainee> expected =  Optional.of(t2);
		
		Mockito.when(iTraineeRepository.findByTraineeName("Akshita"))
		.thenReturn(expected);
		
		Trainee actual=iTraineeService.findByTraineeName("Akshita");
		
		assertNotNull(actual);
		assertEquals("Akshita",actual.getTraineeName());
		assertEquals(2,actual.getTraineeId());
		
		Mockito.verify(iTraineeRepository).findByTraineeName("Akshita");

	}
	
	@Test
	void testDeleteTrainee_Success() {

	    Mockito.when(iTraineeRepository.existsById(1)).thenReturn(true);

	    iTraineeService.deleteTrainee(1);

	    Mockito.verify(iTraineeRepository).deleteById(1);
	}
	
	@Test
	void testUpdateTrainee_Success() {

	    Trainee existing = new Trainee();
	    existing.setTraineeId(1);
	    existing.setTraineeName("Old");
	    existing.setTraineeDomain("OldDomain");

	    Trainee updated = new Trainee();
	    updated.setTraineeName("New");
	    updated.setTraineeDomain("DataScience");
	    updated.setTraineeLocation("Delhi");

	    Mockito.when(iTraineeRepository.findById(1))
	           .thenReturn(Optional.of(existing));

	    Mockito.when(iTraineeRepository.save(Mockito.any(Trainee.class)))
	           .thenReturn(existing);

	    Trainee result = iTraineeService.updateTrainee(1, updated);

	    assertNotNull(result);
	    assertEquals("New", result.getTraineeName());
	    assertEquals("DataScience", result.getTraineeDomain());

	    Mockito.verify(iTraineeRepository).findById(1);
	    Mockito.verify(iTraineeRepository).save(existing);
	}
	
	
	@Test
	void testFindByTraineeName_NotFound() {

	    Mockito.when(iTraineeRepository.findByTraineeName("XYZ"))
	           .thenReturn(Optional.empty());

	    assertThrows(TraineeNotFoundException.class, () -> {
	        iTraineeService.findByTraineeName("XYZ");
	    });
	}
	
	@Test
	void testFindByTraineeId_NotFound() {

	    Mockito.when(iTraineeRepository.findById(1))
	           .thenReturn(Optional.empty());

	    assertThrows(TraineeNotFoundException.class, () -> {
	        iTraineeService.findByTraineeId(1);
	    });
	}
	
	@Test
	void testDeleteTrainee_NotFound() {

	    Mockito.when(iTraineeRepository.existsById(1)).thenReturn(false);

	    assertThrows(TraineeNotFoundException.class, () -> {
	        iTraineeService.deleteTrainee(1);
	    });

	    Mockito.verify(iTraineeRepository, Mockito.never()).deleteById(1);
	}
	
	
	@Test
	void testUpdateTrainee_NotFound() {

	    Trainee updated = new Trainee();

	    Mockito.when(iTraineeRepository.findById(1))
	           .thenReturn(Optional.empty());

	    assertThrows(TraineeNotFoundException.class, () -> {
	        iTraineeService.updateTrainee(1, updated);
	    });

	    Mockito.verify(iTraineeRepository, Mockito.never())
	           .save(Mockito.any());
	}

}
