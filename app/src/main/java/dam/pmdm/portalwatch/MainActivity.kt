package dam.pmdm.portalwatch

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.NavigationUI
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.google.firebase.auth.FirebaseAuth
import dam.pmdm.portalwatch.databinding.ActivityMainBinding

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController
    private lateinit var appBarConfiguration: AppBarConfiguration

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        // Login check
        val user = FirebaseAuth.getInstance().currentUser
        if (user == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.coordinatorLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
        // Toolbar
        setSupportActionBar(binding.toolbar)

        // NavController
        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        navController = navHostFragment.navController

        // AppBarConfiguration + Drawer
        appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment),      // fragments raíz
            binding.drawerLayout           //  DrawerLayout
        )

        // Toolbar - NavController - Drawer (hamburguesa)
        setupActionBarWithNavController(navController, appBarConfiguration)

        // NavigationView - NavController
        NavigationUI.setupWithNavController(binding.navigationView, navController)

        // Logout manual
        binding.navigationView.setNavigationItemSelectedListener { item ->
            when(item.itemId) {
                R.id.logout -> {
                    FirebaseAuth.getInstance().signOut()
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                    true
                }
                R.id.Acerca_de -> {
                    binding.drawerLayout.closeDrawers()
                    showAboutDialog()
                    true
                }
                R.id.Estadísticas -> {
                    binding.drawerLayout.closeDrawers()
                    findNavController(R.id.nav_host_fragment).navigate(R.id.statisticsFragment)
                    true
                }
                else -> NavigationUI.onNavDestinationSelected(item, navController).also {
                    binding.drawerLayout.closeDrawers()
                }
            }
        }
        val spinner = binding.toolbar.findViewById<Spinner>(R.id.spinnerFilter)

     /*   spinner.adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            resources.getStringArray(R.array.filter_episodes)
        )*/
    }

    override fun onSupportNavigateUp(): Boolean {
        return navController.navigateUp(appBarConfiguration)
    }

    private fun showAboutDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_about, null)

        AlertDialog.Builder(this)
            .setView(dialogView)
            .setPositiveButton("OK", null)
            .show()
    }


}
