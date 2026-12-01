package Tutorial;

public class Task {

	public Task(String text) {
		this.text = text;
		id = id_counter ++;
	}
	
	static int id_counter = 1;
	
	public String text;
	public boolean completed = false;
	public int id;
	
}
