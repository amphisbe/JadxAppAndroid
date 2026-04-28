package A5;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Parcelable {
    public static final Parcelable.Creator<k> CREATOR = new f(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f232b;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SavedState{mAnchorPosition=");
        sb2.append(this.f231a);
        sb2.append(", mAnchorOffset=");
        return com.mbridge.msdk.video.bt.component.e.h(sb2, this.f232b, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f231a);
        parcel.writeInt(this.f232b);
    }
}
