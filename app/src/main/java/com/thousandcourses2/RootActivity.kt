package com.thousandcourses2

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.thousandcourses2.databinding.ActivityRootBinding

class RootActivity : AppCompatActivity() {

    private var binding: ActivityRootBinding? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityRootBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.fcvRootFragmentContainer) as NavHostFragment
        val navController = navHostFragment.navController

        val bottomNavigationView = binding?.bnvMain
        bottomNavigationView?.setupWithNavController(navController = navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.loginFragment -> {
                    bottomNavigationView?.visibility = View.GONE
                }

                else -> {
                    bottomNavigationView?.visibility = View.VISIBLE
                }
            }
        }
    }

}