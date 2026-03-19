package BLL;

import java.util.List;

public interface IFacadeBO extends IEditorBO {

	List<String> searchKeyword(String keyword);
}
