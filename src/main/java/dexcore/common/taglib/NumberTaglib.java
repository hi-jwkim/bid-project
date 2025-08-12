package dexcore.common.taglib;

public class NumberTaglib {

	public static String progress(int _x, int _total, int _ratio){
		double prg = (Double.parseDouble(String.valueOf(_x)) / Double.parseDouble(String.valueOf(_total))) * _ratio;
		return String.valueOf(Math.round(prg));
	}
	
}
