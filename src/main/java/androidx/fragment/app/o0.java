package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements Parcelable {
    public static final Parcelable.Creator<o0> CREATOR = new A5.f(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f10101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10102e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f10103f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f10104g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10105h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10106i;
    public final boolean j;
    public final boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f10107l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f10108m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f10109n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10110o;

    public o0(Fragment fragment) {
        this.f10098a = fragment.getClass().getName();
        this.f10099b = fragment.mWho;
        this.f10100c = fragment.mFromLayout;
        this.f10101d = fragment.mInDynamicContainer;
        this.f10102e = fragment.mFragmentId;
        this.f10103f = fragment.mContainerId;
        this.f10104g = fragment.mTag;
        this.f10105h = fragment.mRetainInstance;
        this.f10106i = fragment.mRemoving;
        this.j = fragment.mDetached;
        this.k = fragment.mHidden;
        this.f10107l = fragment.mMaxState.ordinal();
        this.f10108m = fragment.mTargetWho;
        this.f10109n = fragment.mTargetRequestCode;
        this.f10110o = fragment.mUserVisibleHint;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentState{");
        sb2.append(this.f10098a);
        sb2.append(" (");
        sb2.append(this.f10099b);
        sb2.append(")}:");
        if (this.f10100c) {
            sb2.append(" fromLayout");
        }
        if (this.f10101d) {
            sb2.append(" dynamicContainer");
        }
        int i7 = this.f10103f;
        if (i7 != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(i7));
        }
        String str = this.f10104g;
        if (str != null && !str.isEmpty()) {
            sb2.append(" tag=");
            sb2.append(str);
        }
        if (this.f10105h) {
            sb2.append(" retainInstance");
        }
        if (this.f10106i) {
            sb2.append(" removing");
        }
        if (this.j) {
            sb2.append(" detached");
        }
        if (this.k) {
            sb2.append(" hidden");
        }
        String str2 = this.f10108m;
        if (str2 != null) {
            sb2.append(" targetWho=");
            sb2.append(str2);
            sb2.append(" targetRequestCode=");
            sb2.append(this.f10109n);
        }
        if (this.f10110o) {
            sb2.append(" userVisibleHint");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeString(this.f10098a);
        parcel.writeString(this.f10099b);
        parcel.writeInt(this.f10100c ? 1 : 0);
        parcel.writeInt(this.f10101d ? 1 : 0);
        parcel.writeInt(this.f10102e);
        parcel.writeInt(this.f10103f);
        parcel.writeString(this.f10104g);
        parcel.writeInt(this.f10105h ? 1 : 0);
        parcel.writeInt(this.f10106i ? 1 : 0);
        parcel.writeInt(this.j ? 1 : 0);
        parcel.writeInt(this.k ? 1 : 0);
        parcel.writeInt(this.f10107l);
        parcel.writeString(this.f10108m);
        parcel.writeInt(this.f10109n);
        parcel.writeInt(this.f10110o ? 1 : 0);
    }

    public o0(Parcel parcel) {
        this.f10098a = parcel.readString();
        this.f10099b = parcel.readString();
        this.f10100c = parcel.readInt() != 0;
        this.f10101d = parcel.readInt() != 0;
        this.f10102e = parcel.readInt();
        this.f10103f = parcel.readInt();
        this.f10104g = parcel.readString();
        this.f10105h = parcel.readInt() != 0;
        this.f10106i = parcel.readInt() != 0;
        this.j = parcel.readInt() != 0;
        this.k = parcel.readInt() != 0;
        this.f10107l = parcel.readInt();
        this.f10108m = parcel.readString();
        this.f10109n = parcel.readInt();
        this.f10110o = parcel.readInt() != 0;
    }
}
