package d6;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import f0.AbstractC3419b;

/* JADX INFO: renamed from: d6.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3315A extends AbstractC3419b {
    public static final Parcelable.Creator<C3315A> CREATOR = new I5.e(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f31042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f31043b;

    public C3315A(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f31042a = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f31043b = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f31042a) + "}";
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        TextUtils.writeToParcel(this.f31042a, parcel, i7);
        parcel.writeInt(this.f31043b ? 1 : 0);
    }
}
