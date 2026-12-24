package com.osh.ui.dashboard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.tabs.TabLayout;
import com.osh.activity.MainActivity;
import com.osh.databinding.FragmentDashboardBinding;
import com.osh.core.service.IServiceContext;

public class DashboardFragment extends Fragment {

    private FragmentDashboardBinding binding;

    private IServiceContext serviceContext;

    public DashboardFragment() {
    }

    public DashboardFragment(IServiceContext serviceContext) {
        this.serviceContext = serviceContext;
    }

    public static Fragment newInstance(IServiceContext serviceContext) {
        return new DashboardFragment(serviceContext);
    }

    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        MainActivity mainActivity = (MainActivity) getActivity();
        serviceContext = mainActivity.getServiceContext();

        DashboardViewModel dashboardViewModel = new ViewModelProvider(mainActivity, new DashboardViewModelFactory(serviceContext.getValueService())).get(DashboardViewModel.class);

        binding = FragmentDashboardBinding.inflate(inflater, container, false);

        configureWebView(binding.systemOverviewWebView, "http://192.168.177.1:8080/systemOverview?mode=light");
        configureWebView(binding.statusOverviewWebView, "http://192.168.177.1:8080/statusOverview?mode=light");

        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    binding.systemOverviewWebView.setVisibility(View.VISIBLE);
                    binding.statusOverviewWebView.setVisibility(View.GONE);
                } else if (tab.getPosition() == 1) {
                    binding.systemOverviewWebView.setVisibility(View.GONE);
                    binding.statusOverviewWebView.setVisibility(View.VISIBLE);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
            }
        });

        View root = binding.getRoot();

        return root;
    }

    private void configureWebView(WebView webView, String url) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDomStorageEnabled(true);
        webView.loadUrl(url);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}