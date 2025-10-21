package edu.temple.dicethrow

import android.content.Context
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.lifecycle.ViewModelProvider

class RollFragment : Fragment() {

    private val dieViewModel : DieViewModel by lazy {
        ViewModelProvider(requireActivity())[DieViewModel::class.java]
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)

        if (context !is RollInterface)
            throw Exception("$context must implement RollInterface")
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_roll, container, false).apply {
        findViewById<Button>(R.id.button).setOnClickListener {
            dieViewModel.rollDice()

            if (requireActivity() is RollInterface)
                (requireActivity() as RollInterface).buttonClicked()
        }
        }
    }

    interface RollInterface{
        fun buttonClicked()
    }

}