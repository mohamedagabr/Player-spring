package com.spring.palyer.mapper;
import com.spring.palyer.dto.PlayerDto;
import com.spring.palyer.model.Player;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring") //componentModel = "spring" معناها إن Spring هيعمل Bean للـ mapper وتقدر تعمله Inject.
public interface PlayerMapper {
    PlayerDto toDto(Player player);
    Player toEntity(PlayerDto playerDto);
}
