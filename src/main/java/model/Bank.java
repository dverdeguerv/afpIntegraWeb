package model;

public enum Bank {
    BBVA("BBV"),
    INTERBANK("IBK"),
    SCOTIABANK("SCT"),
    BCP("BCP");

    private final String code;

    Bank(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static Bank fromString(String bankName) {
        for (Bank bank : Bank.values()) {
            if (bank.name().equalsIgnoreCase(bankName.trim())) {
                return bank;
            }
        }
        throw new IllegalArgumentException("No enum constant for bank name: " + bankName);
    }
}