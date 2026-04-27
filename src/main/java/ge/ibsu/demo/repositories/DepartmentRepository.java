package ge.ibsu.demo.repositories;

import ge.ibsu.demo.entities.Department;
import ge.ibsu.demo.dto.DepartmentDetailDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query("SELECT d FROM Department d JOIN FETCH d.employees")
    List<Department> findAllWithEmployees();

    @Query("SELECT new ge.ibsu.demo.dto.DepartmentDetailDTO(d.name, CONCAT(e.firstName, ' ', e.lastName), c.name, l.city, l.streetAddress) " +
           "FROM Department d " +
           "LEFT JOIN d.manager e " +
           "LEFT JOIN d.location l " +
           "LEFT JOIN l.country c " +
           "WHERE (:country IS NULL OR c.name = :country) AND (:city IS NULL OR l.city = :city)")
    List<DepartmentDetailDTO> findDepartmentDetails(@Param("country") String country, @Param("city") String city);

}