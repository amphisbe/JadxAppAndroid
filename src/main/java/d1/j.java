package d1;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import f.C3410a;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import n.C3949Q;
import y0.C4649k;
import y0.C4650l;
import y0.F;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30987a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f30987a) {
            case 0:
                return new k(parcel.readLong(), parcel.readLong());
            case 1:
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new C3410a(parcel.readInt(), parcel.readInt() == 0 ? null : (Intent) Intent.CREATOR.createFromParcel(parcel));
            case 2:
                Intrinsics.checkNotNullParameter(parcel, "inParcel");
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                Parcelable parcelable = parcel.readParcelable(IntentSender.class.getClassLoader());
                Intrinsics.checkNotNull(parcelable);
                return new f.k((IntentSender) parcelable, (Intent) parcel.readParcelable(Intent.class.getClassLoader()), parcel.readInt(), parcel.readInt());
            case 3:
                C3949Q c3949q = new C3949Q(parcel);
                c3949q.f34634a = parcel.readByte() != 0;
                return c3949q;
            case 4:
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                int i7 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i7);
                for (int i9 = 0; i9 < i7; i9++) {
                    String string2 = parcel.readString();
                    Intrinsics.checkNotNull(string2);
                    String string3 = parcel.readString();
                    Intrinsics.checkNotNull(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new n2.b(string, linkedHashMap);
            case 5:
                v3.c cVar = new v3.c();
                cVar.f38106a = parcel.readParcelable(v3.c.class.getClassLoader());
                cVar.f38107b = parcel.readInt();
                cVar.f38108c = parcel.readInt();
                return cVar;
            case 6:
                v3.f fVar = new v3.f();
                fVar.f38112a = parcel.readParcelable(v3.f.class.getClassLoader());
                fVar.f38113b = parcel.readInt();
                fVar.f38114c = parcel.readInt();
                return fVar;
            case 7:
                v3.i iVar = new v3.i();
                iVar.f38118a = parcel.readParcelable(v3.i.class.getClassLoader());
                iVar.f38119b = parcel.readInt();
                iVar.f38120c = parcel.readInt();
                return iVar;
            case 8:
                return new C4650l(parcel);
            case 9:
                return new C4649k(parcel);
            default:
                return new F(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i7) {
        switch (this.f30987a) {
            case 0:
                return new k[i7];
            case 1:
                return new C3410a[i7];
            case 2:
                return new f.k[i7];
            case 3:
                return new C3949Q[i7];
            case 4:
                return new n2.b[i7];
            case 5:
                return new v3.c[i7];
            case 6:
                return new v3.f[i7];
            case 7:
                return new v3.i[i7];
            case 8:
                return new C4650l[i7];
            case 9:
                return new C4649k[i7];
            default:
                return new F[i7];
        }
    }
}
