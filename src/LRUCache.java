import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

public class LRUCache {
	
	Map<String, DBObject> dbData = new HashMap<>();
	Map<String, Queue<String>> keyListQueue = new HashMap<>();
	
	public boolean insertValue(String t1, String db, String key, String value) {
		DBObject dbObj = new DBObject();
		dbObj.dbName = db;
		dbObj.key = key; 
		dbObj.tName = t1;
		dbObj.timeStamp = LocalDateTime.now(ZoneId.of("UTC"));
		dbObj.Value = value;
		dbObj.busrstEnry = false;
		
		String dbKey = t1 + "_" + db + "_" + key;
		String dbSyncLockKey = t1+ "_" + db;
		synchronized (dbSyncLockKey) {
			if(CacheManagement.isSpaceAvailble(t1, db, value.getBytes().length)) {
				dbData.put(dbKey, dbObj);
				Queue<String> list = keyListQueue.getOrDefault(dbSyncLockKey, new LinkedList<>());
				list.add(dbKey);
			}else {
				Queue<String> list = keyListQueue.get(dbSyncLockKey);
				list.poll();
				dbData.put(dbKey, dbObj);
				list.add(dbKey);
			}
		}
		
		return true;
	}

}
