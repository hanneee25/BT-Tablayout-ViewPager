package com.example.viewpayer;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;

// Lưu ý: FragmentPagerAdapter deprecated cho AndroidX, nhưng nếu bạn muốn dùng ViewPager cũ thì vẫn hoạt động.
// Sử dụng BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT để lifecycle fragment đúng.
public class ViewPagerAdapter extends FragmentPagerAdapter {

    public ViewPagerAdapter(@NonNull FragmentManager fm) {
        super(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT);
    }

    @NonNull
    @Override
    public Fragment getItem(int position) {
        switch (position) {
            case 0: return new HomeFragment();
            case 1: return new SearchFragment();
            case 2: return new ProfileFragment();
            default: return new HomeFragment();
        }
    }

    @Override
    public int getCount() {
        return 3; // số tab
    }

    @Override
    public CharSequence getPageTitle(int position) {
        switch(position) {
            case 0: return "Home";
            case 1: return "Search";
            case 2: return "Profile";
            default: return "";
        }
    }
}
