package com.example.stylenestcloth;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;
import com.example.stylenestcloth.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Set the toolbar as the ActionBar for title management and back button
        setSupportActionBar(binding.toolbar);

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        
        if (navHostFragment != null) {
            NavController navController = navHostFragment.getNavController();
            
            // Link Bottom Navigation with NavController
            NavigationUI.setupWithNavController(binding.bottomNavigation, navController);
            
            // Link ActionBar with NavController (handles title and back button)
            NavigationUI.setupActionBarWithNavController(this, navController);

            // Dynamically manage visibility of UI components based on the current screen
            navController.addOnDestinationChangedListener((controller, destination, arguments) -> {
                int id = destination.getId();
                
                // Hide Bottom Navigation on Auth, Splash, Admin, and Product Management screens
                if (id == R.id.splashFragment || id == R.id.loginFragment || 
                    id == R.id.signUpFragment || id == R.id.adminFragment ||
                    id == R.id.productDetailFragment || id == R.id.editProductFragment) {
                    binding.bottomNavigation.setVisibility(View.GONE);
                } else {
                    binding.bottomNavigation.setVisibility(View.VISIBLE);
                }

                // Hide Toolbar on Splash screen for a true full-screen experience
                if (id == R.id.splashFragment) {
                    if (getSupportActionBar() != null) getSupportActionBar().hide();
                } else {
                    if (getSupportActionBar() != null) getSupportActionBar().show();
                }
            });
        }
    }

    @Override
    public boolean onSupportNavigateUp() {
        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment != null) {
            return navHostFragment.getNavController().navigateUp() || super.onSupportNavigateUp();
        }
        return super.onSupportNavigateUp();
    }
}