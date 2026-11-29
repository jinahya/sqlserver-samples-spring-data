package com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.EmployeeDepartment;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data.EmployeeDepartmentRepository;

/**
 * Tests {@link EmployeeDepartmentRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class EmployeeDepartmentRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<EmployeeDepartmentRepository, EmployeeDepartment,
                Integer> {

    /**
     * Creates a new instance.
     */
    EmployeeDepartmentRepository_SpringBootIT() {
        super(EmployeeDepartmentRepository.class, EmployeeDepartment.class, Integer.class);
    }
}
