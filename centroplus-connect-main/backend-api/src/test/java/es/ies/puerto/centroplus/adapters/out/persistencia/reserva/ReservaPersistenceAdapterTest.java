package es.ies.puerto.centroplus.adapters.out.persistencia.reserva;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import es.ies.puerto.centroplus.adapters.mapper.ReservaMapper;
import es.ies.puerto.centroplus.domain.model.Reserva;
/**
 * Verificación del adaptador encargado de la persistencia de reservas
 * @author jreyper
 * @version 1.0.0
 */
class ReservaPersistenceAdapterTest {
    private ReservaJpaRepository reservaJpaRepository;
    private ReservaMapper reservaMapper;
    private ReservaPersistenceAdapter reservaPersistenceAdapter;
    /**
     * Inicializa los recursos necesarios antes de cada prueba
     */
    @BeforeEach
    void setUp() {
        reservaJpaRepository = mock(ReservaJpaRepository.class);
        reservaMapper = mock(ReservaMapper.class);
        reservaPersistenceAdapter = new ReservaPersistenceAdapter(reservaJpaRepository, reservaMapper);
    }
    /**
     * Comprueba la recuperación completa de reservas almacenadas
     */
    @Test
    void findAllDebeDevolverReservas() {
        ReservaJpaEntity entity = new ReservaJpaEntity();
        Reserva domain = new Reserva();
        when(reservaJpaRepository.findAll()).thenReturn(List.of(entity));
        when(reservaMapper.toDomain(entity)).thenReturn(domain);
        List<Reserva> resultado = reservaPersistenceAdapter.findAll();
        assertEquals(1, resultado.size());
        verify(reservaJpaRepository, times(1)).findAll();
        verify(reservaMapper, times(1)).toDomain(entity);
    }
    /**
     * Verifica la búsqueda de una reserva existente por identificador
     */
    @Test
    void findByIdDebeDevolverReservaSiExiste() {
        ReservaJpaEntity entity = new ReservaJpaEntity();
        Reserva domain = new Reserva();
        when(reservaJpaRepository.findById(1L)).thenReturn(Optional.of(entity));
        when(reservaMapper.toDomain(entity)).thenReturn(domain);
        Optional<Reserva> resultado = reservaPersistenceAdapter.findById(1L);
        assertTrue(resultado.isPresent());
        verify(reservaJpaRepository, times(1)).findById(1L);
        verify(reservaMapper, times(1)).toDomain(entity);
    }
    /**
     * Comprueba el almacenamiento correcto de una reserva
     */
    @Test
    void saveDebeGuardarReserva() {
        Reserva domain = new Reserva();
        ReservaJpaEntity entity = new ReservaJpaEntity();
        when(reservaMapper.toEntity(domain)).thenReturn(entity);
        when(reservaJpaRepository.save(entity)).thenReturn(entity);
        when(reservaMapper.toDomain(entity)).thenReturn(domain);
        Reserva resultado = reservaPersistenceAdapter.save(domain);
        assertNotNull(resultado);
        verify(reservaJpaRepository, times(1)).save(entity);
        verify(reservaMapper, times(1)).toEntity(domain);
        verify(reservaMapper, times(1)).toDomain(entity);
    }
    /**
     * Verifica la existencia de una reserva mediante su identificador
     */
    @Test
    void existsByIdDebeDevolverTrueSiExiste() {
        when(reservaJpaRepository.existsById(1L)).thenReturn(true);
        assertTrue(reservaPersistenceAdapter.existsById(1L));
        verify(reservaJpaRepository, times(1)).existsById(1L);
    }
    /**
     * Comprueba que la eliminación se delega correctamente al repositorio
     */
    @Test
    void deleteByIdDebeLlamarAlRepositorio() {
        reservaPersistenceAdapter.deleteById(1L);
        verify(reservaJpaRepository, times(1)).deleteById(1L);
    }
}