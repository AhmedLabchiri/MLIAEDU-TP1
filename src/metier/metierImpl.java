package metier;
import dao.idao;
public class metierImpl implements imetier{
    private idao dao;
    public void setDao(idao dao){
        this.dao=dao;
    }
    @Override
    public double calcul(){
        return dao.getValue()*2;
    }


}
