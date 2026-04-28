package F5;

import A5.f;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new f(4);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Integer f2971A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Integer f2972B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Integer f2973C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Boolean f2974D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Integer f2976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f2977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Integer f2978d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Integer f2979e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Integer f2980f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Integer f2981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Integer f2982h;
    public String j;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Locale f2986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f2987o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f2988p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2989q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f2990r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Integer f2991s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public Integer f2993u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Integer f2994v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Integer f2995w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Integer f2996x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Integer f2997y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public Integer f2998z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2983i = 255;
    public int k = -2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2984l = -2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2985m = -2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Boolean f2992t = Boolean.TRUE;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        parcel.writeInt(this.f2975a);
        parcel.writeSerializable(this.f2976b);
        parcel.writeSerializable(this.f2977c);
        parcel.writeSerializable(this.f2978d);
        parcel.writeSerializable(this.f2979e);
        parcel.writeSerializable(this.f2980f);
        parcel.writeSerializable(this.f2981g);
        parcel.writeSerializable(this.f2982h);
        parcel.writeInt(this.f2983i);
        parcel.writeString(this.j);
        parcel.writeInt(this.k);
        parcel.writeInt(this.f2984l);
        parcel.writeInt(this.f2985m);
        String str = this.f2987o;
        parcel.writeString(str != null ? str.toString() : null);
        CharSequence charSequence = this.f2988p;
        parcel.writeString(charSequence != null ? charSequence.toString() : null);
        parcel.writeInt(this.f2989q);
        parcel.writeSerializable(this.f2991s);
        parcel.writeSerializable(this.f2993u);
        parcel.writeSerializable(this.f2994v);
        parcel.writeSerializable(this.f2995w);
        parcel.writeSerializable(this.f2996x);
        parcel.writeSerializable(this.f2997y);
        parcel.writeSerializable(this.f2998z);
        parcel.writeSerializable(this.f2973C);
        parcel.writeSerializable(this.f2971A);
        parcel.writeSerializable(this.f2972B);
        parcel.writeSerializable(this.f2992t);
        parcel.writeSerializable(this.f2986n);
        parcel.writeSerializable(this.f2974D);
    }
}
