class Bank 
{
    // Private fields
    private long mobile;
    private long Account_num;
    private long Adhar_num;
    private String pan_num;
    private double Amount;
    private int pin;

    // Constructor (fixed: removed void)
    void Bank(long mobile, long Account_num, long Adhar_num, String pan_num, double Amount, int pin) {
        this.mobile = mobile;
        this.Account_num = Account_num;
        this.Adhar_num = Adhar_num;
        this.pan_num = pan_num;
        this.Amount = Amount;
        this.pin = pin;
    }

    // -------------------------
    // GETTER Methods
    // -------------------------
    public long getMobile() {
        return mobile;
    }

    public long getAccount_num() {
        return Account_num;
    }

    public long getAdhar_num() {
        return Adhar_num;
    }

    public String getPan_num() {
        return pan_num;
    }

    public double getAmount() {
        return Amount;
    }

    public int getPin() {
        return pin;
    }

    // -------------------------
    // SETTER Methods
    // -------------------------
    public void setMobile(long mobile) {
        this.mobile = mobile;
    }

    public void setAccount_num(long Account_num) {
        this.Account_num = Account_num;
    }

    public void setAdhar_num(long Adhar_num) {
        this.Adhar_num = Adhar_num;
    }

    public void setPan_num(String pan_num) {
        this.pan_num = pan_num;
    }

    public void setAmount(double Amount) {
        this.Amount = Amount;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Mobile Number: " + mobile);
        System.out.println("Account Number: " + Account_num);
        System.out.println("Adhar Number: " + Adhar_num);
        System.out.println("PAN Number: " + pan_num);
        System.out.println("Amount: " + Amount);
        System.out.println("PIN: " + pin);
    }   
}
