package comp3350.kaiwe.presentation;

public interface IFlashCardDisplay {
    public void toggleAnswer(String answer, String prompt);
    public void setPrompt(String prompt);
    void setCardKnown(boolean isKnown);
}
