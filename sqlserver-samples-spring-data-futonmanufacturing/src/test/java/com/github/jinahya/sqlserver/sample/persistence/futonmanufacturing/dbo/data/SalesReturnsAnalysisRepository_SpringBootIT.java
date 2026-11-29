package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesReturnsAnalysis;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesReturnsAnalysisRepository;

/**
 * Tests {@link SalesReturnsAnalysisRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesReturnsAnalysisRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesReturnsAnalysisRepository, SalesReturnsAnalysis,
                Integer> {

    /**
     * Creates a new instance.
     */
    SalesReturnsAnalysisRepository_SpringBootIT() {
        super(SalesReturnsAnalysisRepository.class, SalesReturnsAnalysis.class,
              Integer.class);
    }
}
