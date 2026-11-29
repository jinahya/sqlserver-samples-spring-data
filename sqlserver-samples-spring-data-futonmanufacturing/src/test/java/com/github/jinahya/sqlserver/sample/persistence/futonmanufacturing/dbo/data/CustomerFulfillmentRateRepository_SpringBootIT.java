package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CustomerFulfillmentRate;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.CustomerFulfillmentRateRepository;

/**
 * Tests {@link CustomerFulfillmentRateRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class CustomerFulfillmentRateRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<CustomerFulfillmentRateRepository,
                CustomerFulfillmentRate, String> {

    /**
     * Creates a new instance.
     */
    CustomerFulfillmentRateRepository_SpringBootIT() {
        super(CustomerFulfillmentRateRepository.class, CustomerFulfillmentRate.class,
              String.class);
    }
}
