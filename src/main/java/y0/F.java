package y0;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class F implements Parcelable {
    public static final Parcelable.Creator<F> CREATOR = new d1.j(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final E[] f38973a;

    public F(E... eArr) {
        this.f38973a = eArr;
    }

    public final F a(E... eArr) {
        if (eArr.length == 0) {
            return this;
        }
        int i7 = A0.A.f7a;
        E[] eArr2 = this.f38973a;
        Object[] objArrCopyOf = Arrays.copyOf(eArr2, eArr2.length + eArr.length);
        System.arraycopy(eArr, 0, objArrCopyOf, eArr2.length, eArr.length);
        return new F((E[]) objArrCopyOf);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || F.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f38973a, ((F) obj).f38973a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f38973a);
    }

    public final String toString() {
        String strValueOf = String.valueOf(Arrays.toString(this.f38973a));
        return strValueOf.length() != 0 ? "entries=".concat(strValueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        E[] eArr = this.f38973a;
        parcel.writeInt(eArr.length);
        for (E e2 : eArr) {
            parcel.writeParcelable(e2, 0);
        }
    }

    public F(ArrayList arrayList) {
        this.f38973a = (E[]) arrayList.toArray(new E[0]);
    }

    public F(Parcel parcel) {
        this.f38973a = new E[parcel.readInt()];
        int i7 = 0;
        while (true) {
            E[] eArr = this.f38973a;
            if (i7 >= eArr.length) {
                return;
            }
            eArr[i7] = (E) parcel.readParcelable(E.class.getClassLoader());
            i7++;
        }
    }
}
