package ITSD.Entity;

public enum PayCategory {
    Unknown,
    Hourly,
    Salary;

    public static PayCategory fromString(String s) {
        for (PayCategory pc : PayCategory.values())
            if (pc.toString().equalsIgnoreCase(s))
                return pc;
        return null;
    }

    public static PayCategory fromInteger(int n) {
        switch (n) {
        case 1:
            return Hourly;
        case 2:
            return Salary;
        }
        return null;
    }
}
