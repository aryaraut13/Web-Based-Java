package example.spring.rest.data.jpa.controller;

import java.util.Collection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import example.spring.rest.data.jpa.model.Department;
import example.spring.rest.data.jpa.service.DepartmentService;

@RestController
@RequestMapping("/departments")
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;
@PostMapping
public void create(@RequestBody Department dept)
{
	deptService.create(dept);
}

@GetMapping("/{deptId}")
public Department retrieveOne(@PathVariable("deptId") Integer deptId)
{
    return deptService.retreiveOne(deptId);
}
}
