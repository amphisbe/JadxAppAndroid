package J5;

import I5.e;
import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes3.dex */
public final class b extends AbstractC3419b {
    public static final Parcelable.Creator<b> CREATOR = new e(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f4396a;

    public b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        if (classLoader == null) {
            b.class.getClassLoader();
        }
        this.f4396a = parcel.readInt() == 1;
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeInt(this.f4396a ? 1 : 0);
    }
}
