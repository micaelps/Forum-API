package br.com.micaelps.forum.repository;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;

import br.com.micaelps.forum.modelo.Curso;
@ActiveProfiles("test") 
@AutoConfigureTestDatabase(replace =  AutoConfigureTestDatabase.Replace.NONE)
@RunWith(SpringRunner.class)
@DataJpaTest

public class CursoRepositoryTest {
    
    @Autowired
    private CursoRepository repo;

    @Autowired
    private TestEntityManager em;

    @Test
    public void DeveriaCarregarUmCursoAoBuscarPeloNome(){
        String nomeCurso = "HTML 5";

        Curso html5 = new Curso();
        html5.setNome(nomeCurso);
        em.persist(html5);
        Curso curso = repo.findByNome(nomeCurso);
        Assert.assertNotNull(curso);
        Assert.assertEquals(nomeCurso, curso.getNome());
    }

    @Test
    public void DeveriaSalvarERecuperarAvaliacaoDoCurso(){
        Curso curso = new Curso();
        curso.setNome("Spring Boot");
        curso.setAvaliacao(4);
        Curso salvo = em.persist(curso);

        Curso encontrado = repo.findById(salvo.getId()).get();

        Assert.assertEquals(Integer.valueOf(4), encontrado.getAvaliacao());
    }
}
