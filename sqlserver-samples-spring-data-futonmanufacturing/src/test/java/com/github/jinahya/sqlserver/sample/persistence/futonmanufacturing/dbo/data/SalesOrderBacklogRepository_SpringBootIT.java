package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesOrderBacklog;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesOrderBacklogRepository;

/**
 * Tests {@link SalesOrderBacklogRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesOrderBacklogRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesOrderBacklogRepository, SalesOrderBacklog, String> {

    /**
     * Creates a new instance.
     */
    SalesOrderBacklogRepository_SpringBootIT() {
        super(SalesOrderBacklogRepository.class, SalesOrderBacklog.class, String.class);
    }
}
