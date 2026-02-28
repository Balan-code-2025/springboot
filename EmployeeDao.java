package SpringBoot.EmpMgmtSys;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;

import com.jspiders.my_first_spring_app.Exception.InvalidIdException;
import com.jspiders.my_first_spring_app.entity.Employee;
import com.jspiders.my_first_spring_app.repository.EmployeeRepository;

@Repository
public class EmployeeDao 
{
	@Autowired
	private EmployeeRepository employeeRepository;
	
	public Employee registerEmployee(Employee employee) 
	{
		Employee employee2 = employeeRepository.save(employee);
		return employee2;
	}

	public Optional<Employee> findEmpById(int employeeId) 
	{
		Optional<Employee> optional = employeeRepository.findById(employeeId);
		
		return optional;
		
	}

	public List<Employee> findAll() 
	{
	 List<Employee> list = employeeRepository.findAll();
	 
		return list;
		
	}

	public Employee updateEmployee(Employee employee) 
	{
	  Optional<Employee> optional = employeeRepository.findById(employee.getEmployeeId());
	  if(optional.isPresent())
	  {
		  Employee employee2 = employeeRepository.save(employee);
		  return employee2;
	  }
	  return null;
	}

	
	public String deleteEmployee(int employeeId) 
	{
	  Optional<Employee> optional = employeeRepository.findById(employeeId);
	  if(optional.isPresent())
	  {
		 Employee employee = optional.get();
		 employeeRepository.delete(employee);
		 return "Employee Data Deleted";
	  }
	  return "Id is Not Found";
	}
	
	
	public Page<Employee> findAllEmpByPage(int pageNo) 
	{
		PageRequest pageRequest = PageRequest.of(pageNo, 2);
		Page<Employee> page = employeeRepository.findAll(pageRequest);
		return page;
	}

	public Optional<Employee> login(String email) {
		Optional<Employee> optional = employeeRepository.findByEmail(email);
		return optional;
	}
}

