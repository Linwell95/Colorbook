package colorbook;

public class Colorbook {

	public static void print(String text, Colors color, Background background) {
		System.out.print(background.color() + color.color() + text + Colors.RESET.color());
	}
	
	public static void print(String text, Colors color) {
		print(text, color, Background.NO_BACKGROUND);
	}
	
	public static void print(String text) {
		print(text, Colors.NOCOLOR, Background.NO_BACKGROUND);
	}
	
	public static void println(String text, Colors color, Background background) {
		System.out.println(background.color() + color.color() + text + Colors.RESET.color());
	}
	
	public static void println(String text, Colors color) {
		println(text, color, Background.NO_BACKGROUND);
	}
	
	public static void println(String text) {
		println(text, Colors.NOCOLOR, Background.NO_BACKGROUND);
	}
	
}
