package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerSegmentation;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerSegmentationRepository;

/**
 * Tests {@link SalesCustomerSegmentationRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesCustomerSegmentationRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesCustomerSegmentationRepository,
                SalesCustomerSegmentation,
                Integer> {

    /**
     * Creates a new instance.
     */
    SalesCustomerSegmentationRepository_SpringBootIT() {
        super(SalesCustomerSegmentationRepository.class, SalesCustomerSegmentation.class,
              Integer.class);
    }
}
