package com.example.adminapp.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import com.example.adminapp.R
import com.example.adminapp.databinding.FragmentHomeBinding
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase


class HomeFragment : Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private lateinit var databaseRef: DatabaseReference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding= FragmentHomeBinding.inflate(layoutInflater)
        val view= binding.root
        requireActivity().setContentView(view)
        binding.readbutton.setOnClickListener{
            readdata()
        }

        }

    private fun readdata() {
       databaseRef=FirebaseDatabase.getInstance().getReference("Location")
        databaseRef.child("9vlgzc67c8f1HWRUJeGLfFahVm52").get().addOnSuccessListener {
            if(it.exists()){
                val location=it.child("-Nw_YBSYzjFwwedNJwzo").value
                Toast.makeText(context,"fetched",Toast.LENGTH_SHORT).show()
                binding.textView4.text=location.toString()
            }else{
                Toast.makeText(context,"Not fetched",Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener{
            Toast.makeText(context,"Error not fetched",Toast.LENGTH_SHORT).show()
        }
    }
}
