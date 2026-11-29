package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.PersonDemographics;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link PersonDemographics}, the {@code Sales.vPersonDemographics} view of
 * AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see PersonDemographics
 */
@Repository
public interface PersonDemographicsRepository
        extends _Repository<PersonDemographics, Integer> {

}
