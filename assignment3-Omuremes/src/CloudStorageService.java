public class CloudStorageService extends Service
        implements PremiumFeature, Billable {

    private boolean premium;


    public CloudStorageService(String serviceName, int serviceId) {
        super(serviceName, serviceId);
        this.premium = false;
    }


    @Override
    public void performService() {
        if (!isActive()) {
            System.out.println(getServiceName() + " is inactive. Cannot access cloud storage.");
            return;
        }
        if (premium) {
            System.out.println(getServiceName() + ": Accessing premium cloud storage with extra space.");
        } else {
            System.out.println(getServiceName() + ": Accessing cloud storage.");
        }
    }

    @Override
    public void upgradeToPremium() {
        premium = true;
        System.out.println(getServiceName() + " upgraded to premium.");
    }

    @Override
    public void generateBill() {
        double amount = premium ? 29.99 : 14.99;
        System.out.println("Bill generated for " + getServiceName() + ": $" + amount);
    }
}
