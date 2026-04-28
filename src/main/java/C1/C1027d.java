package c1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.ArrayList;
import y0.E;

/* JADX INFO: renamed from: c1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1027d implements E {
    public static final Parcelable.Creator<C1027d> CREATOR = new C0827b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11944a;

    public C1027d(ArrayList arrayList) {
        this.f11944a = arrayList;
        boolean z3 = false;
        if (!arrayList.isEmpty()) {
            long j = ((C1026c) arrayList.get(0)).f11942b;
            int i7 = 1;
            while (true) {
                if (i7 >= arrayList.size()) {
                    break;
                }
                if (((C1026c) arrayList.get(i7)).f11941a < j) {
                    z3 = true;
                    break;
                } else {
                    j = ((C1026c) arrayList.get(i7)).f11942b;
                    i7++;
                }
            }
        }
        A0.b.e(!z3);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1027d.class != obj.getClass()) {
            return false;
        }
        return this.f11944a.equals(((C1027d) obj).f11944a);
    }

    public final int hashCode() {
        return this.f11944a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f11944a);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21);
        sb2.append("SlowMotion: segments=");
        sb2.append(strValueOf);
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeList(this.f11944a);
    }
}
