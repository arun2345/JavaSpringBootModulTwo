package moduleTwo.moduleTwoAPIs.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import moduleTwo.moduleTwoAPIs.dto.EmployeeDTO;
import moduleTwo.moduleTwoAPIs.entities.EmployeeEntity;
import moduleTwo.moduleTwoAPIs.services.EmployeeServices;



@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeServices employeeServices;
   
    public EmployeeController(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }

    @GetMapping(path = "/{id}")
    public EmployeeDTO getEmployeeById(@PathVariable(name="id") Long id) {
        return employeeServices.getEmployeeById(id);
    }

    @GetMapping
    public List<EmployeeDTO> getAllEmployee(){
        return employeeServices.getAllEmployee();
    }

    @PostMapping
    public EmployeeDTO createEmployee(@RequestBody EmployeeEntity entity) {
        return employeeServices.createEmployee(entity);
    }
    
    
}
