package n;

import android.os.Parcel;
import android.os.Parcelable;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 extends AbstractC3419b {
    public static final Parcelable.Creator<Z0> CREATOR = new I5.e(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34660a;

    public Z0(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f34660a = ((Boolean) parcel.readValue(null)).booleanValue();
    }

    public final String toString() {
        return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f34660a + "}";
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeValue(Boolean.valueOf(this.f34660a));
    }
}
