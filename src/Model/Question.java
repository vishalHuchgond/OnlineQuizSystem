package Model;

// Question model class
public class Question
{
    int id;
    String question;
    String optionA, optionB, optionC, optionD;
    String correctAnswer;
    int marks;

    public Question(int id, String question, String optionA, String optionB,String optionC, String optionD, String correctAnswer, int marks) {
        this.id = id;
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
        this.marks = marks;
    }
    public int getId() { 
        return id; 
    }
    public String getQuestion() { 
        return question; 
    }
    public String getOptionA() { 
        return optionA; 
    }
    public String getOptionB() { 
        return optionB; 
    }
    public String getOptionC() { 
        return optionC; 
    }
    public String getOptionD() { 
        return optionD; 
    }
    public String getCorrectAnswer() { 
        return correctAnswer; 
    }
    public int getMarks() { 
        return marks; 
    }
}