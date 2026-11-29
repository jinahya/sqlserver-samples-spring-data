package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.production.ProductAndDescriptionId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductAndDescription;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link ProductAndDescription}, the {@code Production.vProductAndDescription}
 * view of AdventureWorks.
 * <p>
 * The id is {@link ProductAndDescriptionId}, upstream's id class, which the entity names with
 * {@code @IdClass}.
 *
 * @see ProductAndDescription
 */
@Repository
public interface ProductAndDescriptionRepository
        extends _Repository<ProductAndDescription, ProductAndDescriptionId> {

}
