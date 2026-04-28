package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.L;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.login.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3017b implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19817a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel source) {
        switch (this.f19817a) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "source");
                return new C3018c(source);
            case 1:
                Intrinsics.checkNotNullParameter(source, "parcel");
                Intrinsics.checkNotNullParameter(source, "parcel");
                i iVar = new i();
                iVar.f19840a = source.readString();
                iVar.f19841b = source.readString();
                iVar.f19842c = source.readString();
                iVar.f19843d = source.readLong();
                iVar.f19844e = source.readLong();
                return iVar;
            case 2:
                Intrinsics.checkNotNullParameter(source, "source");
                return new l(source);
            case 3:
                Intrinsics.checkNotNullParameter(source, "source");
                return new n(source);
            case 4:
                Intrinsics.checkNotNullParameter(source, "source");
                return new o(source);
            case 5:
                Intrinsics.checkNotNullParameter(source, "source");
                return new p(source);
            case 6:
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(source, "source");
                u uVar = new u();
                uVar.f19912b = -1;
                Parcelable[] parcelableArray = source.readParcelableArray(B.class.getClassLoader());
                if (parcelableArray == null) {
                    parcelableArray = new Parcelable[0];
                }
                ArrayList arrayList = new ArrayList();
                int length = parcelableArray.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        Object[] array = arrayList.toArray(new B[0]);
                        if (array == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                        uVar.f19911a = (B[]) array;
                        uVar.f19912b = source.readInt();
                        uVar.f19917g = (r) source.readParcelable(r.class.getClassLoader());
                        HashMap mapK = L.K(source);
                        uVar.f19918h = mapK == null ? null : K9.F.K(mapK);
                        HashMap mapK2 = L.K(source);
                        uVar.f19919i = mapK2 != null ? K9.F.K(mapK2) : null;
                        return uVar;
                    }
                    Parcelable parcelable = parcelableArray[i7];
                    B b8 = parcelable instanceof B ? (B) parcelable : null;
                    if (b8 != null) {
                        Intrinsics.checkNotNullParameter(uVar, "<set-?>");
                        b8.f19790b = uVar;
                    }
                    if (b8 != null) {
                        arrayList.add(b8);
                    }
                    i7++;
                }
                break;
            case 7:
                Intrinsics.checkNotNullParameter(source, "source");
                return new r(source);
            case 8:
                Intrinsics.checkNotNullParameter(source, "source");
                return new t(source);
            default:
                Intrinsics.checkNotNullParameter(source, "source");
                return new G(source);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f19817a) {
            case 0:
                return new C3018c[i7];
            case 1:
                return new i[i7];
            case 2:
                return new l[i7];
            case 3:
                return new n[i7];
            case 4:
                return new o[i7];
            case 5:
                return new p[i7];
            case 6:
                return new u[i7];
            case 7:
                return new r[i7];
            case 8:
                return new t[i7];
            default:
                return new G[i7];
        }
    }
}
