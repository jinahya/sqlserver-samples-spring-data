package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.WorkCenterCapacity;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link WorkCenterCapacity}, the {@code dbo.vw_WorkCenterCapacity} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see WorkCenterCapacity
 */
@Repository
public interface WorkCenterCapacityRepository
        extends _Repository<WorkCenterCapacity, String> {

}
