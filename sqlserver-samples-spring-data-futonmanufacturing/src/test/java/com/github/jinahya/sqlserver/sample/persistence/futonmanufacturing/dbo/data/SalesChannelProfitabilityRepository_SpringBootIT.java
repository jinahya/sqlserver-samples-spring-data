package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesChannelProfitability;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesChannelProfitabilityRepository;

/**
 * Tests {@link SalesChannelProfitabilityRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesChannelProfitabilityRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesChannelProfitabilityRepository,
                SalesChannelProfitability,
                String> {

    /**
     * Creates a new instance.
     */
    SalesChannelProfitabilityRepository_SpringBootIT() {
        super(SalesChannelProfitabilityRepository.class, SalesChannelProfitability.class,
              String.class);
    }
}
