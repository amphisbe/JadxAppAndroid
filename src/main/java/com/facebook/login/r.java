package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.AbstractC3003j;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Parcelable {
    public static final Parcelable.Creator<r> CREATOR = new C3017b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f19882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Set f19883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final EnumC3020e f19884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19890i;
    public String j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final D f19891l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19892m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19893n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f19894o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f19895p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f19896q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final EnumC3016a f19897r;

    public r(Set set, String applicationId, String authId, String str, String str2, String str3, EnumC3016a enumC3016a) {
        D d9 = D.FACEBOOK;
        q loginBehavior = q.NATIVE_WITH_FALLBACK;
        EnumC3020e defaultAudience = EnumC3020e.FRIENDS;
        Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
        Intrinsics.checkNotNullParameter(defaultAudience, "defaultAudience");
        Intrinsics.checkNotNullParameter("rerequest", "authType");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(authId, "authId");
        this.f19882a = loginBehavior;
        this.f19883b = set == null ? new HashSet() : set;
        this.f19884c = defaultAudience;
        this.f19889h = "rerequest";
        this.f19885d = applicationId;
        this.f19886e = authId;
        this.f19891l = d9;
        if (str == null || str.length() == 0) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            this.f19894o = string;
        } else {
            this.f19894o = str;
        }
        this.f19895p = str2;
        this.f19896q = str3;
        this.f19897r = enumC3016a;
    }

    public final boolean a() {
        return this.f19891l == D.INSTAGRAM;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19882a.name());
        dest.writeStringList(new ArrayList(this.f19883b));
        dest.writeString(this.f19884c.name());
        dest.writeString(this.f19885d);
        dest.writeString(this.f19886e);
        dest.writeByte(this.f19887f ? (byte) 1 : (byte) 0);
        dest.writeString(this.f19888g);
        dest.writeString(this.f19889h);
        dest.writeString(this.f19890i);
        dest.writeString(this.j);
        dest.writeByte(this.k ? (byte) 1 : (byte) 0);
        dest.writeString(this.f19891l.name());
        dest.writeByte(this.f19892m ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f19893n ? (byte) 1 : (byte) 0);
        dest.writeString(this.f19894o);
        dest.writeString(this.f19895p);
        dest.writeString(this.f19896q);
        EnumC3016a enumC3016a = this.f19897r;
        dest.writeString(enumC3016a == null ? null : enumC3016a.name());
    }

    public r(Parcel parcel) {
        EnumC3020e enumC3020eValueOf;
        D dValueOf;
        String string = parcel.readString();
        AbstractC3003j.k(string, "loginBehavior");
        this.f19882a = q.valueOf(string);
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        this.f19883b = new HashSet(arrayList);
        String string2 = parcel.readString();
        if (string2 != null) {
            enumC3020eValueOf = EnumC3020e.valueOf(string2);
        } else {
            enumC3020eValueOf = EnumC3020e.NONE;
        }
        this.f19884c = enumC3020eValueOf;
        String string3 = parcel.readString();
        AbstractC3003j.k(string3, "applicationId");
        this.f19885d = string3;
        String string4 = parcel.readString();
        AbstractC3003j.k(string4, "authId");
        this.f19886e = string4;
        this.f19887f = parcel.readByte() != 0;
        this.f19888g = parcel.readString();
        String string5 = parcel.readString();
        AbstractC3003j.k(string5, "authType");
        this.f19889h = string5;
        this.f19890i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readByte() != 0;
        String string6 = parcel.readString();
        if (string6 != null) {
            dValueOf = D.valueOf(string6);
        } else {
            dValueOf = D.FACEBOOK;
        }
        this.f19891l = dValueOf;
        this.f19892m = parcel.readByte() != 0;
        this.f19893n = parcel.readByte() != 0;
        String string7 = parcel.readString();
        AbstractC3003j.k(string7, "nonce");
        this.f19894o = string7;
        this.f19895p = parcel.readString();
        this.f19896q = parcel.readString();
        String string8 = parcel.readString();
        this.f19897r = string8 == null ? null : EnumC3016a.valueOf(string8);
    }
}
