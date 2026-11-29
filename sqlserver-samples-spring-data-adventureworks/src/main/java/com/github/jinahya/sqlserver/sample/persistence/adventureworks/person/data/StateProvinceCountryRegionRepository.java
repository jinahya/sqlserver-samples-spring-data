package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.StateProvinceCountryRegion;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link StateProvinceCountryRegion}, the
 * {@code Person.vStateProvinceCountryRegion} view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see StateProvinceCountryRegion
 */
@Repository
public interface StateProvinceCountryRegionRepository
        extends _Repository<StateProvinceCountryRegion, Integer> {

}
