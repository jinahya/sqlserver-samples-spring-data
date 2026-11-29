package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerSegmentation;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesCustomerSegmentation}, the
 * {@code dbo.vw_Sales_CustomerSegmentation} view of FutonManufacturing.
 * <p>
 * The id is {@link Integer}.
 *
 * @see SalesCustomerSegmentation
 */
@Repository
public interface SalesCustomerSegmentationRepository
        extends _Repository<SalesCustomerSegmentation, Integer> {

}
