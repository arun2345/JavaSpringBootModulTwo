package moduleTwo.moduleTwoAPIs.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import moduleTwo.moduleTwoAPIs.dto.EmployeeDTO;
import moduleTwo.moduleTwoAPIs.entities.EmployeeEntity;
import moduleTwo.moduleTwoAPIs.repositiories.EmployeeRepository;

@Service
public class EmployeeServices {

    private final EmployeeRepository employeeRepository;
    private final ModelMapper modelMapper;
    
    public EmployeeServices(EmployeeRepository employeeRepository, ModelMapper modelMapper) {
        this.employeeRepository = employeeRepository;
        this.modelMapper = modelMapper;
    }

    public EmployeeDTO getEmployeeById(Long id){
        EmployeeEntity employeeEntity =  employeeRepository.findById(id).orElse(null);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }

    
    public List<EmployeeDTO> getAllEmployee(){
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll(Sort.by(Sort.Direction.DESC, "id"));
        return employeeEntities
               .stream()
               .map(EmployeeEntity -> modelMapper.map(EmployeeEntity, EmployeeDTO.class))
               .collect(Collectors.toList());

    }

  
    public EmployeeDTO createEmployee(EmployeeEntity entity) {
        EmployeeEntity toConvertEntity = modelMapper.map(entity, EmployeeEntity.class);
        EmployeeEntity employeeEntity = employeeRepository.save(toConvertEntity);
        return modelMapper.map(employeeEntity, EmployeeDTO.class);
    }
}
