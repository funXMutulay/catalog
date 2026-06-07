package org.nioun.essentials.service.mapper;

import javax.annotation.Generated;
import org.nioun.essentials.dal.entity.Area;
import org.nioun.essentials.service.dto.AreaDTO;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-07T20:05:09+0000",
    comments = "version: 1.3.1.Final, compiler: Eclipse JDT (IDE) 3.46.0.v20260407-0427, environment: Java 21.0.10 (Eclipse Adoptium)"
)
public class AreaDTOMapperImpl implements AreaDTOMapper {

    @Override
    public AreaDTO areaToAreaDto(Area area) {
        if ( area == null ) {
            return null;
        }

        AreaDTO areaDTO = new AreaDTO();

        if ( area.getId() != null ) {
            areaDTO.setId( String.valueOf( area.getId() ) );
        }
        areaDTO.setName( area.getName() );

        return areaDTO;
    }
}
