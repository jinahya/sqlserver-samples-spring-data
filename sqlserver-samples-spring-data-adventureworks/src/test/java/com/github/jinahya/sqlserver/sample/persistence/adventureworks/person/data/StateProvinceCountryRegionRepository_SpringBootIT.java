package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.StateProvinceCountryRegion;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data.StateProvinceCountryRegionRepository;

/**
 * Tests {@link StateProvinceCountryRegionRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class StateProvinceCountryRegionRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<StateProvinceCountryRegionRepository,
                StateProvinceCountryRegion,
                Integer> {

    /**
     * Creates a new instance.
     */
    StateProvinceCountryRegionRepository_SpringBootIT() {
        super(StateProvinceCountryRegionRepository.class, StateProvinceCountryRegion.class,
              Integer.class);
    }
}
