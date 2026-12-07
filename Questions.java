public class Questions {
    private String prompt;
    private String level;
    private String answer;
    
public Questions(String prompt, String level, String answer){

    this.prompt = prompt;
    this.level = level;
    this.answer = answer;

}
public String getLevel(){
    return level;
}
public String getPrompt(){
    return prompt;
}
public String getAnswer(){
    return answer;
}


}
