package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesQuoteConversion;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.SalesQuoteConversionRepository;

/**
 * Tests {@link SalesQuoteConversionRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class SalesQuoteConversionRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<SalesQuoteConversionRepository, SalesQuoteConversion,
                String> {

    /**
     * Creates a new instance.
     */
    SalesQuoteConversionRepository_SpringBootIT() {
        super(SalesQuoteConversionRepository.class, SalesQuoteConversion.class,
              String.class);
    }
}
