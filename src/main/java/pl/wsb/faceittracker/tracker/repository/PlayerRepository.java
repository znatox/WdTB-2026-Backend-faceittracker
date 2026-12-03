
package pl.wsb.faceittracker.tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.faceittracker.tracker.entity.Player;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    @Query("""
           select distinct p
           from PlayerMatchStat s
           join s.player p
           where s.kills >= :minKills
           """)
    List<Player> findPlayersWithMinKills(@Param("minKills") Integer minKills);
}
