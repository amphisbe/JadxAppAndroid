package R5;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends AbstractC3419b {
    public static final Parcelable.Creator<a> CREATOR = new I5.e(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6963a;

    public a(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f6963a = parcel.readInt() == 1;
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f6963a ? 1 : 0);
    }
}
