class employee{
    int empno;
    String empname;

    void calSalary(){
        System.out.println("Calculate employee salary");
    }
}
public class full_tTimeEmp extends employee{
    int basic,hra,da,pf,gross,netpay;

    full_tTimeEmp(int basic,int hra){
        basic=10000;
        hra=200
    }
    void calSalary(){
        gross=basic+hra+da;
        netpay=gross-pf;
    }
    public static void main(String[] args) {
        employee emp=new full_tTimeEmp();
    }
}
