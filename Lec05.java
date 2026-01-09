
void main() {
    User john = new User("John" ,1954,1,9);
    john.displayInfo();
    john.displayHappyBirthday();
    Admin nicolas = new Admin("Nicolas",1964,1,9);
    nicolas.displayInfo(true);
    nicolas.displayInfo(false);
    nicolas.displayHappyBirthday();
}
