package org.test.wizardlyapp.retrofit;

import org.test.wizardlyapp.ApiInterface;

import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

public class RetrofitSpells {

    private static final String BASE_URL = "https://hp-api.onrender.com/";
    private static Retrofit retrofit = null;

    public static ApiInterface getRetrofitSpells() {
        if (retrofit == null) {
                    retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(JacksonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiInterface.class);
    }
}
