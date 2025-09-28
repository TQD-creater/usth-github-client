package com.usth.githubclient.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.bumptech.glide.Glide;
import com.usth.githubclient.R;
import com.usth.githubclient.viewmodel.UserViewModel;

public class UserProfileFragment extends Fragment {

    private TextView tvUserName, tvUserBio;
    private ImageView ivUserAvatar;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_general_list, container, false);

        tvUserName = view.findViewById(R.id.tvUserName);
        tvUserBio = view.findViewById(R.id.tvUserBio);
        ivUserAvatar = view.findViewById(R.id.ivUserAvatar);

        UserViewModel viewModel = new ViewModelProvider(this).get(UserViewModel.class);
        viewModel.getUser().observe(getViewLifecycleOwner(), user -> {
            if (user != null) {
                tvUserName.setText(user.getName());
                tvUserBio.setText(user.getBio());
                Glide.with(this).load(user.getAvatar_url()).into(ivUserAvatar);
            }
        });

        // Test với user GitHub "octocat"
        viewModel.fetchUserProfile("octocat");

        return view;
    }
}
