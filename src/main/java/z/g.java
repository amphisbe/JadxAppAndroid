package z;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import f0.AbstractC3419b;

/* JADX INFO: loaded from: classes.dex */
public final class g extends AbstractC3419b {
    public static final Parcelable.Creator<g> CREATOR = new I5.e(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f39844a;

    public g(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        int i7 = parcel.readInt();
        int[] iArr = new int[i7];
        parcel.readIntArray(iArr);
        Parcelable[] parcelableArray = parcel.readParcelableArray(classLoader);
        this.f39844a = new SparseArray(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            this.f39844a.append(iArr[i9], parcelableArray[i9]);
        }
    }

    @Override // f0.AbstractC3419b, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        SparseArray sparseArray = this.f39844a;
        int size = sparseArray != null ? sparseArray.size() : 0;
        parcel.writeInt(size);
        int[] iArr = new int[size];
        Parcelable[] parcelableArr = new Parcelable[size];
        for (int i9 = 0; i9 < size; i9++) {
            iArr[i9] = this.f39844a.keyAt(i9);
            parcelableArr[i9] = (Parcelable) this.f39844a.valueAt(i9);
        }
        parcel.writeIntArray(iArr);
        parcel.writeParcelableArray(parcelableArr, i7);
    }
}
