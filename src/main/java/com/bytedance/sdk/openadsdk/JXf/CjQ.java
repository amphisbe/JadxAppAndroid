package com.bytedance.sdk.openadsdk.JXf;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.JXf.cMH;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends ViewGroup implements cMH.JXf {
    private final cMH ZAy;

    public CjQ(Context context, cMH cmh) {
        super(context);
        this.ZAy = cmh;
        cmh.ZAy(this);
    }

    private View ed(FilterWord filterWord) {
        TextView textView = new TextView(getContext());
        textView.setTag(filterWord);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        int iEd = DZJ.ed(getContext(), 8.0f);
        marginLayoutParams.leftMargin = iEd;
        marginLayoutParams.bottomMargin = iEd;
        textView.setTextColor(ZAy());
        textView.setText(filterWord.getName());
        textView.setPadding(iEd, iEd, iEd, iEd);
        textView.setBackground(ed());
        textView.setSelected(false);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.JXf.CjQ.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CjQ.this.ZAy != null) {
                    if (view.isSelected()) {
                        CjQ.this.ZAy.ZAy(cMH.ZAy);
                        return;
                    }
                    Object tag = view.getTag();
                    if (tag instanceof FilterWord) {
                        CjQ.this.ZAy.ZAy((FilterWord) tag);
                    }
                }
            }
        });
        textView.setSelected(false);
        textView.setLayoutParams(marginLayoutParams);
        return textView;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        int i12;
        int childCount = getChildCount();
        int i13 = i10 - i7;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < childCount) {
            View childAt = getChildAt(i14);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i17 = i14 != 0 ? marginLayoutParams.leftMargin : 0;
            if (measuredWidth + i17 + i15 < i13) {
                i12 = i15 + i17;
            } else {
                i16 += marginLayoutParams.bottomMargin + measuredHeight;
                i12 = 0;
            }
            childAt.layout(i12, marginLayoutParams.topMargin + i16, i12 + measuredWidth, measuredHeight + i16);
            i15 = i12 + measuredWidth + marginLayoutParams.rightMargin;
            i14++;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i9) {
        View.MeasureSpec.getMode(i7);
        View.MeasureSpec.getMode(i9);
        int size = View.MeasureSpec.getSize(i7);
        View.MeasureSpec.getSize(i9);
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < getChildCount()) {
            View childAt = getChildAt(i10);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            measureChild(childAt, i7, i9);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i13 = i10 != 0 ? marginLayoutParams.leftMargin : 0;
            int i14 = (measuredWidth + i13) + i12 < size ? i12 + i13 : 0;
            if (i14 == 0) {
                i11 += measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
            i12 = i14 + measuredWidth + marginLayoutParams.rightMargin;
            i10++;
        }
        setMeasuredDimension(size, i11);
    }

    public void ZAy(List<FilterWord> list) {
        if (list == null) {
            return;
        }
        for (int i7 = 0; i7 < list.size(); i7++) {
            FilterWord filterWord = list.get(i7);
            if (filterWord != null) {
                addView(ed(filterWord));
            }
        }
    }

    private ColorStateList ZAy() {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_selected}, new int[0]}, new int[]{Color.rgb(255, 44, 85), -16777216});
    }

    @Override // com.bytedance.sdk.openadsdk.JXf.cMH.JXf
    public void ZAy(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt != null) {
                if (cMH.ZAy.equals(filterWord)) {
                    childAt.setSelected(false);
                } else {
                    childAt.setSelected(filterWord.equals(childAt.getTag()));
                }
            }
        }
    }

    private Drawable ed() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fEd = DZJ.ed(getContext(), 5.0f);
        gradientDrawable.setCornerRadius(fEd);
        gradientDrawable.setColor(Color.parseColor("#0D000000"));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setStroke(DZJ.ed(getContext(), 1.0f), Color.parseColor("#FE2C55"));
        gradientDrawable2.setCornerRadius(fEd);
        gradientDrawable2.setColor(Color.parseColor("#12FE2C55"));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }
}
