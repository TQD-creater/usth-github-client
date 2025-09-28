package com.usth.githubclient.network;

import com.usth.githubclient.models.User;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface GitHubService {
    @GET("users/{username}")
    Call<User> getUserProfile(@Path("username") String username);
}
