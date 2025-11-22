package quiz;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonSubTypes;
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type")
@JsonSubTypes({
        @JsonSubTypes.Type(value = TrueFalseQuestion.class, name = "TrueFalse"),
        @JsonSubTypes.Type(value = MultipleChoiceQuestion.class, name = "MultipleChoice")
})

abstract class AbstractQuestion implements IQuestion{
        private String text;
        private int points;

        public AbstractQuestion() {}

        public AbstractQuestion(String text, int points) {
            this.text = text;
            this.points = points;
        }

        @Override
        public String getText() { return text; }
        public void setText(String text) { this.text = text; }

        @Override
        public int getPoints() { return points; }
        public void setPoints(int points) { this.points = points; }

    }

