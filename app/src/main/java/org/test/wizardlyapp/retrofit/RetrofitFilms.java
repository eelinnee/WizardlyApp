package org.test.wizardlyapp.retrofit;

import org.test.wizardlyapp.ApiFilmsInterface;

import retrofit2.Retrofit;
import retrofit2.converter.jackson.JacksonConverterFactory;

public class RetrofitFilms {

    private static final String BASE_URL = "https://potterhead-api.vercel.app/";
    private static Retrofit retrofit = null;

    public static ApiFilmsInterface getRetrofitFilms() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .addConverterFactory(JacksonConverterFactory.create())
                    .build();
        }
        return retrofit.create(ApiFilmsInterface.class);
    }
}
