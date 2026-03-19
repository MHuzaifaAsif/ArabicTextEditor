package DAL;

import java.util.List;

public interface IFacadeDAO extends IEditorDBDAO {
	
	List<String> searchKeyword(String keyword);
}
