class Solution {
    public int numUniqueEmails(String[] emails) {
        
        Set<String> uniqueEmails = new HashSet<>();
        for (String email: emails) {
            String[] all = email.split("@");
            if (all.length <= 1) continue;
            String local = all[0];
            String domain = all[1];
            String strippedLocal = getStrippedLocal(local);
            if (strippedLocal.length() == 0) continue;
            uniqueEmails.add(strippedLocal + "@" + domain);
            System.out.println("Unique Emails: " + uniqueEmails);
        }
        return uniqueEmails.size();
    }

    public String getStrippedLocal(String local) {
        
        String stripped = local;
        if (local.contains(".")) {
            stripped = stripped.replaceAll("\\.", "");
        }
        if (stripped.contains("+")) {
            stripped = stripped.split("\\+")[0];
        }
        return stripped;
    }
}