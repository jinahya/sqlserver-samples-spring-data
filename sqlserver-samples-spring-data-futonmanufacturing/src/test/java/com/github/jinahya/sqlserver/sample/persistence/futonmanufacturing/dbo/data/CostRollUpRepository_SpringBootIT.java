package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CostRollUp;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.CostRollUpRepository;

/**
 * Tests {@link CostRollUpRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class CostRollUpRepository_SpringBootIT
        extends _Repository_SpringBootIT<CostRollUpRepository, CostRollUp, String> {

    /**
     * Creates a new instance.
     */
    CostRollUpRepository_SpringBootIT() {
        super(CostRollUpRepository.class, CostRollUp.class, String.class);
    }
}
