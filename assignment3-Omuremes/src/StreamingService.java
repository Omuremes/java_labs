public class StreamingService extends Service
        implements PremiumFeature {

    private boolean premium;


    public StreamingService(String serviceName, int serviceId) {
        super(serviceName, serviceId);
        this.premium = false;
    }


    @Override
    public void performService() {
        if (!isActive()) {
            System.out.println(getServiceName() + " is inactive. Cannot stream content.");
            return;
        }
        if (premium) {
            System.out.println(getServiceName() + ": Streaming premium content in 4K.");
        } else {
            System.out.println(getServiceName() + ": Streaming standard content.");
        }
    }

    @Override
    public void upgradeToPremium() {
        premium = true;
        System.out.println(getServiceName() + " upgraded to premium.");
    }
}
