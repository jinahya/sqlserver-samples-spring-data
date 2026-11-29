package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesQuoteConversion;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesQuoteConversion}, the {@code dbo.vw_Sales_QuoteConversion} view
 * of FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesQuoteConversion
 */
@Repository
public interface SalesQuoteConversionRepository
        extends _Repository<SalesQuoteConversion, String> {

}
