package org.test.wizardlyapp.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import org.test.mysuperapp.R;
import org.test.mysuperapp.databinding.ActMainBinding;
import org.test.wizardlyapp.fragments.BoysFragment;
import org.test.wizardlyapp.fragments.GirlsFragment;
import org.test.wizardlyapp.fragments.MPageFragment;
import org.test.wizardlyapp.fragments.TeachersFragment;

public class MainActivity extends AppCompatActivity {

    ActMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (savedInstanceState == null) {
            replaceFragment(new MPageFragment());
        }

        // Установка обработки нажатий элементов нижней навигации
        binding.bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.boys) {
                replaceFragment(new BoysFragment());
            } else if (itemId == R.id.girls) {
                replaceFragment(new GirlsFragment());
            } else if (itemId == R.id.teachers) {
                replaceFragment(new TeachersFragment());
            } else if (itemId == R.id.mpage) {
                replaceFragment(new MPageFragment());
            }
            return true;
        });
    }

    // Метод замены текущего фрагмента новым
    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.main, fragment);
        fragmentTransaction.addToBackStack(null);
        fragmentTransaction.commit();
    }
}
