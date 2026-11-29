package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.SalesTerritory;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data.SalesTerritoryRepository;

/**
 * Tests {@link SalesTerritoryRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class SalesTerritoryRepository_SpringBootIT
        extends _Repository_SpringBootIT<SalesTerritoryRepository, SalesTerritory, Integer> {

    /**
     * Creates a new instance.
     */
    SalesTerritoryRepository_SpringBootIT() {
        super(SalesTerritoryRepository.class, SalesTerritory.class, Integer.class);
    }
}
