package com.bytedance.sdk.openadsdk.JXf;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.utils.DZJ;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends ScrollView {
    private final cMH ZAy;
    private final com.bytedance.sdk.openadsdk.core.ys.ys ed;

    public HFI(Context context, cMH cmh) {
        super(context);
        this.ZAy = cmh;
        com.bytedance.sdk.openadsdk.core.ys.ys ysVar = new com.bytedance.sdk.openadsdk.core.ys.ys(context);
        this.ed = ysVar;
        ysVar.setOrientation(1);
        addView(ysVar, new FrameLayout.LayoutParams(-1, -2));
        if (cmh.CjQ() == 0) {
            ZAy();
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setVerticalScrollBarEnabled(false);
    }

    private static List<FilterWord> JXf(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        int i7 = 0;
        int i9 = -1;
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).hasSecondOptions()) {
                i9 = i10;
            }
        }
        if (i9 != -1 && i9 <= list.size()) {
            i7 = i9;
        }
        FilterWord filterWord = list.get(i7);
        Iterator<FilterWord> it = list.iterator();
        while (it.hasNext()) {
            FilterWord next = it.next();
            if (!next.hasSecondOptions()) {
                filterWord.addOption(next);
                it.remove();
            }
        }
        return list;
    }

    private void ZAy() {
        if (this.ZAy.CjQ() != 0) {
            return;
        }
        this.ZAy.ZAy(DZJ.JXf(getContext()), DZJ.ys(getContext()));
    }

    private void ed(List<FilterWord> list) {
        this.ed.removeAllViews();
        for (int i7 = 0; i7 < list.size(); i7++) {
            FilterWord filterWord = list.get(i7);
            if (filterWord != null) {
                this.ed.addView(new qQ(getContext(), filterWord, this.ZAy));
            }
            if (i7 < list.size() - 1) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                int iEd = DZJ.ed(getContext(), this.ZAy.JEb() ? 16.0f : 8.0f);
                layoutParams.topMargin = iEd;
                layoutParams.bottomMargin = iEd;
                this.ed.addView(new par(getContext()), layoutParams);
            }
        }
    }

    public void ZAy(List<FilterWord> list) {
        List<FilterWord> listJXf = JXf(list);
        if (listJXf == null) {
            return;
        }
        ed(listJXf);
    }
}
