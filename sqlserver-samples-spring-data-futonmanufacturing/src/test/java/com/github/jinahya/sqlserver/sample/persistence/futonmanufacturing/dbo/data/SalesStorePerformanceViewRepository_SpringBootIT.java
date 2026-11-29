package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesStorePerformanceView;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesStorePerformanceViewRepository;

/**
 * Tests {@link SalesStorePerformanceViewRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesStorePerformanceViewRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesStorePerformanceViewRepository, SalesStorePerformanceView,
                String> {

    /**
     * Creates a new instance.
     */
    SalesStorePerformanceViewRepository_SpringBootIT() {
        super(SalesStorePerformanceViewRepository.class, SalesStorePerformanceView.class,
              String.class);
    }
}
