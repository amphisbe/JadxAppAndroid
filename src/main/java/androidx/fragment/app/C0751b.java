package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.fragment.app.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0751b implements Parcelable {
    public static final Parcelable.Creator<C0751b> CREATOR = new A5.f(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f9991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f9992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f9993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f9994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f9996f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9997g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f9999i;
    public final int j;
    public final CharSequence k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f10000l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f10001m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f10002n;

    public C0751b(C0749a c0749a) {
        int size = c0749a.f10162a.size();
        this.f9991a = new int[size * 6];
        if (!c0749a.f10168g) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f9992b = new ArrayList(size);
        this.f9993c = new int[size];
        this.f9994d = new int[size];
        int i7 = 0;
        for (int i9 = 0; i9 < size; i9++) {
            u0 u0Var = (u0) c0749a.f10162a.get(i9);
            int i10 = i7 + 1;
            this.f9991a[i7] = u0Var.f10152a;
            ArrayList arrayList = this.f9992b;
            Fragment fragment = u0Var.f10153b;
            arrayList.add(fragment != null ? fragment.mWho : null);
            int[] iArr = this.f9991a;
            iArr[i10] = u0Var.f10154c ? 1 : 0;
            iArr[i7 + 2] = u0Var.f10155d;
            iArr[i7 + 3] = u0Var.f10156e;
            int i11 = i7 + 5;
            iArr[i7 + 4] = u0Var.f10157f;
            i7 += 6;
            iArr[i11] = u0Var.f10158g;
            this.f9993c[i9] = u0Var.f10159h.ordinal();
            this.f9994d[i9] = u0Var.f10160i.ordinal();
        }
        this.f9995e = c0749a.f10167f;
        this.f9996f = c0749a.f10169h;
        this.f9997g = c0749a.f9989s;
        this.f9998h = c0749a.f10170i;
        this.f9999i = c0749a.j;
        this.j = c0749a.k;
        this.k = c0749a.f10171l;
        this.f10000l = c0749a.f10172m;
        this.f10001m = c0749a.f10173n;
        this.f10002n = c0749a.f10174o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeIntArray(this.f9991a);
        parcel.writeStringList(this.f9992b);
        parcel.writeIntArray(this.f9993c);
        parcel.writeIntArray(this.f9994d);
        parcel.writeInt(this.f9995e);
        parcel.writeString(this.f9996f);
        parcel.writeInt(this.f9997g);
        parcel.writeInt(this.f9998h);
        TextUtils.writeToParcel(this.f9999i, parcel, 0);
        parcel.writeInt(this.j);
        TextUtils.writeToParcel(this.k, parcel, 0);
        parcel.writeStringList(this.f10000l);
        parcel.writeStringList(this.f10001m);
        parcel.writeInt(this.f10002n ? 1 : 0);
    }

    public C0751b(Parcel parcel) {
        this.f9991a = parcel.createIntArray();
        this.f9992b = parcel.createStringArrayList();
        this.f9993c = parcel.createIntArray();
        this.f9994d = parcel.createIntArray();
        this.f9995e = parcel.readInt();
        this.f9996f = parcel.readString();
        this.f9997g = parcel.readInt();
        this.f9998h = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f9999i = (CharSequence) creator.createFromParcel(parcel);
        this.j = parcel.readInt();
        this.k = (CharSequence) creator.createFromParcel(parcel);
        this.f10000l = parcel.createStringArrayList();
        this.f10001m = parcel.createStringArrayList();
        this.f10002n = parcel.readInt() != 0;
    }
}
