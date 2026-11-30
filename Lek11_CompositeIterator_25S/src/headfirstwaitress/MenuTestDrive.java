package headfirstwaitress;

public class MenuTestDrive {

	public static void main(String[] args) {
		PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
		DinerMenu dinerMenu = new DinerMenu();
		
		Waitress waitress = new Waitress(pancakeHouseMenu, dinerMenu);
		waitress.printMenu();

//		for (MenuItem mi: pancakeHouseMenu){
//			System.out.println(mi.getName());
//		}
//
//		for (MenuItem mi: dinerMenu){
//			System.out.println(mi.getName());
//		}

	}

}
