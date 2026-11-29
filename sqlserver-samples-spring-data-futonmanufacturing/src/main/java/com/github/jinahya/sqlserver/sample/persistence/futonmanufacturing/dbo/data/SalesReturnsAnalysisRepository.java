package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesReturnsAnalysis;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesReturnsAnalysis}, the {@code dbo.vw_Sales_ReturnsAnalysis} view
 * of FutonManufacturing.
 * <p>
 * The id is {@link Integer}.
 *
 * @see SalesReturnsAnalysis
 */
@Repository
public interface SalesReturnsAnalysisRepository
        extends _Repository<SalesReturnsAnalysis, Integer> {

}
