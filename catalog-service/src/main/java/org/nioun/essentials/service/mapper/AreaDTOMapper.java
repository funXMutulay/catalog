package org.nioun.essentials.service.mapper;
import org.nioun.essentials.dal.entity.Area;
import org.nioun.essentials.service.dto.AreaDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
@Mapper
public interface AreaDTOMapper {
    AreaDTOMapper INSTANCE = Mappers.getMapper(AreaDTOMapper.class);
    AreaDTO areaToAreaDto(Area area);
}
