package b1;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import c.BinderC1017c;
import c.C1015a;
import c.C1018d;
import c.InterfaceC1016b;
import c1.C1024a;
import c1.C1025b;
import c1.C1026c;
import c1.C1027d;
import c1.C1028e;
import com.facebook.B;
import com.facebook.C1135a;
import com.facebook.C2992h;
import com.facebook.C2993i;
import com.facebook.C3013j;
import com.facebook.I;
import com.facebook.t;
import d1.C3298a;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0827b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10448a;

    public /* synthetic */ C0827b(int i7) {
        this.f10448a = i7;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        InterfaceC1016b interfaceC1016b;
        switch (this.f10448a) {
            case 0:
                return new C0828c(source);
            case 1:
                return new C0829d(source);
            case 2:
                return new C0830e(source);
            case 3:
                return new C0831f(source);
            case 4:
                return new C0832g(source);
            case 5:
                return new l(source);
            case 6:
                return new m(source);
            case 7:
                return new n(source);
            case 8:
                return new o(source);
            case 9:
                return new p(source);
            case 10:
                C1018d c1018d = new C1018d();
                IBinder strongBinder = source.readStrongBinder();
                int i7 = BinderC1017c.f11916b;
                if (strongBinder == null) {
                    interfaceC1016b = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC1016b.f11915k8);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1016b)) {
                        C1015a c1015a = new C1015a();
                        c1015a.f11914a = strongBinder;
                        interfaceC1016b = c1015a;
                    } else {
                        interfaceC1016b = (InterfaceC1016b) iInterfaceQueryLocalInterface;
                    }
                }
                c1018d.f11918a = interfaceC1016b;
                return c1018d;
            case 11:
                return new C1024a(source);
            case 12:
                return new C1025b(source);
            case 13:
                ArrayList arrayList = new ArrayList();
                source.readList(arrayList, C1026c.class.getClassLoader());
                return new C1027d(arrayList);
            case 14:
                return new C1026c(source.readLong(), source.readLong(), source.readInt());
            case 15:
                return new C1028e(source);
            case 16:
                Intrinsics.checkNotNullParameter(source, "source");
                return new C1135a(source);
            case 17:
                Intrinsics.checkNotNullParameter(source, "source");
                return new C2992h(source);
            case 18:
                Intrinsics.checkNotNullParameter(source, "source");
                return new C2993i(source);
            case 19:
                Intrinsics.checkNotNullParameter(source, "source");
                return new C3013j(source);
            case 20:
                Intrinsics.checkNotNullParameter(source, "parcel");
                return new t(source.readInt(), source.readInt(), source.readInt(), source.readString(), source.readString(), source.readString(), source.readString(), null, null, false);
            case 21:
                Intrinsics.checkNotNullParameter(source, "source");
                return new B(source);
            case 22:
                Intrinsics.checkNotNullParameter(source, "source");
                return new I(source);
            case 23:
                return new com.google.android.material.datepicker.b((com.google.android.material.datepicker.o) source.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), (com.google.android.material.datepicker.o) source.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), (com.google.android.material.datepicker.d) source.readParcelable(com.google.android.material.datepicker.d.class.getClassLoader()), (com.google.android.material.datepicker.o) source.readParcelable(com.google.android.material.datepicker.o.class.getClassLoader()), source.readInt());
            case 24:
                return new com.google.android.material.datepicker.d(source.readLong());
            case 25:
                return com.google.android.material.datepicker.o.a(source.readInt(), source.readInt());
            case 26:
                return new C3298a(source);
            case 27:
                return new d1.e(source);
            case 28:
                return new d1.f();
            default:
                return new d1.i(source);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f10448a) {
            case 0:
                return new C0828c[i7];
            case 1:
                return new C0829d[i7];
            case 2:
                return new C0830e[i7];
            case 3:
                return new C0831f[i7];
            case 4:
                return new C0832g[i7];
            case 5:
                return new l[i7];
            case 6:
                return new m[i7];
            case 7:
                return new n[i7];
            case 8:
                return new o[i7];
            case 9:
                return new p[i7];
            case 10:
                return new C1018d[i7];
            case 11:
                return new C1024a[i7];
            case 12:
                return new C1025b[i7];
            case 13:
                return new C1027d[i7];
            case 14:
                return new C1026c[i7];
            case 15:
                return new C1028e[i7];
            case 16:
                return new C1135a[i7];
            case 17:
                return new C2992h[i7];
            case 18:
                return new C2993i[i7];
            case 19:
                return new C3013j[i7];
            case 20:
                return new t[i7];
            case 21:
                return new B[i7];
            case 22:
                return new I[i7];
            case 23:
                return new com.google.android.material.datepicker.b[i7];
            case 24:
                return new com.google.android.material.datepicker.d[i7];
            case 25:
                return new com.google.android.material.datepicker.o[i7];
            case 26:
                return new C3298a[i7];
            case 27:
                return new d1.e[i7];
            case 28:
                return new d1.f[i7];
            default:
                return new d1.i[i7];
        }
    }
}
