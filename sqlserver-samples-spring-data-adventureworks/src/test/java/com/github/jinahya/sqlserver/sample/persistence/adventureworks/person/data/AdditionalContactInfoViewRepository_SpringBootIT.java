package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.AdditionalContactInfoView;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data.AdditionalContactInfoViewRepository;

/**
 * Tests {@link AdditionalContactInfoViewRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class AdditionalContactInfoViewRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<AdditionalContactInfoViewRepository, AdditionalContactInfoView,
                Integer> {

    /**
     * Creates a new instance.
     */
    AdditionalContactInfoViewRepository_SpringBootIT() {
        super(AdditionalContactInfoViewRepository.class, AdditionalContactInfoView.class,
              Integer.class);
    }
}
