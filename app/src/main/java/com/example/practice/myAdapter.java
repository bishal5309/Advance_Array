package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class myAdapter extends BaseAdapter {

    private Context context;
    private ArrayList<Person> dataList;

    public myAdapter(Context context, ArrayList<Person> dataList) {
        this.context = context;
        this.dataList = dataList;
    }

    @Override
    public int getCount() {
        return dataList.size();
    }

    @Override
    public Object getItem(int i) {
        return dataList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.new_layout, parent, false);
        }

        Person person = dataList.get(i);

        TextView title = convertView.findViewById(R.id.txtTitle);
        TextView desc = convertView.findViewById(R.id.txtDesc);

        title.setText(person.name);
        desc.setText(person.phone + " | " + person.address);

        return convertView;
    }
}
