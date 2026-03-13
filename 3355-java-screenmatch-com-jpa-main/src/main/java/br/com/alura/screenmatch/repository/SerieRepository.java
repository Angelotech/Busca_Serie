package br.com.alura.screenmatch.repository;

import br.com.alura.screenmatch.model.Categoria;
import br.com.alura.screenmatch.model.Episodio;
import br.com.alura.screenmatch.model.Serie;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;


public interface SerieRepository extends JpaRepository<Serie, Long> {
    /*Derived queries*/

    Optional<Serie> findByTituloContainingIgnoreCase(String nomeSerie);

    List<Serie> findByatoresContainingIgnoreCaseAndAvaliacaoGreaterThanEqual(String nomeAtor, Double avaliacao);

    List<Serie> findTop5ByOrderByAvaliacaoDesc();

    List<Serie> findByGenero(Categoria categoria);

    List<Serie> findBytotalTemporadasLessThanEqualAndAvaliacaoGreaterThanEqual(int numeroTemporada, double avaliacao);

    @Query("select s from Serie s WHERE s.totalTemporadas <= :numeroTemporada AND s.avaliacao >= :avaliacao")
    List<Serie> SeriesPorTemAva(int numeroTemporada, double avaliacao);

    @Query("select e from Serie s JOIN s.episodios e WHERE e.titulo ILIKE %:trechoEpisodio%")
    List<Episodio> episodiosPorTrecho(String trechoEpisodio);

    @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE s = :serieEp ORDER BY e.avaliacao DESC LIMIT 5")
    List<Episodio> EpisodiosTop(Serie serieEp);

    @Query("SELECT e FROM Serie s JOIN s.episodios e WHERE s = :serie AND YEAR(e.dataLancamento) >= :ano")
    List<Episodio> EpisodiosAno(Serie serie, int ano);
}
