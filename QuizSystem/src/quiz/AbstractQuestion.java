package quiz;

abstract class AbstractQuestion implements IQuestion{
        private String text;
        private int points;

        public AbstractQuestion(String text, int points) {
            this.text = text;
            this.points = points;
        }

        @Override
        public String getText() {
            return text;
        }

        @Override
        public int getPoints() {
            return points;
        }

        // checkAnswer() alt sınıflarda implement edilecek
    }

