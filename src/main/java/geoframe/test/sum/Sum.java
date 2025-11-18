package geoframe.test.sum;

import oms3.annotations.Execute;
import oms3.annotations.In;

public class Sum {
	@In
	public double a = 0;
	@In
	public double b = 0;
    @Execute
	public void process() throws Exception {
		double c = a+b;
		System.out.println(" "+c);
	}
}
