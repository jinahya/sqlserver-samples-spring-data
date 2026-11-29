package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.ReturnReason;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.ReturnReasonRepository;

/**
 * Tests {@link ReturnReasonRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class ReturnReasonRepository_SpringBootIT
        extends _Repository_SpringBootIT<ReturnReasonRepository, ReturnReason, Integer> {

    /**
     * Creates a new instance.
     */
    ReturnReasonRepository_SpringBootIT() {
        super(ReturnReasonRepository.class, ReturnReason.class, Integer.class);
    }
}
