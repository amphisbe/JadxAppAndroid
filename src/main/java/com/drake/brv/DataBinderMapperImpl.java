package com.drake.brv;

import android.util.SparseIntArray;
import android.view.View;
import h0.AbstractC3564c;
import h0.AbstractC3574m;
import java.util.ArrayList;
import java.util.List;
import r3.e;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC3564c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f19144a = new SparseIntArray(0);

    @Override // h0.AbstractC3564c
    public final List a() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m b(int i7, View view) {
        if (f19144a.get(i7) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m c(View[] viewArr, int i7) {
        if (viewArr.length != 0 && f19144a.get(i7) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final int d(String str) {
        Integer num;
        if (str == null || (num = (Integer) e.f36906a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
