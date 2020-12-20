
public class Message {
	private String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public static void main(String[] args) {
		Message m = new Message();
		m.setName("Prashant");
		String name = m.getName();
		System.out.println(name);
	}

}
