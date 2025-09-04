import java.util.List;
import java.util.ArrayList;

public class TurmaDao {
    public List<Aluno> load() {
        List<Aluno> listaDao = new ArrayList<Aluno>();
        listaDao.add(new Aluno("Ronnion", "1"));
        listaDao.add(new Aluno("Pedro", "2"));
        listaDao.add(new Aluno("João", "3"));
        listaDao.add(new Aluno("Maria", "4"));
        listaDao.add(new Aluno("Silvia", "5"));
        return listaDao;

    }

    public void save() {

    }

    public void update() {

    }

    public void delete() {

    }
}
