package es.ies.puerto.centroplus.adapters.mapper;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import es.ies.puerto.centroplus.adapters.out.persistencia.incidencia.IncidenciaJpaEntity;
import es.ies.puerto.centroplus.domain.model.Incidencia;
/**
 * Verificación de las conversiones realizadas por el mapper de incidencias
 * @author jreyper
 * @version 1.0.0
 */
class IncidenciaMapperTest {
    private IncidenciaMapper mapper = Mappers.getMapper(IncidenciaMapper.class);
    /**
     * Comprueba la transformación desde entidad JPA a modelo de dominio
     */
    @Test
    void toDomainDebeMapearCorrectamente() {
        IncidenciaJpaEntity entity = new IncidenciaJpaEntity();
        entity.setId(1L);
        entity.setAsunto("Gotera");
        Incidencia domain = mapper.toDomain(entity);
        assertNotNull(domain);
        assertEquals(entity.getId(), domain.getId());
        assertEquals(entity.getAsunto(), domain.getAsunto());
    }
    /**
     * Comprueba la conversión desde el modelo de dominio a entidad JPA
     */
    @Test
    void toEntityDebeMapearCorrectamente() {
        Incidencia domain = new Incidencia(1L, 1L, "Gotera", "Hay una gotera", "2024-06-08", "ABIERTA");
        IncidenciaJpaEntity entity = mapper.toEntity(domain);
        assertNotNull(entity);
        assertEquals(domain.getId(), entity.getId());
        assertEquals(domain.getAsunto(), entity.getAsunto());
    }
}