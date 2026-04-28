package d1;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends b {
    public static final Parcelable.Creator<e> CREATOR = new C0827b(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f30964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f30965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f30966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f30967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f30968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f30969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f30970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f30971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f30972i;
    public final long j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f30973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f30974m;

    public e(long j, boolean z3, boolean z7, boolean z10, boolean z11, long j9, long j10, List list, boolean z12, long j11, int i7, int i9, int i10) {
        this.f30964a = j;
        this.f30965b = z3;
        this.f30966c = z7;
        this.f30967d = z10;
        this.f30968e = z11;
        this.f30969f = j9;
        this.f30970g = j10;
        this.f30971h = Collections.unmodifiableList(list);
        this.f30972i = z12;
        this.j = j11;
        this.k = i7;
        this.f30973l = i9;
        this.f30974m = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeLong(this.f30964a);
        parcel.writeByte(this.f30965b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f30966c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f30967d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f30968e ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f30969f);
        parcel.writeLong(this.f30970g);
        List list = this.f30971h;
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) list.get(i9);
            parcel.writeInt(dVar.f30961a);
            parcel.writeLong(dVar.f30962b);
            parcel.writeLong(dVar.f30963c);
        }
        parcel.writeByte(this.f30972i ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f30973l);
        parcel.writeInt(this.f30974m);
    }

    public e(Parcel parcel) {
        this.f30964a = parcel.readLong();
        this.f30965b = parcel.readByte() == 1;
        this.f30966c = parcel.readByte() == 1;
        this.f30967d = parcel.readByte() == 1;
        this.f30968e = parcel.readByte() == 1;
        this.f30969f = parcel.readLong();
        this.f30970g = parcel.readLong();
        int i7 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            arrayList.add(new d(parcel.readInt(), parcel.readLong(), parcel.readLong()));
        }
        this.f30971h = Collections.unmodifiableList(arrayList);
        this.f30972i = parcel.readByte() == 1;
        this.j = parcel.readLong();
        this.k = parcel.readInt();
        this.f30973l = parcel.readInt();
        this.f30974m = parcel.readInt();
    }
}
