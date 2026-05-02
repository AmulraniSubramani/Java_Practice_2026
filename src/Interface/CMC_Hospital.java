package Interface;

public class CMC_Hospital extends Hospital implements Us_Medical, Uk_Medical, India_Medical {

		
	//indidual methods
	@Override
	public void helpDesk() {
		System.out.println("CMC  ---- help desk");
	}
	@Override
	public void billing() {
		System.out.println("CMC---- billing ");
	}
	
	public void cmc_OwnMethod() {
		System.out.println("cmc ----own methods");
	}

	@Override
	public void medicalCertificate() {
		System.out.println("us--- medical certificate");
	}

	
	@Override
	public void cardioService() {

		System.out.println("US--- cardioservice");
	}

	@Override
	public void orthoService() {

		System.out.println("US_ortho services");

	}

	@Override
	public void dentalService() {

		System.out.println("US_dental services");
	}

	@Override
	public void dermaService() {

		System.out.println("US--- dermaServices");
	}

	@Override
	public void pysioServices() {

		System.out.println("UK_ pysio services");
	}

	@Override
	public void generalMedical() {

		System.out.println("uk--- generalservices");
	}

	@Override
	public void entService() {
		System.out.println("UK ---ent services");

	}

	@Override
	public void pedioService() {
		System.out.println("india---- pedio services");

	}

	@Override
	public void neuroService() {
		System.out.println("india----- neuro services");

	}

	@Override
	public void cosmeticService() {
		System.out.println("india ------cosmeticservices");

	}

	@Override // common method for all the interface -country
	public void emergency() {
		System.out.println("CMC -----hospital - emergency");

	}
	@Override // common method which is available in all interface
	public void covid19Test() {
		System.out.println("covid 19 ----");
		
	}

}
