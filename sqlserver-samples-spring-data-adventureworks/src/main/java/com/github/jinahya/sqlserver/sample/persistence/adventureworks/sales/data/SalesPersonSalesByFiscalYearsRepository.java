package com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.sales.SalesPersonSalesByFiscalYears;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesPersonSalesByFiscalYears}, the
 * {@code Sales.vSalesPersonSalesByFiscalYears} view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see SalesPersonSalesByFiscalYears
 */
@Repository
public interface SalesPersonSalesByFiscalYearsRepository
        extends _Repository<SalesPersonSalesByFiscalYears, Integer> {

}
