package quiz;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
//add information about type to json
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.PROPERTY,
        property = "type"
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = TrueFalseQuestion.class, name = "truefalse"),
        @JsonSubTypes.Type(value = MultipleChoiceQuestion.class, name = "multiplechoice")
})

public interface IQuestion {
    String getText();
    int getPoints();
    boolean checkAnswer(Object UserResponse);
}
