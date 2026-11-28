 
public class DepartmentManager extends Approver {
    @Override
    public void processRequest(PurchaseRequest request) {
        if (request.getAmount() > 1000 ) {
            System.out.println("Departmentalmanagersapprovepurchaseorders" + request.getId() +
                    ", Amount" + request.getAmount() +
                    ", Purpose" + request.getPurpose());
        }
        if (nextApprover != null) {
            nextApprover.processRequest(request);
        }
    }
}
