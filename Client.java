/**
 * @author Mr.M
 * @version 1.0
 * @description TODO
 * @date 2025/9/7 17:29
 */
public class Client {
    public static void main(String[] args) {
 
        Approver projectManager = new ProjectManager();
        Approver departmentManager = new DepartmentManager();
        Approver generalManager = new GeneralManager();

 
        projectManager.setNextApprover(departmentManager);
        departmentManager.setNextApprover(generalManager);

 
        PurchaseRequest request1 = new PurchaseRequest(1, 800, "Purchase ofofficesupplies");
        PurchaseRequest request2 = new PurchaseRequest(2, 3500, "Purchase ofservers");
        PurchaseRequest request3 = new PurchaseRequest(3, 10000, "Purchase ofnewequipment");

 
//        projectManager.processRequest(request1);
//        projectManager.processRequest(request2);
        projectManager.processRequest(request3);
    }
}
