/*
 * 468. Validate IP Address
 * Difficulty: Medium
 * Topics: String
 * Problem: https://leetcode.com/problems/validate-ip-address/
 * Accepted: 2026-10-28 | Runtime: 1 ms | Memory: 42.7 MB
 */

class Solution {
    public String validIPAddress(String queryIP) {

        String[] ip;

        if (queryIP.contains(".")) {
            ip = queryIP.split("\\.", -1);

            if (checkIPv4(ip)) {
                return "IPv4";
            }
        } else if (queryIP.contains(":")) {
            ip = queryIP.split(":", -1);

            if (checkIPv6(ip)) {
                return "IPv6";
            }
        }

        return "Neither";
    }

    private boolean checkIPv4(String[] ip) {
    if (ip.length != 4) {
        return false;
    }

    for (String part : ip) {
        if (part.isEmpty() || part.length() > 3) {
            return false;
        }

        for (char c : part.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }

        if (part.length() > 1 && part.startsWith("0")) {
            return false;
        }

        int num = Integer.parseInt(part);

        if (num > 255) {
            return false;
        }
    }

    return true;
}

    private boolean checkIPv6(String[] ip) {
        if (ip.length != 8) {
            return false;
        }

        for (String part : ip) {
            if (part.length() < 1 || part.length() > 4) {
                return false;
            }

            for (char c : part.toCharArray()) {
                if (!Character.isDigit(c)
                        && !(c >= 'a' && c <= 'f')
                        && !(c >= 'A' && c <= 'F')) {
                    return false;
                }
            }
        }

        return true;
    }
}
