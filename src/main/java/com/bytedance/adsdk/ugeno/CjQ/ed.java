package com.bytedance.adsdk.ugeno.CjQ;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed {
    private final DataSetObservable ZAy = new DataSetObservable();
    private DataSetObserver ed;

    public void JXf() {
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.ed;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.ZAy.notifyChanged();
    }

    public float ZAy(int i7) {
        return 1.0f;
    }

    public abstract int ZAy();

    public abstract boolean ZAy(View view, Object obj);

    public Parcelable ed() {
        return null;
    }

    public int ZAy(Object obj) {
        return -1;
    }

    public Object ZAy(ViewGroup viewGroup, int i7) {
        return ZAy((View) viewGroup, i7);
    }

    public void ZAy(ViewGroup viewGroup, int i7, Object obj) {
        ZAy((View) viewGroup, i7, obj);
    }

    @Deprecated
    public Object ZAy(View view, int i7) {
        throw new UnsupportedOperationException("Required method instantiateItem was not overridden");
    }

    @Deprecated
    public void ZAy(View view, int i7, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public void ZAy(DataSetObserver dataSetObserver) {
        synchronized (this) {
            this.ed = dataSetObserver;
        }
    }
}
