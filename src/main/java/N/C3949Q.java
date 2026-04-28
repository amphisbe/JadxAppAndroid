package n;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

/* JADX INFO: renamed from: n.Q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3949Q extends View.BaseSavedState {
    public static final Parcelable.Creator<C3949Q> CREATOR = new d1.j(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f34634a;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeByte(this.f34634a ? (byte) 1 : (byte) 0);
    }
}
