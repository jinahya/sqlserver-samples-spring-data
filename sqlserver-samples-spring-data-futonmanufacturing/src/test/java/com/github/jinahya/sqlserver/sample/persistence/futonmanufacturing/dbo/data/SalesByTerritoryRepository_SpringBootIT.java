package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesByTerritory;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesByTerritoryRepository;

/**
 * Tests {@link SalesByTerritoryRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesByTerritoryRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesByTerritoryRepository, SalesByTerritory, String> {

    /**
     * Creates a new instance.
     */
    SalesByTerritoryRepository_SpringBootIT() {
        super(SalesByTerritoryRepository.class, SalesByTerritory.class, String.class);
    }
}
