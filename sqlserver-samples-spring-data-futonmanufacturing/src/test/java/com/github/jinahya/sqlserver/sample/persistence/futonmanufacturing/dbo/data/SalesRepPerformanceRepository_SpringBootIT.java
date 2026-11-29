package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesRepPerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesRepPerformanceRepository;

/**
 * Tests {@link SalesRepPerformanceRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesRepPerformanceRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesRepPerformanceRepository, SalesRepPerformance,
                String> {

    /**
     * Creates a new instance.
     */
    SalesRepPerformanceRepository_SpringBootIT() {
        super(SalesRepPerformanceRepository.class, SalesRepPerformance.class, String.class);
    }
}
