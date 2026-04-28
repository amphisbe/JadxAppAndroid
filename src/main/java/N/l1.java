package n;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends AbstractC3419b {
    public static final Parcelable.Creator<l1> CREATOR = new I5.e(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34763a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f34764b;

    public l1(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f34763a = parcel.readInt();
        this.f34764b = parcel.readInt() != 0;
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f34763a);
        parcel.writeInt(this.f34764b ? 1 : 0);
    }
}
