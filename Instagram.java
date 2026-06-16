class Instagram {

    // Private inner class
    private class UserAccount {
        private String password;

        // Setter → to set/update the password
        public void setPassword(String password) {
            this.password = password;
        }

        // Getter → to read/access the private password
        public String getPassword() {
            return this.password;
        }
    }

    private UserAccount account = new UserAccount();

    // Public method to set password
    public void createPassword(String pass) {
        account.setPassword(pass);
    }

    // Public method to show password
    public void displayPassword() {
        System.out.println("Your Instagram password is: " + account.getPassword());
    }

    public static void main(String[] args) {
        Instagram insta = new Instagram();

        // Setting password using setter
        insta.createPassword("insta@123");

        // Getting password using getter
        insta.displayPassword();
    }
}
