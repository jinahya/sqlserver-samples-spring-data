package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesProductPerformance;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesProductPerformance}, the {@code dbo.vw_Sales_ProductPerformance}
 * view of FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesProductPerformance
 */
@Repository
public interface SalesProductPerformanceRepository
        extends _Repository<SalesProductPerformance, String> {

}
