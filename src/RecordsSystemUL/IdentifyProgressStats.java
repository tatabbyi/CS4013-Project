package RecordsSystemUL;

import java.util.ArrayList;

/**
 * This helps to identify a student's progression status based on
 * the credits they've earned and their yearly QCA results.
 * This method takes into account if the student can progress, requires compensation
 * or must repeat the academic year.
 * IdentifyProgressStats
 */
public class IdentifyProgressStats {
    public String identifyStatus(ArrayList<ModuleResult>results, int year){ //trying to declare method
        // Checking students progression status + calculating credits earned

        if(results.isEmpty()){
            return "No results are available";

        }

        int creditsEarned = 0;

            for(ModuleResult result:results){ //looping through all the results

                if(result.getYear() == year && result.getGrade().awardsCredits()){
                    creditsEarned += result.getModule().getCredits(); //only counting credits for the specified year
                }

        }
        //QCA calculation for the year
        QCACalculation qcaCalc =  new QCACalculation(results);

        double yearQCA = (qcaCalc.getSemesterQCA(year,1)+ qcaCalc.getSemesterQCA(year, 2))/2;
        if(creditsEarned >= 60 && yearQCA >= 2.0){
            return "You are advancing on with the year (" + creditsEarned + "credits earned , QCA ="+ yearQCA + ")";

        }
        if (creditsEarned >=45){
            return "Compensation is needed to pass ("+ creditsEarned + "credits earned, QCA =" + yearQCA + ")";

        }
        return "Repeat (" + creditsEarned + "credits earned QCA ="+ yearQCA +")";
    
    }
}





            
    