package comp3350.kaiwe.objects;

import comp3350.kaiwe.objects.exceptions.EmptyAnswerException;
import comp3350.kaiwe.objects.exceptions.EmptyPromptException;

/**
 * Class representing a fundamental Flash Card, which consists of a prompt and an answer
 */
public class FlashCard {
    int id;
    int deckId;

    private String prompt;
    private String answer;


    /**
     * Creating a Flash Card Instance
     * @param prompt Flash Card Prompt. Could be a term for definition or a question.
     * @param answer Definition of said term or answer to said question.
     * @throws EmptyPromptException if there is prompt field is empty.
     */
    public FlashCard(String prompt, String answer) throws EmptyPromptException, EmptyAnswerException{
        if (prompt.isEmpty()){
            throw new EmptyPromptException();
        }
        if (answer.isEmpty()){
            throw new EmptyAnswerException();
        }
        this.prompt = prompt;
        this.answer = answer;
    }

    public String getAnswer() {
        return answer;
    }

    /**
     * Setter method to alter an answer
     * @param answer
     * @throws EmptyAnswerException if the new answer is empty
     */
    public void setAnswer(String answer) throws EmptyAnswerException{
        if(answer.isEmpty()){
            throw new EmptyAnswerException();
        }
        this.answer = answer;
    }

    public String getPrompt() {
        return prompt;
    }

    /**
     * Setter method used to alter a prompt
     * @param prompt
     * @throws EmptyPromptException if the new prompt is empty
     */
    public void setPrompt(String prompt) throws EmptyPromptException {
        if (prompt.isEmpty()){
            throw new EmptyPromptException();
        }
        this.prompt = prompt;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDeckId() {
        return deckId;
    }

    public void setDeckId(int deckId) {
        this.deckId = deckId;
    }

    /**
     * Compares the contents of two cards to check if equal
     * @param compareTo Card being compared with
     * @return Boolean value confirming whether the contents of the cards are the same
     */
    public boolean equals(FlashCard compareTo){
        boolean isEqual = false;
        if ((this.getPrompt().equals(compareTo.getPrompt())) && (this.getAnswer().equals(compareTo.getAnswer()))){
            isEqual = true;
        }
        return isEqual;
    }
}
