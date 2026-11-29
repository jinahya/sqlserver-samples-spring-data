package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ScrapReason;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link ScrapReason}, the {@code Production.ScrapReason} table of
 * AdventureWorks.
 * <p>
 * The id is {@link Long}.
 *
 * @see ScrapReason
 */
@Repository
public interface ScrapReasonRepository
        extends _Repository<ScrapReason, Long> {

}
