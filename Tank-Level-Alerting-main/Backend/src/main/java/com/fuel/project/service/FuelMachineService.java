package com.fuel.project.service;

import java.time.LocalDateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.fuel.project.entity.FuelMachine;
import com.fuel.project.repository.MachineRepository;

@Service
public class FuelMachineService {

	@Autowired
	private MachineRepository machineRepo;
	
	//start the machine(ON)
	public FuelMachine startMachine(Long id) {
		FuelMachine fuelMachine = machineRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Generator not found"));
		
		fuelMachine.setStatus("ACTIVE");
		fuelMachine.setLastStarted(LocalDateTime.now());
		
		return machineRepo.save(fuelMachine);
		
	}
	
	//stop the machine(OFF)
	public FuelMachine stopMachine(Long id) {
		FuelMachine fuelMachine= machineRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Machine not found"));
		
		fuelMachine.setStatus("INACTIVE");
		fuelMachine.setLastStopped(LocalDateTime.now());
		
		return machineRepo.save(fuelMachine);
		
		
	}
	
	public FuelMachine saveMachine(FuelMachine fuelMachine) {
		return machineRepo.save(fuelMachine);
	}
	
	 public FuelMachine getMachineById(Long id) {
	    	return machineRepo.findById(id)
	    			.orElseThrow(() -> new RuntimeException("Reading not found for id " + id));
	    }
}
