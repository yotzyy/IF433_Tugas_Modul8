package week08.adhityo.id.ac.umn;

public class Credit extends Payment {
    private int installment;
    private int maxInstallmentAmount;

    public Credit(Item item, int maxInstallmentAmount) {
        super(item);
        this.maxInstallmentAmount = maxInstallmentAmount;
        this.installment = 0;
    }
    
    public int getMaxInstallmentAmount() {
        return maxInstallmentAmount;
    }

    @Override
    public int pay() {
        if (isPaidOff) {
            return 0;
        }

        int paymentAmount = this.item.getPrice() / this.maxInstallmentAmount;
        this.installment++;

        if (this.installment == this.maxInstallmentAmount) {
            this.isPaidOff = true;
        }
        return paymentAmount;
    }

    @Override
    public int getRemainingAmount() {
        if (isPaidOff) {
            return 0;
        } else {
            int paidAmount = (this.item.getPrice() / this.maxInstallmentAmount) * this.installment;
            return this.item.getPrice() - paidAmount;
        }
    }
}