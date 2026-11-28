 
public class ProjectManager extends Approver {
    @Override
    public void processRequest(PurchaseRequest request) {
        System.out.println("Projectmanagerapprovespurchaseorders" + request.getId() +
                ", Amount" + request.getAmount() +
                ", Purpose" + request.getPurpose());
        if (nextApprover != null) {
            nextApprover.processRequest(request);
        }
    }
}
