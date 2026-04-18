package colorbook;

public enum Background {
	
	BLACK_BACKGROUND("\u001B[40m"),
	GREEN_BACKGROUND("\u001B[42m"),
	YELLOW_BACKGROUND("\u001B[43m"),
	BLUE_BACKGROUND("\u001B[44m"),
	PURPLE_BACKGROUND("\u001B[45m"),
	CYAN_BACKGROUND("\u001B[46m"),
	WHITE_BACKGROUND("\u001B[47m"),
	RED_BACKGROUND("\u001B[41m"),
	NO_BACKGROUND("");
	
	private String colorCode;
	
	private Background(String colorCode) {
		this.colorCode = colorCode;
	}
	
	public String color() {
		return this.colorCode;
	}
}
