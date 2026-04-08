package com.atilsamancioglu.navigationfoodrecipe

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.atilsamancioglu.navigationfoodrecipe.databinding.FragmentListBinding

class ListFragment : Fragment() {
    private var _binding: FragmentListBinding? = null
    // This property is only valid between onCreateView and
// onDestroyView.
    private val binding get() = _binding!!

    private lateinit var foodList : ArrayList<Food>


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentListBinding.inflate(inflater, container, false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        foodList = ArrayList<Food>()

        val pizza = Food("Pizza","Cheese, Dough, Tomatoes",R.drawable.pizza)
        val doner = Food("Doner","Meat, Spice",R.drawable.doner)
        val meatball = Food("Meatball","Meat, Salt",R.drawable.meatball)
        val spaghetti = Food("Spaghetti","Pasta, Sauce",R.drawable.spaghetti)

        foodList.add(pizza)
        foodList.add(doner)
        foodList.add(meatball)
        foodList.add(spaghetti)

        //RecyclerView
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        val adapter = FoodAdapter(foodList)
        binding.recyclerView.adapter = adapter

    }


}