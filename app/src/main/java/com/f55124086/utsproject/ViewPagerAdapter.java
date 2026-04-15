package com.f55124086.utsproject;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

import com.f55124086.utsproject.InputFragment;
import com.f55124086.utsproject.ListFragment;

public class ViewPagerAdapter extends FragmentPagerAdapter {

    private final String[] tabTitles = {"Input Data", "Daftar", "Profil"};

    public ViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0: return new InputFragment();
            case 1: return new ListFragment();
            case 2: return new ProfileFragment();
            default: return new InputFragment();
        }
    }

    @Override
    public int getCount() {
        return tabTitles.length;
    }

    @Nullable
    @Override
    public CharSequence getPageTitle(int position) {
        return tabTitles[position];
    }
}