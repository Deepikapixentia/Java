package controlflow_jump_statements;

public class Continue4 {

	public static void main(String[] args) {

		 
		for (int j = 1; j <= 5; j++) {
			label:	for (int x = 1; x <= 5; x++) {
				for (int i = 1; i <= 5; i++) {
					if (i == 3) {
						continue label; 
// when i=3 ainapudu continue lo ki veltundi akada malli lable to 1st for ani undi kabathi adi run avutundi 						
// if label ni 2nd for ki pedite execution ni debug use chesi chudu
//	2nd lo unte i=3 ainapudu x lo ki vellindi mottam x loop tirigindi x =5 ainapudu then j=2 ayi malli start ayindi					
// apudu malli i=3 ainapudu same inka malli x = 5 ayedaka tirigidi then malli j=3 ayidi malli inka same unti j kuda 5 ayedaka						
					
					
					}

			System.out.println(i + "\t" + x + "\t" + j); 
				} 
			}
		}
	}
}
