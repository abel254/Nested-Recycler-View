package com.muema.nestedrecyclerview

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SearchView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.muema.nestedrecyclerview.adapters.ParentAdapter
import com.muema.nestedrecyclerview.databinding.ActivityMainBinding
import com.muema.nestedrecyclerview.models.ChildDataClass
import com.muema.nestedrecyclerview.models.ParentDataClass
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    val parentItemsList = ArrayList<ParentDataClass>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val recParent = binding.revParent
        recParent.setHasFixedSize(true)
        recParent.layoutManager = LinearLayoutManager(this)

        val adapter = ParentAdapter(parentItemsList)

        setData()

        recParent.adapter = adapter


        val searchView = binding.searchView
        searchView.setOnQueryTextListener(object: SearchView.OnQueryTextListener{
            override fun onQueryTextSubmit(query: String?): Boolean {

                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {

                val searchList = ArrayList<ParentDataClass>()

                if (newText != null){
                    for (i in parentItemsList){
                        if (i.title.lowercase(Locale.ROOT).contains(newText)){
                            searchList.add(i)
                        }
                    }
                    if (searchList.isEmpty()){
                        Toast.makeText(this@MainActivity, "No Data", Toast.LENGTH_SHORT).show()
                    }else{
                        adapter.onApplySearch(searchList)
                    }
                }


                return true
            }

        })

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setData() {

        val childItemsList = ArrayList<ChildDataClass>()

        childItemsList.add(ChildDataClass(R.drawable.book1))
        childItemsList.add(ChildDataClass(R.drawable.book2))
        childItemsList.add(ChildDataClass(R.drawable.book4))
        childItemsList.add(ChildDataClass(R.drawable.book5))
        childItemsList.add(ChildDataClass(R.drawable.book6))
        childItemsList.add(ChildDataClass(R.drawable.book7))
        childItemsList.add(ChildDataClass(R.drawable.book8))

        parentItemsList.add(ParentDataClass("Best Seller:", childItemsList))


        val childItemsList2 = ArrayList<ChildDataClass>()

        childItemsList2.add(ChildDataClass(R.drawable.book9))
        childItemsList2.add(ChildDataClass(R.drawable.book10))
        childItemsList2.add(ChildDataClass(R.drawable.book11))
        childItemsList2.add(ChildDataClass(R.drawable.book12))
        childItemsList2.add(ChildDataClass(R.drawable.book3))
        childItemsList2.add(ChildDataClass(R.drawable.book13))
        childItemsList2.add(ChildDataClass(R.drawable.book14))

        parentItemsList.add(ParentDataClass("History:", childItemsList2))



        val childItemsList3 = ArrayList<ChildDataClass>()

        childItemsList3.add(ChildDataClass(R.drawable.book8))
        childItemsList3.add(ChildDataClass(R.drawable.book14))
        childItemsList3.add(ChildDataClass(R.drawable.book7))
        childItemsList3.add(ChildDataClass(R.drawable.book13))
        childItemsList3.add(ChildDataClass(R.drawable.book6))
        childItemsList3.add(ChildDataClass(R.drawable.book3))
        childItemsList3.add(ChildDataClass(R.drawable.book5))

        parentItemsList.add(ParentDataClass("Favorite:", childItemsList3))



        val childItemsList4 = ArrayList<ChildDataClass>()

        childItemsList4.add(ChildDataClass(R.drawable.book4))
        childItemsList4.add(ChildDataClass(R.drawable.book10))
        childItemsList4.add(ChildDataClass(R.drawable.book7))
        childItemsList4.add(ChildDataClass(R.drawable.book1))
        childItemsList4.add(ChildDataClass(R.drawable.book12))
        childItemsList4.add(ChildDataClass(R.drawable.book3))
        childItemsList4.add(ChildDataClass(R.drawable.book8))

        parentItemsList.add(ParentDataClass("Drama:", childItemsList4))



        val childItemsList5 = ArrayList<ChildDataClass>()

        childItemsList5.add(ChildDataClass(R.drawable.book8))
        childItemsList5.add(ChildDataClass(R.drawable.book14))
        childItemsList5.add(ChildDataClass(R.drawable.book7))
        childItemsList5.add(ChildDataClass(R.drawable.book13))
        childItemsList5.add(ChildDataClass(R.drawable.book6))
        childItemsList5.add(ChildDataClass(R.drawable.book3))
        childItemsList5.add(ChildDataClass(R.drawable.book5))

        parentItemsList.add(ParentDataClass("Crime:", childItemsList5))



        val childItemsList6 = ArrayList<ChildDataClass>()

        childItemsList6.add(ChildDataClass(R.drawable.book8))
        childItemsList6.add(ChildDataClass(R.drawable.book14))
        childItemsList6.add(ChildDataClass(R.drawable.book7))
        childItemsList6.add(ChildDataClass(R.drawable.book13))
        childItemsList6.add(ChildDataClass(R.drawable.book6))
        childItemsList6.add(ChildDataClass(R.drawable.book3))
        childItemsList6.add(ChildDataClass(R.drawable.book5))

        parentItemsList.add(ParentDataClass("Novel:", childItemsList6))
    }
}