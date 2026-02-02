//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int clientAccount = 100;
        int rechargeAmount = 200;
        int minRechargeAmountForBonus = 1000;
        int costOfOneBonus = 100;
        int bonusAmount;

        if (rechargeAmount > minRechargeAmountForBonus) {

            bonusAmount = (rechargeAmount - minRechargeAmountForBonus) / costOfOneBonus;
            clientAccount += rechargeAmount + bonusAmount;

        } else {
            bonusAmount = 0;
            clientAccount += rechargeAmount;
        }

        System.out.println("Итоговый счёт в рублях: " + clientAccount +
                "\nКоличество бонусных рублей: " + bonusAmount);
    }
}