package br.edu.ifmt.liberacampus;

import br.edu.ifmt.liberacampus.model.Course;
import br.edu.ifmt.liberacampus.model.Department;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(properties = {
        "spring.datasource.url=jdbc:h2:mem:liberacampus-test;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE",
        "spring.datasource.driver-class-name=org.h2.Driver",
        "spring.datasource.username=sa",
        "spring.datasource.password=",
        "spring.jpa.database-platform=org.hibernate.dialect.H2Dialect",
        "spring.jpa.hibernate.ddl-auto=create-drop",
        "spring.h2.console.enabled=false",
        "app.demo.enabled=false"
})
class LiberaCampusApplicationTests {

    @Test
    void contextLoadsAndCoursesRouteToTheirDepartments() {
        assertEquals(Department.DCOM, Course.INFORMATICA.getDepartment());
        assertEquals(Department.DINFRA, Course.EDIFICACOES.getDepartment());
        assertEquals(Department.DINFRA, Course.AGRIMENSURA.getDepartment());
        assertEquals(Department.DGH, Course.EVENTOS.getDepartment());
        assertEquals(Department.DGH, Course.SECRETARIADO.getDepartment());
        assertEquals(Department.DEEA, Course.ELETRONICA.getDepartment());
        assertEquals(Department.DEEA, Course.ELETROTECNICA.getDepartment());
    }
}
