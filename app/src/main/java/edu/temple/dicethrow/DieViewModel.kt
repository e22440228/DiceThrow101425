package edu.temple.dicethrow

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlin.random.Random

class DieViewModel : ViewModel (){
    private var dieSides = 6
    private var rollNumber : MutableLiveData<Int> = MutableLiveData()

    fun rollDice(){
        rollNumber.value = (Random.nextInt(dieSides) + 1)
    }

    fun getRollNumber() : LiveData<Int> {   //MutableLiveData is a LiveData , to let others can't modify the value
        return rollNumber
    }


}