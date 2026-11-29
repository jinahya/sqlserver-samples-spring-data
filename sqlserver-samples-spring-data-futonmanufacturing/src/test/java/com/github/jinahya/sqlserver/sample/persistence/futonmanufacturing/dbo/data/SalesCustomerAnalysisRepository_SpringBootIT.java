package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerAnalysis;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerAnalysisRepository;

/**
 * Tests {@link SalesCustomerAnalysisRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesCustomerAnalysisRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesCustomerAnalysisRepository, SalesCustomerAnalysis,
                Integer> {

    /**
     * Creates a new instance.
     */
    SalesCustomerAnalysisRepository_SpringBootIT() {
        super(SalesCustomerAnalysisRepository.class, SalesCustomerAnalysis.class,
              Integer.class);
    }
}
