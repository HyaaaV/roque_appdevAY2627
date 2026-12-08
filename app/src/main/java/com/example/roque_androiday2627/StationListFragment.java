package com.example.roque_androiday2627;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.example.roque_androiday2627.databinding.FragmentStationListBinding;
import java.util.ArrayList;
import java.util.List;

public class StationListFragment extends Fragment {

    private static final String FILTER_ALL = "ALL";
    private static final String FILTER_NEEDS_CHECK = "NEEDS_CHECK";
    private static final String FILTER_ISSUES = "ISSUES";
    private FragmentStationListBinding binding;
    private StationAdapter adapter;
    private final List<Workstation> masterList = new ArrayList<>();
    private String currentFilter = FILTER_ALL;

    private final ActivityResultLauncher<Intent> detailLauncher =

            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {

                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {

                    Intent data = result.getData();

                    String id = data.getStringExtra(StationDetailActivity.EXTRA_STATION_ID);

                    String newStatus = data.getStringExtra(StationDetailActivity.EXTRA_STATUS);

                    String newNote = data.getStringExtra(StationDetailActivity.EXTRA_ISSUE_NOTE);

                    for (Workstation w : masterList) {

                        if (w.getId().equals(id)) {

                            if (newStatus != null) {

                                w.setStatus(newStatus);

                            }

                            if (newNote != null) {

                                w.setIssueNote(newNote);

                            }

                            break;

                        }

                    }

                    applyCurrentFilter();

                    Toast.makeText(requireContext(), "Inspection saved: " + newStatus, Toast.LENGTH_SHORT).show();

                }

            });

    @Nullable

    @Override

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,

                             @Nullable Bundle savedInstanceState) {

        binding = FragmentStationListBinding.inflate(inflater, container, false);

        return binding.getRoot();

    }

    @Override

    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

        if (masterList.isEmpty()) {

            seedSampleStations();

        }

        adapter = new StationAdapter(station -> {

            Intent intent = new Intent(requireContext(), StationDetailActivity.class);

            intent.putExtra(StationDetailActivity.EXTRA_STATION_ID, station.getId());

            intent.putExtra(StationDetailActivity.EXTRA_STATION_CODE, station.getStationCode());

            intent.putExtra(StationDetailActivity.EXTRA_LAB_ROOM, station.getLabRoom());

            intent.putExtra(StationDetailActivity.EXTRA_STATUS, station.getStatus());

            intent.putExtra(StationDetailActivity.EXTRA_ISSUE_NOTE, station.getIssueNote());

            detailLauncher.launch(intent);

        });

        binding.rvStations.setLayoutManager(new LinearLayoutManager(requireContext()));

        binding.rvStations.setAdapter(adapter);

        applyCurrentFilter();

        binding.btnFilterAll.setOnClickListener(v -> {

            currentFilter = FILTER_ALL;

            applyCurrentFilter();

        });

        binding.btnFilterNeedsCheck.setOnClickListener(v -> {

            currentFilter = FILTER_NEEDS_CHECK;

            applyCurrentFilter();

        });

        binding.btnFilterIssue.setOnClickListener(v -> {

            currentFilter = FILTER_ISSUES;

            applyCurrentFilter();

        });

    }

    private void applyCurrentFilter() {

        if (FILTER_ALL.equals(currentFilter)) {

            adapter.setItems(masterList);

            return;

        }

        List<Workstation> filtered = new ArrayList<>();

        for (Workstation w : masterList) {

            if (FILTER_NEEDS_CHECK.equals(currentFilter)
                    && "Needs Check".equalsIgnoreCase(w.getStatus())) {

                filtered.add(w);

            } else if (FILTER_ISSUES.equals(currentFilter)
                    && ("Issue Logged".equalsIgnoreCase(w.getStatus())

                    || "Needs Check".equalsIgnoreCase(w.getStatus()))) {

                filtered.add(w);

            }

        }

        adapter.setItems(filtered);

    }

    private void seedSampleStations() {

        masterList.clear();

        masterList.add(new Workstation("1", "PC-01", "CompLab 1", "Ready", "OK"));

        masterList.add(new Workstation("2", "PC-02", "CompLab 1", "Needs Check", "Monitor flicker"));

        masterList.add(new Workstation("3", "PC-03", "CompLab 2", "Issue Logged", "ADB unauthorized"));

    }

    @Override

    public void onDestroyView() {

        super.onDestroyView();

        binding = null;

    }

}
