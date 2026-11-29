package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesOrderBacklog;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesOrderBacklog}, the {@code dbo.vw_SalesOrderBacklog} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesOrderBacklog
 */
@Repository
public interface SalesOrderBacklogRepository
        extends _Repository<SalesOrderBacklog, String> {

}
