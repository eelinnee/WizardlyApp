package org.test.wizardlyapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide; // Import Glide

import org.test.mysuperapp.R;

import java.util.ArrayList;

public class ListAdapter extends ArrayAdapter<User> {

    public ListAdapter(Context context, ArrayList<User> userArrayList) {
        super(context, R.layout.list_item, userArrayList);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        User user = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.list_item, parent, false);
        }

        de.hdodenhof.circleimageview.CircleImageView imageView = convertView.findViewById(R.id.profile_picture);
        TextView userName = convertView.findViewById(R.id.personName);
        TextView userInfo = convertView.findViewById(R.id.info);
        ImageView userFaculty = convertView.findViewById(R.id.faculty);

        Glide.with(getContext())
                .load(user.getImage())
                .into(imageView);

        userName.setText(user.name);
        userInfo.setText(user.info);
        userFaculty.setImageResource(user.faculty);

        return convertView;
    }
}
