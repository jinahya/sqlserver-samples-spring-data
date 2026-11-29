package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.SalesPersonSalesByFiscalYears;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.SalesPersonSalesByFiscalYearsRepository;

/**
 * Tests {@link SalesPersonSalesByFiscalYearsRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class SalesPersonSalesByFiscalYearsRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesPersonSalesByFiscalYearsRepository,
                SalesPersonSalesByFiscalYears,
                Integer> {

    /**
     * Creates a new instance.
     */
    SalesPersonSalesByFiscalYearsRepository_SpringBootIT() {
        super(SalesPersonSalesByFiscalYearsRepository.class,
              SalesPersonSalesByFiscalYears.class,
              Integer.class);
    }
}
