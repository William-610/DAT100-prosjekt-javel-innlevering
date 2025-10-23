package no.hvl.dat100.javel.oppgave1;

import no.hvl.dat100.javel.oppgave2.MonthlyPower;

public class DayMain {

    public static void main(String[] args) {

        // test data
        double[] powerusage_day = DayPowerData.powerusage_day;

        double[] powerprices_day = DayPowerData.powerprices_day;

        System.out.println("==============");
        System.out.println("OPPGAVE 1");
        System.out.println("==============");
        System.out.println();


        System.out.println("a) Power prices:");
        DailyPower.printPowerPrices(powerprices_day);

        System.out.println("\nb) Power usage:");
        DailyPower.printPowerUsage(powerusage_day);

        System.out.println("\nc) Total power usage for the day:");
        double totalUsage = DailyPower.computePowerUsage(powerusage_day);
        System.out.println(totalUsage + " kWh");

        System.out.println("\nd) Total power price for the day:");
        double totalPrice = DailyPower.computeSpotPrice(powerusage_day, powerprices_day);
        System.out.println(totalPrice + " kr");

        System.out.println("\ne) Power support for the day:");
        double totalSupport = DailyPower.computePowerSupport(powerusage_day, powerprices_day);
        System.out.println(totalSupport + " kr");

        System.out.println("\nf) Norgespris (flat rate) for the day:");
        double norgesPris = DailyPower.computeNorgesPrice(powerusage_day);
        System.out.println(norgesPris + " kr");

        System.out.println("\ng) Peak usage during the day:");
        double peak = DailyPower.findPeakUsage(powerusage_day);
        System.out.println(peak + " kWh");

        System.out.println("\nh) Average usage during the day:");
        double avg = DailyPower.findAvgPower(powerusage_day);
        System.out.println(avg + " kWh");









    }
}

// test push