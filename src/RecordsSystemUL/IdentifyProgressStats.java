package RecordsSystemUL;

import java.util.ArrayList;


public class IdentifyProgressStats {
    public String identifyStatus(ArrayList<ModuleResult>results){ //trying to declare method
        // Checking students progression status + calculating credits earned
            for(ModuleResult result:results){

                if(!result.getGrade().awardCredits());{ //if F or NG return as false in LetterGrade
                    return "Repeat";
                }
                Module module = result.getModule(); //getting the module linked to result
            }

            return "advancing on"; //if no failed modules are found, students can advanced on.
    }
    
    
}
