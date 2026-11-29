package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerLifetimeValue;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesCustomerLifetimeValueRepository;

/**
 * Tests {@link SalesCustomerLifetimeValueRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesCustomerLifetimeValueRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesCustomerLifetimeValueRepository,
                SalesCustomerLifetimeValue,
                Integer> {

    /**
     * Creates a new instance.
     */
    SalesCustomerLifetimeValueRepository_SpringBootIT() {
        super(SalesCustomerLifetimeValueRepository.class, SalesCustomerLifetimeValue.class,
              Integer.class);
    }
}
