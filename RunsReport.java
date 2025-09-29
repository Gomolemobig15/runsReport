/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_Lab
 */
public class RunsReport {
    public static void main(String[] args) {
        
        String[] batsmen = {"Jaquees Kalis", "Hashim Alma", "aB DeVillers"};
        String[] stadiums = {"Kingsmead", "St Georges", "Wanderers"};
        
        int[][] runs = {
            {5000, 3800, 4200},
                {3500, 3700, 3900},
                {6200, 500, 5200},
                
        };
                int[] batsmenTotals = new int[batsmen.length];
                
                System.out.println("Runs report");
                System.out.println("---------------------");
                
                int stadiumWithMostRunsIndex = 0;
                int stadiumMaxTotal = 0;
                
                for (int i = 0; i < stadiums.length; i++);{
                System.out.print(stadiums[i] + ": ");
                int highestRun = 0; 
                String highestBatsmen = "";
                int stadiumTotal = 0;
    }
                for (int j = 0; j < batsmen.length; j++);{
                System.out.print(batsmen[j] + " " + runs[i][j]);
                if(j < batsmen.length - 1) System.out.println(", ");
    
                batsmenTotals[j] += runs[i][j];
                stadium.Total += runs[i][j];
                
                if (runs[i][j] > highestRun){
                    highestRun = runs[i][j];
                    highestBatsmen = batsmen[j];
                }
                }
                System.out.println("--------------------");
                System.out.println("Totals Runs by each Batsmen: ");
                for(int j = 0; j < batsmen.length; j++){
                System.out.println(batsmen[j] + ": " + batsmen[j]);
                }
                System.out.println("--------------");
                System.out.println("Stadium with Most Runs" + stadiums[stadiumWithMostRunsIndex] + "( " + stadiumMaxTotal + ")");
                
                
                
                
    }
                
    }
    

