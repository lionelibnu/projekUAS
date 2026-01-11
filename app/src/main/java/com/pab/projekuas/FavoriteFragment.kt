package com.pab.projekuas

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.GridLayoutManager

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [FavoriteFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class FavoriteFragment : Fragment() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null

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
        val view = inflater.inflate(R.layout.fragment_favorite, container, false)

        // 2. Ambil data dari FavoriteManager
        val favoriteList = FavoriteManager.getAll()

        // 3. Inisialisasi RecyclerView menggunakan variabel 'view'
        val rvFavorite = view.findViewById<androidx.recyclerview.widget.RecyclerView>(R.id.rvmenu)

        // 4. Set LayoutManager (PENTING: Tanpa ini data tidak muncul)
        rvFavorite.layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        rvFavorite.layoutManager = GridLayoutManager(requireContext(), 2)


        // 5. Pasang adapter (Cukup masukkan list saja sesuai constructor di BookAdapter.kt)
        rvFavorite.adapter = BookAdapter(favoriteList)

        // 6. Kembalikan variabel view
        return view
        // Inflate the layout for this fragment
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment FavoriteFragment.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            FavoriteFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }
}