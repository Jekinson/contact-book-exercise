package com.epam.rd.contactbook;

public class Contact {
    private String contactName;
    private ContactInfo phoneNumber;
    private Email [] email;
    private Social [] social;

    public Contact(String contactName) {
        this.contactName = contactName;
        email = new Email[3];
        social = new Social[5];
    }

    private class NameContactInfo implements ContactInfo{
        @Override
        public String getTitle() {
            return "Name";
        }

        @Override
        public String getValue() {
            return contactName;
        }
    }
    public static class Email implements ContactInfo{
        private String localPart;
        private String domain;

        public Email(String localPart, String domain) {
            this.localPart = localPart;
            this.domain = domain;
        }

        @Override
        public String getTitle() {
            return "Email";
        }

        @Override
        public String getValue() {
            return localPart + "@" + domain;
        }
    }

    public static class Social implements ContactInfo{
        private String title;
        private String id;

        Social(String id){
            this.id = id;
        }
        @Override
        public String getTitle() {
            return title;
        }

        @Override
        public String getValue() {
            return id;
        }
    }

    public void rename(String newName) {
        if (newName != null && !newName.equals("")){
            contactName = newName;
        }
    }

    public Email addEmail(String localPart, String domain) {
        for (int i = 0; i < email.length; i++) {
            if (email[i] == null){
                email[i] = new Email(localPart, domain);
                return email[i];
            }
        }
        return null;
    }


    public Email addEpamEmail(String firstname, String lastname) {
        for (int i = 0; i < email.length; i++) {
            if (email[i] == null){
                email[i] = new Email(firstname,lastname){
                    @Override
                    public String getTitle() {
                        return "Epam Email";
                    }

                    @Override
                    public String getValue() {
                        return firstname + "_" + lastname + "@epam.com";
                    }
                };
                return email[i];
            }
        }
        return null;
    }

    public ContactInfo addPhoneNumber(int code, String number) {
        if (phoneNumber == null) {
            phoneNumber  = new ContactInfo() {
                @Override
                public String getTitle() {
                    return "Tel";
                }

                @Override
                public String getValue() {
                    return "+" + code + " " + number;
                }
            };
            return phoneNumber;
        }
        return null;
    }

    public Social addTwitter(String twitterId) {
        for (int i = 0; i < social.length; i++) {
            if (social[i] == null){
                social[i] = new Social(twitterId);
                social[i].title = "Twitter";
                return social[i];
            }
        }
        return null;
    }

    public Social addInstagram(String instagramId) {
        for (int i = 0; i < social.length; i++) {
            if (social[i] == null){
                social[i] = new Social(instagramId);
                social[i].title = "Instagram";
                return social[i];
            }
        }
        return null;
    }

    public Social addSocialMedia(String title, String id) {
        for (int i = 0; i < social.length; i++) {
            if (social[i] == null){
                social[i] = new Social(id);
                social[i].title = title;
                return social[i];
            }
        }
        return null;
    }
    private int getNumberElementsEmail(){
        int count = 0;
        for (Email email1 : email) {
            if (email1 != null){
                count++;
            }
        }
        return count;
    }

    private int getNumberElementsSocial(){
        int count = 0;
        for (Social social : social) {
            if (social != null){
                count++;
            }
        }
        return count;
    }

    public ContactInfo[] getInfo() {
        int capacity = 1;
        if (phoneNumber != null){
            capacity++;
        }
        capacity += getNumberElementsEmail() + getNumberElementsSocial();
        ContactInfo[] contactInfos = new ContactInfo[capacity];
        contactInfos[0] = new NameContactInfo();
        int tempIndex = 1;
        if (phoneNumber != null){
            contactInfos[1] = phoneNumber;
            tempIndex++;
        }
        for (int i = tempIndex, j = 0; j < email.length;  j++) {
            if (email[j]!=null){
                contactInfos[i++] = email[j];
                tempIndex++;
            }
        }
        for (int i = tempIndex, j = 0; j < social.length;  j++) {
            if (social[j]!=null){
                contactInfos[i++] = social[j];
            }
        }
        return contactInfos;
    }

}