package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        // Step 1: Create memberships

        Membership[] members = {
            new BasicMembership("Asha", 3),
            new BasicMembership("Ravi"),
            new PremiumMembership("Meera", 6),
            new PremiumMembership("Karan", 12)
        };

        for (Membership m : members) {
            System.out.println("Created: " + m.receipt());
        }

        // Step 2: Invalid membership

        try {
            new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        // Step 3: Freeze requests

        int[] index = {2, 2, 3, 0};
        int[] days = {20, 15, 30, 10};

        for (int i = 0; i < index.length; i++) {

            Membership m = members[index[i]];

            if (m instanceof Freezable) {

                Freezable f = (Freezable) m;

                try {
                    f.freeze(days[i]);

                    System.out.println(
                        m.getName() + ": frozen "
                        + days[i] + " day(s)"
                    );
                }
                catch (FreezeLimitException e) {
                    System.out.println(
                        m.getName() + ": " + e.getMessage()
                    );
                }
            }
            else {
                System.out.println(
                    m.getName()
                    + ": freezing not available for "
                    + m.type()
                );
            }
        }

        // Step 4: Summary

        double total = 0;

        for (Membership m : members) {
            total = total + m.totalFee();
        }

        System.out.println(
            "Memberships created: " + Membership.getCreated()
        );

        System.out.printf("Total fees: Rs. %.2f%n", total);
    }
}
