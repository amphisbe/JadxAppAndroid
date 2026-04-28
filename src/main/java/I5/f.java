package I5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.AbsSavedState;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends AbstractC3419b {
    public static final Parcelable.Creator<f> CREATOR = new e(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f4042e;

    public f(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f4038a = parcel.readInt();
        this.f4039b = parcel.readInt();
        this.f4040c = parcel.readInt() == 1;
        this.f4041d = parcel.readInt() == 1;
        this.f4042e = parcel.readInt() == 1;
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f4038a);
        parcel.writeInt(this.f4039b);
        parcel.writeInt(this.f4040c ? 1 : 0);
        parcel.writeInt(this.f4041d ? 1 : 0);
        parcel.writeInt(this.f4042e ? 1 : 0);
    }

    public f(AbsSavedState absSavedState, BottomSheetBehavior bottomSheetBehavior) {
        super(absSavedState);
        this.f4038a = bottomSheetBehavior.f20105L;
        this.f4039b = bottomSheetBehavior.f20128e;
        this.f4040c = bottomSheetBehavior.f20122b;
        this.f4041d = bottomSheetBehavior.f20102I;
        this.f4042e = bottomSheetBehavior.f20103J;
    }
}
