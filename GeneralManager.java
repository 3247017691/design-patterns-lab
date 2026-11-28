 
public class GeneralManager extends Approver {
    @Override
    public void processRequest(PurchaseRequest request) {
        if(request.getAmount() > 5000){
            System.out.println("GeneralManagerapprovespurchaseorders" + request.getId() +
                    ", Amount" + request.getAmount() +
                    ", Purpose" + request.getPurpose());
        }
    }
}
