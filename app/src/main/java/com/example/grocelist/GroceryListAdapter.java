package com.example.grocelist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class GroceryListAdapter extends ArrayAdapter<GroceryList> {

    public GroceryListAdapter(Context context, ArrayList<GroceryList> groceryLists) {
        super(context, 0, groceryLists);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.row_todo, parent, false);
        }

        GroceryList groceryList = getItem(position);

        TextView tvRowTitle = convertView.findViewById(R.id.tvRowTitle);
        TextView tvRowNum = convertView.findViewById(R.id.tvRowNum);
        TextView tvRowExtraDetails = convertView.findViewById(R.id.tvRowExtraDetails);
        TextView tvRowStore = convertView.findViewById(R.id.tvRowStore);

        tvRowTitle.setText(groceryList.getTitle());
        tvRowNum.setText(groceryList.getNum());
        tvRowExtraDetails.setText(groceryList.getExtraDetails());
        tvRowStore.setText(groceryList.getExtraDetails());

        return convertView;
    }
}