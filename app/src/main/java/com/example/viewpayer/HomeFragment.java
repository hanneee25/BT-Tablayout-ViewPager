package com.example.viewpayer;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {

    ListView listView;

    public HomeFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_home, container, false);

        listView = view.findViewById(R.id.listHome);

        // Dữ liệu mẫu
        String[] data = {
                "Sản phẩm 1",
                "Sản phẩm 2",
                "Sản phẩm 3",
                "Sản phẩm 4",
                "Sản phẩm 5",
                "Sản phẩm 6"
        };

        // Adapter đơn giản
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getContext(),
                android.R.layout.simple_list_item_1,
                data
        );

        listView.setAdapter(adapter);

        return view;
    }
}
