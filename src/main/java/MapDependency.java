import java.util.Map;
import java.util.Set;

public class MapDependency {

	private Map<Integer,String> map;
	public void setMaps(Map<Integer,String>map) {
		this.map=map;
	}
	
	public void showMapsData() {
		Set<Map.Entry<Integer,String>> set = map.entrySet();
		System.out.println("_______________________");
		for(Map.Entry<Integer, String> m:set) {
			System.out.println(m.getKey()+"\t\t"+m.getValue());
		}
	}
}
