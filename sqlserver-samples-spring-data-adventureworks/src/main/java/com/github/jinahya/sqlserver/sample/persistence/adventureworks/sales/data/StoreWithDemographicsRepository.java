package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.StoreWithDemographics;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link StoreWithDemographics}, the {@code Sales.vStoreWithDemographics} view
 * of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see StoreWithDemographics
 */
@Repository
public interface StoreWithDemographicsRepository
        extends _Repository<StoreWithDemographics, Integer> {

}
