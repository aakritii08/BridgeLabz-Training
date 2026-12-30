
package com.capgemini.training.methods.level3practiceprograms;

/**
 * Generates ten unique six-digit OTPs using arrays.
 *
 * @author Aakriti
 * @since 27-12-2026
 */

import java.util.Arrays;

public class UniqueOTPGenerator {

    public static int generateOTP() {

        return (int) (Math.random() * 900000) + 100000;
    }

    public static boolean areOTPsUnique(int[] otps) {

        for (int i = 0; i < otps.length; i++) {

            for (int j = i + 1; j < otps.length; j++) {

                if (otps[i] == otps[j]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] otps = new int[10];

        for (int i = 0; i < otps.length; i++) {

            int otp;

            do {
                otp = generateOTP();
            } while (containsOTP(otps, i, otp));

            otps[i] = otp;
        }

        System.out.println("Generated OTPs:");
        System.out.println(Arrays.toString(otps));

        System.out.println("All OTPs are unique: "
                + areOTPsUnique(otps));
    }

    public static boolean containsOTP(int[] otps, int length, int otp) {

        for (int i = 0; i < length; i++) {

            if (otps[i] == otp) {
                return true;
            }
        }

        return false;
    }
}
