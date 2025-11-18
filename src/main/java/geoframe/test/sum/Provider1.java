package geoframe.test.sum;

import oms3.annotations.Author;
import oms3.annotations.Description;
import oms3.annotations.Execute;
import oms3.annotations.In;
import oms3.annotations.License;
import oms3.annotations.Out;

@Description("Testo se posso passare come connessione qlc oggetto, questo fornisce il primo")
@Author(name = "Daniele Andreis")
@License("General Public License Version 3 (GPLv3)")
public class Provider1 {
	@Description("Primo addendo da settare come parametro")
	@In
	public double a;
	@Out
	public double aOut;
	@Execute
	public void process() throws Exception {
		aOut =a;
	}
}



