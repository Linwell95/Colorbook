package colorbook;

public class test {

	public static void main(String[] args) {
		
		System.out.println("Hallo");
		Colorbook.println("Hallo",Colors.GREEN,Background.WHITE_BACKGROUND);
		Colorbook.println("Hallo zwei",Colors.BLUE,Background.BLACK_BACKGROUND);
		Colorbook.println("Hallo");
		Colorbook.println("Hello World!", Colors.CYAN, Background.CYAN_BACKGROUND);
		
	}
}
