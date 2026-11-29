package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesStorePerformance;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesStorePerformanceRepository;

/**
 * Tests {@link SalesStorePerformanceRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesStorePerformanceRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesStorePerformanceRepository, SalesStorePerformance,
                String> {

    /**
     * Creates a new instance.
     */
    SalesStorePerformanceRepository_SpringBootIT() {
        super(SalesStorePerformanceRepository.class, SalesStorePerformance.class,
              String.class);
    }
}
