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

                if(result.getGrade().awardCredits()){ //if the grade earns credits, adding module credits
                    Module module = result.getModule();
                    creditsEarned += module.getCredits();
                     }
             }
             if(creditsEarned >=60){
                return "Progressing on ("+ creditsEarned + "credits earned)";    
            }
            if(creditsEarned >=45){
                return "Compsenation is needed ("+ creditsEarned + "credits earned)";

            }
            return "Repeat (" + creditsEarned + "credits earned)";
        }


            
    }
    
    

