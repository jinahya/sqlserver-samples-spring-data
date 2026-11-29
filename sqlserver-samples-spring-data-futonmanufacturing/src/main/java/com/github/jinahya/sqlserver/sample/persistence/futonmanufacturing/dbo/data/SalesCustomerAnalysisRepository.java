package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerAnalysis;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesCustomerAnalysis}, the {@code dbo.vw_Sales_CustomerAnalysis}
 * view of FutonManufacturing.
 * <p>
 * The id is {@link Integer}.
 *
 * @see SalesCustomerAnalysis
 */
@Repository
public interface SalesCustomerAnalysisRepository
        extends _Repository<SalesCustomerAnalysis, Integer> {

}
