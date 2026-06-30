import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;


public class CacheManagement {
	
	private static Map<String, Integer> tMemoryLimitConfig = new HashMap<>() {{
		put("t1", 200);
		put("t3", 300);
		put("t1", 500);
	}};
	private static Map<String, Integer> dMemoryLimitConfig = new HashMap<>() {{
		put("d1", 200);
		put("d2", 200);
		put("d3", 200);
	}};
	
	private static Map<String, DBMetaData> memoryUsase = new ConcurrentHashMap<>();
	private static Map<String, Integer > currentMemoryUsages = new HashMap<String, Integer>();
	private static Map<String, Integer> currentDBUsages = new HashMap<String, Integer>();
	
	
	
	
	private static volatile int totalUsages = 0;
	
	// 1CPU -> 50
	private static boolean createDB(final String ta, final String db, int cpu) {
		
		/**
		 * T1 -> DB1
		 */
		
		if(dMemoryLimitConfig.containsKey(db)) {
			int memoryRequired = cpu * 50;
			int allocatedValue = dMemoryLimitConfig.get(db);
			int currentSpace = currentDBUsages.getOrDefault(db, 0);
			if(allocatedValue - currentSpace < memoryRequired) {
				return false;
			}else {
				synchronized (db) {
					if(allocatedValue - currentSpace < memoryRequired) {
						currentDBUsages.put(db, currentSpace + memoryRequired);
						totalUsages = totalUsages + memoryRequired;
						memoryUsase.put(ta+"_"+db, new DBMetaData(currentSpace+memoryRequired));
						return true;
					}else
						return false;
					
				}
				
			}
		}
		
		if(tMemoryLimitConfig.containsKey(ta)) {
			
			int memoryRequired = cpu * 50;
			int allocatedValue = tMemoryLimitConfig.get(db);
			int currentSpace = currentMemoryUsages.getOrDefault(db, 0);
			if(allocatedValue - currentSpace < memoryRequired) {
				return false;
			}else {
				synchronized (db) {
					if(allocatedValue - currentSpace < memoryRequired) {
						currentMemoryUsages.put(db, currentSpace + memoryRequired);
						totalUsages = totalUsages + memoryRequired;
						return true;
					}else
						return false;
					
				}
				
			}
		}
		
		int memoryRequired = cpu * 50;
		int allocatedValue = 200;
		int currentSpace = currentDBUsages.getOrDefault(db, 0);
		if(allocatedValue - currentSpace < memoryRequired) {
			return false;
		}else {
			synchronized (db) {
				if(allocatedValue - currentSpace < memoryRequired) {
					currentDBUsages.put(db, currentSpace + memoryRequired);
					totalUsages = totalUsages + memoryRequired;
					return true;
				}else
					return false;
				
			}
			
		}
		
	}

	public static boolean isSpaceAvailble(String t1, String db, int length) {
		DBMetaData obj = memoryUsase.get(t1+"_"+db);
		if(obj.allocatedValue > obj.currentUsage + length) {
			obj.currentUsage += length;
			return true;
		}else {
			return false;
		}
		
	}

}
