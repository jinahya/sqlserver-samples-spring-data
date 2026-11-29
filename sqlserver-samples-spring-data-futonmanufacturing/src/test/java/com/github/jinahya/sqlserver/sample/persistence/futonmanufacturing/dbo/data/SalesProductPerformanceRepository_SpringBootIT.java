package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesProductPerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesProductPerformanceRepository;

/**
 * Tests {@link SalesProductPerformanceRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesProductPerformanceRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesProductPerformanceRepository,
                SalesProductPerformance, String> {

    /**
     * Creates a new instance.
     */
    SalesProductPerformanceRepository_SpringBootIT() {
        super(SalesProductPerformanceRepository.class, SalesProductPerformance.class,
              String.class);
    }
}
