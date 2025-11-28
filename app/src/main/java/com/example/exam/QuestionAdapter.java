package com.example.exam;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class QuestionAdapter extends RecyclerView.Adapter<QuestionAdapter.QuestionViewHolder> {

    Context context;
    List<QuestionModel> questionList;
    String[] selectedAnswers;

    public QuestionAdapter(Context context, List<QuestionModel> questionList) {
        this.context = context;
        this.questionList = questionList;
        selectedAnswers = new String[questionList.size()];
    }

    @NonNull
    @Override
    public QuestionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_question, parent, false);
        return new QuestionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull QuestionViewHolder holder, int position) {
        QuestionModel q = questionList.get(position);

        holder.tvQuestion.setText("Q: " + q.getQuestion());
        holder.rbOptionA.setText(q.getOptionA());
        holder.rbOptionB.setText(q.getOptionB());
        holder.rbOptionC.setText(q.getOptionC());
        holder.rbOptionD.setText(q.getOptionD());

        holder.optionGroup.setOnCheckedChangeListener(null);

        // Reset selection state
        if (selectedAnswers[position] == null) {
            holder.optionGroup.clearCheck();
        } else {
            String selected = selectedAnswers[position];
            if (selected.equals(q.getOptionA())) holder.rbOptionA.setChecked(true);
            else if (selected.equals(q.getOptionB())) holder.rbOptionB.setChecked(true);
            else if (selected.equals(q.getOptionC())) holder.rbOptionC.setChecked(true);
            else if (selected.equals(q.getOptionD())) holder.rbOptionD.setChecked(true);
        }

        holder.optionGroup.setOnCheckedChangeListener((group, checkedId) -> {
            String selected = "";
            if (checkedId == R.id.rbOptionA) {
                selected = q.getOptionA();
            } else if (checkedId == R.id.rbOptionB) {
                selected = q.getOptionB();
            } else if (checkedId == R.id.rbOptionC) {
                selected = q.getOptionC();
            } else if (checkedId == R.id.rbOptionD) {
                selected = q.getOptionD();
            }

            selectedAnswers[position] = selected;
        });
    }

    @Override
    public int getItemCount() {
        return questionList.size();
    }

    public int getTotalCount() {
        return questionList.size();
    }

    public int getCorrectCount() {
        int correct = 0;
        for (int i = 0; i < questionList.size(); i++) {
            if (selectedAnswers[i] != null &&
                    selectedAnswers[i].equals(questionList.get(i).getCorrectAnswer())) {
                correct++;
            }
        }
        return correct;
    }

    public static class QuestionViewHolder extends RecyclerView.ViewHolder {
        TextView tvQuestion;
        RadioGroup optionGroup;
        RadioButton rbOptionA, rbOptionB, rbOptionC, rbOptionD;

        public QuestionViewHolder(@NonNull View itemView) {
            super(itemView);
            tvQuestion = itemView.findViewById(R.id.tvQuestion);
            optionGroup = itemView.findViewById(R.id.optionGroup);
            rbOptionA = itemView.findViewById(R.id.rbOptionA);
            rbOptionB = itemView.findViewById(R.id.rbOptionB);
            rbOptionC = itemView.findViewById(R.id.rbOptionC);
            rbOptionD = itemView.findViewById(R.id.rbOptionD);
        }
    }
}
