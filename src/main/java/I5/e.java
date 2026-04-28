package I5;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.I;
import d6.C3315A;
import f0.AbstractC3419b;
import n.Z0;
import n.l1;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements Parcelable.ClassLoaderCreator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4037a;

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f4037a) {
            case 0:
                return new f(parcel, classLoader);
            case 1:
                return new J5.b(parcel, classLoader);
            case 2:
                return new R5.a(parcel, classLoader);
            case 3:
                return new a6.c(parcel, classLoader);
            case 4:
                return new I(parcel, classLoader);
            case 5:
                return new androidx.viewpager.widget.k(parcel, classLoader);
            case 6:
                return new C3315A(parcel, classLoader);
            case 7:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbstractC3419b.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 8:
                return new Z0(parcel, classLoader);
            case 9:
                return new l1(parcel, classLoader);
            default:
                return new z.g(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f4037a) {
            case 0:
                return new f[i7];
            case 1:
                return new J5.b[i7];
            case 2:
                return new R5.a[i7];
            case 3:
                return new a6.c[i7];
            case 4:
                return new I[i7];
            case 5:
                return new androidx.viewpager.widget.k[i7];
            case 6:
                return new C3315A[i7];
            case 7:
                return new AbstractC3419b[i7];
            case 8:
                return new Z0[i7];
            case 9:
                return new l1[i7];
            default:
                return new z.g[i7];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f4037a) {
            case 0:
                return new f(parcel, (ClassLoader) null);
            case 1:
                return new J5.b(parcel, null);
            case 2:
                return new R5.a(parcel, null);
            case 3:
                return new a6.c(parcel, (ClassLoader) null);
            case 4:
                return new I(parcel, null);
            case 5:
                return new androidx.viewpager.widget.k(parcel, null);
            case 6:
                return new C3315A(parcel, null);
            case 7:
                if (parcel.readParcelable(null) == null) {
                    return AbstractC3419b.EMPTY_STATE;
                }
                throw new IllegalStateException("superState must be null");
            case 8:
                return new Z0(parcel, null);
            case 9:
                return new l1(parcel, null);
            default:
                return new z.g(parcel, null);
        }
    }
}
