import java.sql.SQLOutput;/*
   //Opgave 1: Shopping discount
    // En butik giver 20% discount hvis totalPrice er > 1000


    double totalPrice = 2500;
double finalprice;



        if (totalPrice>1000);
            {
                finalprice = totalPrice * 0.8;
                System.out.println("Discounted applied!:");
            }
            System.out.println("Final price: "+finalprice+"kr");




//Opgave 2: BMI calculator


    double weight = 110;
        double  height = 1.80;
        double bmi = weight / (height*height)   ;

    System.out.println("BMI: " +bmi);

    if (bmi >= 25);{

    System.out.println("You are FAT!");

}




//Opgave 3: Time of day greeting
int hour = 12;


    System.out.println("Time: "+hour);
if (hour >= 5 && hour <=11){
    System.out.println("Its morning, time to get up!!");
        }else if (hour>=12&&hour <=17){
            System.out.println("To late it's afternoon");
                } else if (hour>=18&&hour<=21){
            System.out.println("Good evening!");




// Opgave 4: Complete student report


    int score = 70;

    String grade = "";
    String status= " ";
    String comment = " ";

    if (score >= 90) {
        grade = ": A ";
        comment = "Excellent";
    } else if (score >= 80) {
        grade = ": B ";
        comment = "Good";
    } else if (score >= 70) {
        grade = ": C ";
        comment = "Satisfactory";
    } else if (score >= 60) {
        grade = ": D ";
        comment = "Needs improvement";

    } else if (score >= 50) {
        grade = ": F ";
        comment = "Failing";

    }
    if (score >= 60) {
        status = " PASS";
    } else {
        status = " FAIL";
    }
    System.out.println("====STUDENT REPORT====");
    System.out.println("Score " + score);
    System.out.println("Grade" + grade);
    System.out.println("Comment" + status);
    System.out.println("Comment " + comment);
    System.out.println("==================");
}


// Opgave 5: Shipping


    double  totalPrice=350;
    boolean isMember = true;
    double shippingCost;

            if (totalPrice>=500||(isMember&&totalPrice>200)) {
                shippingCost = 0.0;
                System.out.println("Free Shipping!");
            }else {shippingCost=50;}

        double finalTotal = totalPrice+shippingCost;
        System.out.println("Subtotal: "+totalPrice+" kr");
    System.out.println("Member: " + isMember);
        System.out.println("Shipping: "+shippingCost+" kr");
        System.out.println("Total: "+finalTotal+" kr");

            }



// Opgave 6: Movie

    int age = 12;
    int ageLimit = 15;
    boolean oldEnough = true;
    boolean permit = true;

    if (age >= ageLimit || age >= 13 && permit){
        System.out.println("Age: " + age);
    System.out.println("Can Watch this movie");
}else{
        System.out.println("YOU CAN NOT PASS!");
    }}



// Opgave 7: Restaurant seating



    int partySize = 4;
    int availableSeat = 6;
    boolean hasReservation = false;
    int waitTime = 20;
    boolean restaurantFull = false;


    if ((partySize<=availableSeat)&&(hasReservation||waitTime<30)&&!restaurantFull) {
        System.out.println("Seats available" + availableSeat);
        System.out.println("Estimated wait: " + waitTime);
    }else{
        System.out.println("No table Avaliable");

    }}




//Opave 8:

    int age = 26;
    boolean hasAccident = false;
    int accident = 1;
    boolean riskZone = false;


      int minAge = 25;
      int maxAge = 70;

            int basePremiere = 5000;
            int premium;

               int premiereHigh = basePremiere+2000;

    //boolean hasTwoAccident = accident<=2;

    System.out.println("Age: "+age);

    if ((age<minAge||age>maxAge)||(!hasAccident&&accident>2)||riskZone){
premium = basePremiere+2000;
        System.out.println("Risk : High ");
    } else {
       premium= basePremiere;
        System.out.println("Risk: Standard ");
        }
        System.out.println("annual premium: "+premium+ " kr");




}




//Opgave 9: Complete access controle system



    boolean isAdmin = true;
    boolean isSuperUser =false;
    boolean activUser = true;
    boolean gotTimeUser = false;

    boolean isBanned = false;

    boolean fullAccess = true; // Admins og Super user
    boolean limitedAccess = true; // Active user
    boolean noAccess = true; // all else.


if (isAdmin == fullAccess||(isSuperUser ==fullAccess)&&(isBanned)){
        System.out.println("Access status: full access granted " );
}else { (isAdmin==fullAccess)||(isSuperUser==fullAccess)
            && (!isBanned)
        System.out.println("Access status: Denied ");
}else if (activUser&&isBanned){
        System.out.println("Access status: ");
    }

}}





    boolean isAdmin = false;
    boolean accountActive = false;
    boolean isSuperUser = false;
    boolean isUser = false;
    boolean suspended = false;
    boolean isGuest = true;
    boolean guestTimeValid = true;

    String accessLevel;

    if ((isAdmin&&accountActive)||isSuperUser) {
        accessLevel = "Full Access Granted: ";
    }else if ((isUser&&accountActive&&!suspended) || (isGuest&&guestTimeValid)){
        accessLevel ="Limited Access";
    }else{
        accessLevel="No Access";
}

    System.out.println("============================");
    System.out.println("Admin: " + isAdmin);
    System.out.println("Active: " +accountActive);
    System.out.println("Result: " +accessLevel);
    System.out.println("============================");
}


// Opgave: 10

String[] item={"Burger","Pizza","Salat","Pasta","Steak",};
int [] price={89,95,65,79,145,};



    int choice = 1;

Switch(item);{
        case 1:
            System.out.println(item[0]+price[0]);
            break;
        case 2:
            System.out.println(item[1]+price[1]);
        case 3:
            System.out.println(item[2]+price[2]);
        case 4:
            System.out.println(item[3]+price[3]);
        case 5:
            System.out.println(item[4]+price[4]);
            break;

            System.out.println("Intet valg: 0 kr");
    }
}



    String item = "Pizza";
    int quantity = 2;
    double price;

    switch (item) {
        case "Burger":
            price = 89;
            break;
        case "Pizza":
            price = 95;
            break;
        case "Salat":
            price = 65;
            break;
        case "Pasta":
            price = 79;
            break;
        case "Steak":
            price = 145;
            break;
        default:
            price = 00.00;
            System.out.println("item not found");
    }

    double total = price * quantity;

    System.out.println("Item: " + item);
    System.out.println("Price: " + price + " kr");
    System.out.println("Quantity: " + quantity + " kr");
    System.out.println("Total: " + total + " kr");
}






String zone = "National";
int weight = 7;
double price;
int addKrPerKg = 20;
switch (zone) {

    case "Local":
        price = 50;
        break;

    case "Regional":
        price = 100;
        break;

    case "National":
        price = 150;
        break;

    case "International":
        price = 300;
        break;
    default:


    // if (weight > 5 + addKrPerKg * (weight - 5)) ;


    System.out.println("================");
    System.out.println("Zone: "+zone);
    System.out.println("price" +price);
    System.out.println("");
    System.out.println("================");

    System.out.println(zone + weight);

}}





    String zone="National";
    double weight = 7.0;
    double baseCost;
    double extraCost = 0.0;

    switch (zone){
        case "Local":
            baseCost=50.0;
            break;

            case "Regional":
                baseCost=100;
                break;

        case "National":
            baseCost=150;
            break;

        case "International":
            baseCost=300;
            break;
        default:
            baseCost=0.0;
            System.out.println("Invalid zone");
    }
    // Calculate extra cost

    if(weight>5.0){
        double extraKg=weight-5.0;
        extraCost=extraKg*20.0;
    }

double totalCost = baseCost+extraCost;

    System.out.println("Zone: "+zone);
    System.out.println("Weight: "+weight+"KG");
    System.out.println("Base cost: "+baseCost+"Kr");
    System.out.println("Extra cost: "+extraCost+"Kr");
    System.out.println("Total: "+totalCost+"Kr");
}


//Opgave 12: ATM



    int balance = 5000;
    int amount = 5000;
    String operation = "Deposit";
    int newBalance = balance-amount;

    switch (operation){

        case "Withdraw":
            if (amount<=balance){
                System.out.println(newBalance);
            }else System.out.println("Insufficient fund");
            newBalance=(balance-amount);
            break;

                case "Deposit":
                newBalance=(balance+amount);
                break;
                case "Balance":
                System.out.println(balance);
                break;

                        case "Transfer":
                        if (amount<=balance){
                        newBalance=balance-amount;
                        System.out.println(newBalance);
                        break;}


            System.out.println("===ATM===");

    System.out.println("Balance: " +balance+"Kr");
    System.out.println("Amount: " +amount+" Kr");
    System.out.println("New Balance: " +newBalance +"Kr");
}}




double balance = 5000;
double amount = 7000;
String operation = "Withdraw";
boolean success = true;

    System.out.println("===ATM===");

    switch (operation) {

        case "Withdraw":
            if (amount <= balance) {
                balance-=amount;
                System.out.println("Withdraw: " + amount + "Kr");
            } else {
                System.out.println("Insufficient funds");
                success = false;
            }
            break;
        case "Deposit":
            balance+=amount;
            System.out.println("Deposited: "+amount+"kr" );
            break;

        case "Balance":
            System.out.println("balance: "+balance+"kr");
            break;

        case "Transfere":
            if (amount<=balance) {
                balance-=amount;
                System.out.println("Transfer funds: " + amount + "kr");
            }else if (amount>balance) {
                System.out.println("Transfer Fail");
                success = false;
            }
                break;
                default:
                    System.out.println(("Invalid operation"));
                    success=false;
    };
 if(success&&!operation.equals(("balance"))) {


        System.out.println("New balance: "+balance+"kr");

        }}




    String eventType = "Concert";
    int quantity = 2;
    boolean isStudent = true;
    String discount = "20%";
    double price = 0;
    double studentDiscount = 0.80;

    System.out.println("===THE MEDIA CENTER===");
switch (eventType) {
    case "Movie":
        price = 100;
        break;

            case "Concert":
                price = 250;
                if (isStudent = true) {
                    System.out.println("Discount applied: " + discount);
                    price = (price * 0.80);
}else

                break;

                    case "Sport":
                        price = 200;
                        break;

                            case "Theater":
                                price = 150;
                                if (isStudent = true) ;
                                System.out.println("Discount applied "+discount);
                                price = (price * 0.80);


                                break;
                                 default:};

    double cost=price;


        System.out.println("Event: "+eventType);
        System.out.println("Cost: "+cost*quantity+"kr");
        System.out.println("Discount: "+isStudent+studentDiscount);
        System.out.println("Welcome to the media center sry we coulden't help have a nice day.");


}
*/

void main (){

    String eventType="concert";
    int quantity=2;
    boolean isStudent = true;
    double basePrice;
    double discount = 0.0;

    switch (eventType){
        case "movie":
            basePrice=100;
            break;

        case "concert":
            basePrice=250;
            if (isStudent){
                discount=0.20;
            }
            break;

        case "sport":
            basePrice=200;
            break;
        case "theater":
            basePrice=150;
            if (isStudent) {
                discount = 0.20;
            }
            break;
        default:

            basePrice=0.0;
            System.out.println("Invalid event type");
    }
    double pricePerTicket = basePrice*(1-discount);
    double total = pricePerTicket*quantity;

    System.out.println("Event: "+eventType);
    System.out.println("Base price: "+basePrice+"kr");
    if (discount>0) {
        System.out.println("Student discount: "+ (discount*100)+"%");
    }
    System.out.println("price per ticket: "+pricePerTicket+"kr");
    System.out.println("Quantity: " +quantity);
    System.out.println("Total: "+total+"kr");
}


