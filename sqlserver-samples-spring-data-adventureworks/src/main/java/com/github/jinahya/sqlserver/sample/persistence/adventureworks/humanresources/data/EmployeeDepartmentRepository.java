package com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.humanresources.EmployeeDepartment;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link EmployeeDepartment}, the {@code HumanResources.vEmployeeDepartment}
 * view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see EmployeeDepartment
 */
@Repository
public interface EmployeeDepartmentRepository
        extends _Repository<EmployeeDepartment, Integer> {

}
