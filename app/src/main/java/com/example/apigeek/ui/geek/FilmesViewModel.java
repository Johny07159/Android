package com.example.apigeek.ui.geek;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class FilmesViewModel extends ViewModel {

    private final MutableLiveData<String> mText;

    public FilmesViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("This is Filmes fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }
}