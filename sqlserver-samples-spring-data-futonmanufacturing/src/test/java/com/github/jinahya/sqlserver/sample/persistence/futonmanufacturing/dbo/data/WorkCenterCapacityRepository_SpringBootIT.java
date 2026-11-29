package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.WorkCenterCapacity;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.WorkCenterCapacityRepository;

/**
 * Tests {@link WorkCenterCapacityRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class WorkCenterCapacityRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<WorkCenterCapacityRepository, WorkCenterCapacity, String> {

    /**
     * Creates a new instance.
     */
    WorkCenterCapacityRepository_SpringBootIT() {
        super(WorkCenterCapacityRepository.class, WorkCenterCapacity.class, String.class);
    }
}
