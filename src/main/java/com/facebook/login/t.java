package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.C1135a;
import com.facebook.C2992h;
import com.facebook.internal.L;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Parcelable {
    public static final Parcelable.Creator<t> CREATOR = new C3017b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f19903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1135a f19904b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2992h f19905c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19906d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19907e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f19908f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map f19909g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f19910h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(r rVar, s code, C1135a c1135a, String str, String str2) {
        this(rVar, code, c1135a, null, str, str2);
        Intrinsics.checkNotNullParameter(code, "code");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19903a.name());
        dest.writeParcelable(this.f19904b, i7);
        dest.writeParcelable(this.f19905c, i7);
        dest.writeString(this.f19906d);
        dest.writeString(this.f19907e);
        dest.writeParcelable(this.f19908f, i7);
        L.Q(dest, this.f19909g);
        L.Q(dest, this.f19910h);
    }

    public t(r rVar, s code, C1135a c1135a, C2992h c2992h, String str, String str2) {
        Intrinsics.checkNotNullParameter(code, "code");
        this.f19908f = rVar;
        this.f19904b = c1135a;
        this.f19905c = c2992h;
        this.f19906d = str;
        this.f19903a = code;
        this.f19907e = str2;
    }

    public t(Parcel parcel) {
        String string = parcel.readString();
        this.f19903a = s.valueOf(string == null ? "error" : string);
        this.f19904b = (C1135a) parcel.readParcelable(C1135a.class.getClassLoader());
        this.f19905c = (C2992h) parcel.readParcelable(C2992h.class.getClassLoader());
        this.f19906d = parcel.readString();
        this.f19907e = parcel.readString();
        this.f19908f = (r) parcel.readParcelable(r.class.getClassLoader());
        this.f19909g = L.K(parcel);
        this.f19910h = L.K(parcel);
    }
}
