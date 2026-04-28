package com.bytedance.adsdk.ugeno.ys;

import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface ZAy {
    int ZAy(int i7, int i9, int i10);

    int ZAy(View view);

    int ZAy(View view, int i7, int i9);

    View ZAy(int i7);

    void ZAy(View view, int i7, int i9, JXf jXf);

    void ZAy(JXf jXf);

    boolean ZAy();

    int ed(int i7, int i9, int i10);

    View ed(int i7);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List<JXf> getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getMaxLine();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    void setFlexLines(List<JXf> list);
}
