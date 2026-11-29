package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesRepPerformance;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesRepPerformance}, the {@code dbo.vw_Sales_RepPerformance} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesRepPerformance
 */
@Repository
public interface SalesRepPerformanceRepository
        extends _Repository<SalesRepPerformance, String> {

}
