package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {
}
