package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.AdditionalContactInfo;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data.AdditionalContactInfoRepository;

/**
 * Tests {@link AdditionalContactInfoRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class AdditionalContactInfoRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<AdditionalContactInfoRepository, AdditionalContactInfo,
                Integer> {

    /**
     * Creates a new instance.
     */
    AdditionalContactInfoRepository_SpringBootIT() {
        super(AdditionalContactInfoRepository.class, AdditionalContactInfo.class,
              Integer.class);
    }
}
