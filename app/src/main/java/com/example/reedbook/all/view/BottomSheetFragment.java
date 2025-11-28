package com.example.reedbook.all.view;


import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;

import androidx.core.content.ContextCompat;

import com.example.reedbook.R;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;

public class BottomSheetFragment extends BottomSheetDialogFragment {
    public Dialog  onCreateDialog(Bundle savedInstanceState){
        if(getActivity()==null){
            return super.onCreateDialog(savedInstanceState);
        }
        BottomSheetDialog dialog=new BottomSheetDialog(getActivity());
        dialog.setContentView(R.layout.bottom_sheet_layout);
        View bottomSheetView = dialog.findViewById(android.R.id.content);
        FrameLayout bottomSheet =dialog.findViewById(
                com.google.android.material.R.id.design_bottom_sheet
        );
        BottomSheetBehavior<FrameLayout> behavior = BottomSheetBehavior.from(bottomSheet);
        behavior.setDraggable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            // 关键：设置导航栏颜色与 BottomSheet 背景一致
            window.setNavigationBarColor(ContextCompat.getColor(requireContext(), R.color.white));
        }

        return dialog;
    }
    private int dpToPx(float dp) {
        return (int) (dp * getResources().getDisplayMetrics().density + 0.5f);
    }
}
