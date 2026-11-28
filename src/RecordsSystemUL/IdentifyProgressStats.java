package RecordsSystemUL;

import java.util.ArrayList;

public class IdentifyProgressStats {
    public String identifyStatus(ArrayList<ModuleResult>results){ //trying to declare method

            for(ModuleResult result:results){
                if(!result.getGrade().awardsCredits()){ //if F or NG return as false in LetterGrade
                    return "Repeat";
                }
                Module module = result.getModule(); //getting the module linked to result
            }
    }
    
}
