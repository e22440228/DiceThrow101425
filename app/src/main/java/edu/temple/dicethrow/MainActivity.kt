package edu.temple.dicethrow

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class MainActivity : AppCompatActivity(), RollFragment.RollInterface {

    private val dieViewModel: DieViewModel by lazy {
        ViewModelProvider(this)[DieViewModel::class.java]
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

//        findViewById<Button>(R.id.rollDiceButton).setOnClickListener {
//            dieViewModel.rollDice()
//        }
        if (supportFragmentManager.findFragmentById(R.id.fragmentContainerView) == null )
            supportFragmentManager.beginTransaction()
                .add(R.id.fragmentContainerView, RollFragment())
                .commit()

    }
    override fun buttonClicked() {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainerView, DieFragment())
            .setReorderingAllowed(true)
            .addToBackStack(null)
            .commit()
    }
}