package collection;

public class Collection {
	private int collectionId;
	private String collectionName;
	private String collectionLocation;
	
	
	public Collection(int collectionId, String collectionName,int colectionlovcation ) {
		super();
		this.collectionId=collectionId;
		this.collectionName=collectionName;
		this.collectionLocation=collectionLocation;
	}
	
	public void setColId(int collectionId) {
		this.collectionId=collectionId;
	}
	
	public int getColId() {
		return collectionId;
	}
	
	public void setColname(String collectionName) {
		this.collectionName=collectionName;
	}

	public String getColName() {
		return collectionName;
	}
	
	public void setColLoc(String location) {
		this.collectionLocation=location;
	}
	public String setColLoc() {
		return collectionLocation;
	}
	
	@Override
	public String toString() {
		return "Collection [collectionId : "+ collectionId + " collectionName : " + collectionName + "collectionLocation : " + collectionLocation + " " ;
		
	}
	
	
	
}
