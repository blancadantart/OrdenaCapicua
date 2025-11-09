package capicua;

public class ordenaCapicua {
	public void ordena(int[]data) {
		int dest=data.length-1;
		for(int i=data.length/2-1;i>=0;i--) {
			data[dest--]=data[i];
			data[dest--]=data[i];
		}
	}

}
