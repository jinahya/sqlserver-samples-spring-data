package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryTurnover;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.InventoryTurnoverRepository;

/**
 * Tests {@link InventoryTurnoverRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class InventoryTurnoverRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<InventoryTurnoverRepository, InventoryTurnover, String> {

    /**
     * Creates a new instance.
     */
    InventoryTurnoverRepository_SpringBootIT() {
        super(InventoryTurnoverRepository.class, InventoryTurnover.class, String.class);
    }
}
