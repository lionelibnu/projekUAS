package com.pab.projekuas

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import com.bumptech.glide.Glide
import de.hdodenhof.circleimageview.CircleImageView



// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ProfileFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class ProfileFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var profileCircleImageView: CircleImageView
    private var profileImageUrl =
        "https://lh3.googleusercontent.com/pw/AP1GczMgopCtvXc7pzXSfSb1wA31TKVPu0YWSW7YxxDdnuPh3owKL_9VTgoBKl6-v8Q1hvKqMc0bDnqOgnQtl8bEFXaJccB5Yi6yYLljLTdOe38tT7SCL1MYulgdIkiif_lcs98JLwEL9qTUYGzbM7OjT3k=w358-h358-s-no-gm?authuser=0"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        val btnedit = view.findViewById<LinearLayout>(R.id.edtprofile)
        val btnabout = view.findViewById<LinearLayout>(R.id.aboutus)
        profileCircleImageView = view.findViewById(R.id.Imageprofile)
        Glide.with(this)
            .load(profileImageUrl)
            .into(profileCircleImageView)


        btnedit.setOnClickListener {
            val intent = Intent(requireContext(), EditProfile::class.java)
            startActivity(intent)
        }


        btnabout.setOnClickListener {
            val intent = Intent(requireContext(), Aboutus::class.java)
            startActivity(intent)
        }

        // Inflate the layout for this fragment

        return view
    }


    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment ProfileFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            ProfileFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}