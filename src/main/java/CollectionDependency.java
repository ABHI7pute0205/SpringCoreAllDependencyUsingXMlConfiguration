import java.util.List;

public class CollectionDependency {

	private List<String> names;
//	collection dependency madhe eith setNames madhe je set"Names" aahe na he bean , 
//	<property name="names" he same pahije
	
	public void setNames(List<String> names) {
		this.names=names;
	}
	
	public void showNames() {
		names.forEach((n)->System.out.println(n));
	}
	
}
