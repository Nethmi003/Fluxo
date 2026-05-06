package com.example.fluxo;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class TaskAdapter extends ArrayAdapter<String> {

    private Context context;
    private List<String> tasks;

    public TaskAdapter(Context context, List<String> tasks) {
        super(context, 0, tasks);
        this.context = context;
        this.tasks = tasks;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.item_task, parent, false);
        }

        TextView todoText = convertView.findViewById(R.id.todoText);
        ImageButton deleteTask = convertView.findViewById(R.id.deleteTask);
        CheckBox todoCheckBox = convertView.findViewById(R.id.todoCheckBox);

        String task = tasks.get(position);
        todoText.setText(task);

        // ✅ FIX: use tag instead of position
        deleteTask.setTag(position);

        deleteTask.setOnClickListener(v -> {
            int pos = (int) v.getTag();
            tasks.remove(pos);
            notifyDataSetChanged();
        });

        return convertView;
    }
}