package RecordsSystemUL;

import java.util.ArrayList;


public class IdentifyProgressStats {
    public String identifyStatus(ArrayList<ModuleResult>results){ //trying to declare method
        // Checking students progression status + calculating credits earned

        if(results.isEmpty()){
            return "No results are available";

        }

        int creditsEarned = 0;

            for(ModuleResult result:results){ //looping through all the results

                if(result.getYear() == && result.getGrade().awardsCredits()){
                    creditsEarned += result.getModule().getCredits();
                }

        }
        //QCA calculation for the year
        QCACalculation qcaCalc = new QCACalculation(results);

        double yearQCA = (qcaCalc.getSemesterQCA(year,1)+ qcaCalc.getSemesterQCA(year, 2))/2;
        


            
    }
    
    

