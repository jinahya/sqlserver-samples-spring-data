package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.StoreWithDemographics;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.StoreWithDemographicsRepository;

/**
 * Tests {@link StoreWithDemographicsRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class StoreWithDemographicsRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<StoreWithDemographicsRepository, StoreWithDemographics,
                Integer> {

    /**
     * Creates a new instance.
     */
    StoreWithDemographicsRepository_SpringBootIT() {
        super(StoreWithDemographicsRepository.class, StoreWithDemographics.class,
              Integer.class);
    }
}
