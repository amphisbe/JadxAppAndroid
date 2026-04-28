package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import h0.AbstractC3564c;
import h0.AbstractC3574m;
import j0.AbstractC3694a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends AbstractC3564c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f9727a = new SparseIntArray(0);

    @Override // h0.AbstractC3564c
    public final List a() {
        return new ArrayList(0);
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m b(int i7, View view) {
        if (f9727a.get(i7) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m c(View[] viewArr, int i7) {
        if (viewArr.length != 0 && f9727a.get(i7) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final int d(String str) {
        Integer num;
        if (str == null || (num = (Integer) AbstractC3694a.f33290a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
