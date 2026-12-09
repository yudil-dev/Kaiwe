package comp3350.kaiwe.objects;

import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * Class representing a fundamental Flash Card, which consists of a prompt and an answer
 */
public class FlashCard {
    private String prompt;
    private String answer;
    private boolean isKnown;
    private int id;

    /**
     * Creating a Flash Card Instance
     * @param prompt Flash Card Prompt. Could be a term for definition or a question.
     * @param answer Definition of said term or answer to said question.
     * @throws EmptyPromptException if there is prompt field is empty.
     */
    public FlashCard(String prompt, String answer, int id) throws EmptyPromptException, EmptyAnswerException{
        if (prompt.isEmpty()){
            throw new EmptyPromptException();
        }
        if (answer.isEmpty()){
            throw new EmptyAnswerException();
        }
        this.prompt = prompt;
        this.answer = answer;
        this.isKnown = false;
        this.id = id;
    }

    public String getPrompt() {
        return prompt;
    }
    public String getAnswer() {
        return answer;
    }
    public int getID(){
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }

//    public void setPrompt(String prompt) throws EmptyPromptException {
//        if (prompt.isEmpty()){
//            throw new EmptyPromptException();
//        }
//        this.prompt = prompt;
//    }
//    public void setAnswer(String answer) throws EmptyAnswerException{
//        if(answer.isEmpty()){
//            throw new EmptyAnswerException();
//        }
//        this.answer = answer;
//    }

    public boolean isKnown() {
        return isKnown;
    }

    public void setKnown(boolean known) {
        isKnown = known;
    }
}
