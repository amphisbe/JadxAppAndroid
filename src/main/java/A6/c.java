package a6;

import I5.e;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends AbstractC3419b {
    public static final Parcelable.Creator<c> CREATOR = new e(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9117a;

    public c(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f9117a = parcel.readInt();
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f9117a);
    }

    public c(AbsSavedState absSavedState, SideSheetBehavior sideSheetBehavior) {
        super(absSavedState);
        this.f9117a = sideSheetBehavior.f20303h;
    }
}
