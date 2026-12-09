package comp3350.kaiwe.presentation.interfaces;

public interface IFlashCardDisplay {
    void toggleAnswer(String answer, String prompt);
    void setPrompt(String prompt);
    void showMessage(String message);
}
