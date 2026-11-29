package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductModelCatalogDescription;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data.ProductModelCatalogDescriptionRepository;

/**
 * Tests {@link ProductModelCatalogDescriptionRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class ProductModelCatalogDescriptionRepository_SpringBootIT
        extends _Repository_SpringBootIT<ProductModelCatalogDescriptionRepository,
        ProductModelCatalogDescription, Integer> {

    /**
     * Creates a new instance.
     */
    ProductModelCatalogDescriptionRepository_SpringBootIT() {
        super(ProductModelCatalogDescriptionRepository.class,
              ProductModelCatalogDescription.class,
              Integer.class);
    }
}
