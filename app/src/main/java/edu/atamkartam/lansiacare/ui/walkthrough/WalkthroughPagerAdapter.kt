// ui/walkthrough/WalkthroughPagerAdapter.kt
package edu.atamkartam.lansiacare.ui.walkthrough

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class WalkthroughPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 3 // This corresponds to the number of walkthrough pages

    override fun createFragment(position: Int): Fragment {
        return WalkthroughPageFragment.newInstance(position)
    }
}