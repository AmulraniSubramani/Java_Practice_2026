package Interface;

public class TestHospital {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CMC_Hospital cmc= new CMC_Hospital();
		
		cmc.cardioService();
		cmc.cmc_OwnMethod();
		cmc.cosmeticService();
		cmc.dentalService();
		cmc.emergency();
		cmc.entService();
		cmc.dermaService();
		cmc.billing();
		cmc.helpDesk();
		cmc.medicalCertificate();
		UNHG.pandemicAnnouncement();
		System.out.println("us min fees ---" + Us_Medical.min_fees);
		Us_Medical.medicalEquipment();
		
		//top casting
		System.out.println("---------------top casting -----------");
		Us_Medical us= new CMC_Hospital();
		us.cardioService();
		us.dentalService();
		us.dermaService();
		us.emergency();
		
		//down casting not applicable or not available
		
		
	}

}
