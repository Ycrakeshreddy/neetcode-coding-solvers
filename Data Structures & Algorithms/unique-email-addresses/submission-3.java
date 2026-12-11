class Solution {
    public int numUniqueEmails(String[] emails) {

        HashSet<String> set = new HashSet<>();
        for(String email : emails){

            String[] part = email.split("@");

            String local = part[0];
            String domain = part[1];

            int plus = local.indexOf('+');

            if(plus != -1) {

                local = local.substring(0,plus);
            }

            local = local.replace(".","");


            String newemail = local+"@"+domain;


            set.add(newemail);

        }
        
        return set.size();
    }
}