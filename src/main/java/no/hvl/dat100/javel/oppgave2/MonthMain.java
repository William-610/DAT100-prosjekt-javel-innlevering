package no.hvl.dat100.javel.oppgave2;

import no.hvl.dat100.javel.oppgave1.DayPowerData;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MonthMain {
    public static void main(String[] args) {

        // test data
        double[][] power_prices_month = MonthPowerData.powerprices_month;

        double[][] power_usage_month = MonthPowerData.powerusage_month;

        System.out.println("==============");
        System.out.println("OPPGAVE 2");
        System.out.println("==============");
        System.out.println();

        System.out.println("(a) Power usage for the month:");
        MonthlyPower.print_PowerUsage(power_usage_month);

        System.out.println("\n(b) Power prices for the month:");
        MonthlyPower.print_PowerPrices(power_prices_month);

        System.out.println("\n(c) Total power usage for the month:");
        System.out.println(MonthlyPower.computePowerUsage(power_usage_month) + " kWh");

        System.out.println("\n(d) Exceeded threshold (2.5 kWh any hour):");
        System.out.println(MonthlyPower.exceedThreshold(power_usage_month, 2.5));

        System.out.println("\n(e) Total spot price for the month:");
        System.out.println(MonthlyPower.computeSpotPrice(power_usage_month, power_prices_month) + " kr");

        System.out.println("\n(f) Total power support for the month:");
        System.out.println(MonthlyPower.computePowerSupport(power_usage_month, power_prices_month) + " kr");

        System.out.println("\n(g) Norgespris (flat rate) for the month:");
        System.out.println(MonthlyPower.computeNorgesPrice(power_usage_month) + " kr");

    }
}