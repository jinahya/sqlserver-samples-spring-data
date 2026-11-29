package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.PersonDemographics;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.PersonDemographicsRepository;

/**
 * Tests {@link PersonDemographicsRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class PersonDemographicsRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<PersonDemographicsRepository, PersonDemographics,
                Integer> {

    /**
     * Creates a new instance.
     */
    PersonDemographicsRepository_SpringBootIT() {
        super(PersonDemographicsRepository.class, PersonDemographics.class, Integer.class);
    }
}
