package d1;

import android.os.Parcel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f30981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f30982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f30983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f30984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f30985i;
    public final int j;
    public final int k;

    public h(long j, boolean z3, boolean z7, boolean z10, ArrayList arrayList, long j9, boolean z11, long j10, int i7, int i9, int i10) {
        this.f30977a = j;
        this.f30978b = z3;
        this.f30979c = z7;
        this.f30980d = z10;
        this.f30982f = Collections.unmodifiableList(arrayList);
        this.f30981e = j9;
        this.f30983g = z11;
        this.f30984h = j10;
        this.f30985i = i7;
        this.j = i9;
        this.k = i10;
    }

    public h(Parcel parcel) {
        this.f30977a = parcel.readLong();
        this.f30978b = parcel.readByte() == 1;
        this.f30979c = parcel.readByte() == 1;
        this.f30980d = parcel.readByte() == 1;
        int i7 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            arrayList.add(new g(parcel.readInt(), parcel.readLong()));
        }
        this.f30982f = Collections.unmodifiableList(arrayList);
        this.f30981e = parcel.readLong();
        this.f30983g = parcel.readByte() == 1;
        this.f30984h = parcel.readLong();
        this.f30985i = parcel.readInt();
        this.j = parcel.readInt();
        this.k = parcel.readInt();
    }
}
