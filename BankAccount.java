class BankAccount{
    public String bankName;
    public long accountNumber;
    public String ifscCode;
    public double savings =10000.0;
    public BankAccount(){
        this.bankName= "PNB bank";
        this.accountNumber= 123456789012L;
        this.ifscCode="SBIN0001234";
    }
}
public class Main {
  public static void main(String[] args){
        BankAccount obj = new BankAccount();
        System.out.println("Bank Name      : " + obj.bankName);
        System.out.println("Account Number : " + obj.accountNumber);
        System.out.println("IFSC Code      : " + obj.ifscCode);
        System.out.println("Savings Amount : " + obj.savings);
    }
}