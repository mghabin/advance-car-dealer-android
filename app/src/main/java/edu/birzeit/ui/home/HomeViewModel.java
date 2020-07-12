package edu.birzeit.ui.home;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class HomeViewModel extends ViewModel {

    private MutableLiveData<String> mText;

    public HomeViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Car Dealership app is a leading digital marketplace and solutions provider for the automotive industry that connects car shoppers with sellers. Launched in 2020 and headquartered in palestine, the Company empowers shoppers with the data, resources and digital tools needed to make informed buying decisions and seamlessly connect with automotive retailers. In a rapidly changing market, Car Dealership App enables dealerships with innovative technical solutions and data-driven intelligence to better reach and influence ready-to-buy shoppers, increase inventory turn and gain market share.");
    }

    public LiveData<String> getText() {
        return mText;
    }
}