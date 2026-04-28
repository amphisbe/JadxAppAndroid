package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.facebook.internal.AbstractC3003j;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: renamed from: com.facebook.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2993i implements Parcelable {
    public static final Parcelable.Creator<C2993i> CREATOR = new C0827b(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19597d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19598e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f19599f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f19600g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19601h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19602i;
    public final String j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f19603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f19604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Set f19605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f19606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Map f19607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Map f19608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Map f19609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f19610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final String f19611t;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public C2993i(java.lang.String r11, java.lang.String r12) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 477
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.C2993i.<init>(java.lang.String, java.lang.String):void");
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("jti", this.f19594a);
        jSONObject.put("iss", this.f19595b);
        jSONObject.put("aud", this.f19596c);
        jSONObject.put("nonce", this.f19597d);
        jSONObject.put("exp", this.f19598e);
        jSONObject.put("iat", this.f19599f);
        String str = this.f19600g;
        if (str != null) {
            jSONObject.put("sub", str);
        }
        String str2 = this.f19601h;
        if (str2 != null) {
            jSONObject.put("name", str2);
        }
        String str3 = this.f19602i;
        if (str3 != null) {
            jSONObject.put("given_name", str3);
        }
        String str4 = this.j;
        if (str4 != null) {
            jSONObject.put("middle_name", str4);
        }
        String str5 = this.k;
        if (str5 != null) {
            jSONObject.put("family_name", str5);
        }
        String str6 = this.f19603l;
        if (str6 != null) {
            jSONObject.put("email", str6);
        }
        String str7 = this.f19604m;
        if (str7 != null) {
            jSONObject.put("picture", str7);
        }
        Set set = this.f19605n;
        if (set != null) {
            jSONObject.put("user_friends", new JSONArray((Collection) set));
        }
        String str8 = this.f19606o;
        if (str8 != null) {
            jSONObject.put("user_birthday", str8);
        }
        Map map = this.f19607p;
        if (map != null) {
            jSONObject.put("user_age_range", new JSONObject(map));
        }
        Map map2 = this.f19608q;
        if (map2 != null) {
            jSONObject.put("user_hometown", new JSONObject(map2));
        }
        Map map3 = this.f19609r;
        if (map3 != null) {
            jSONObject.put("user_location", new JSONObject(map3));
        }
        String str9 = this.f19610s;
        if (str9 != null) {
            jSONObject.put("user_gender", str9);
        }
        String str10 = this.f19611t;
        if (str10 != null) {
            jSONObject.put("user_link", str10);
        }
        return jSONObject;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2993i)) {
            return false;
        }
        C2993i c2993i = (C2993i) obj;
        return Intrinsics.areEqual(this.f19594a, c2993i.f19594a) && Intrinsics.areEqual(this.f19595b, c2993i.f19595b) && Intrinsics.areEqual(this.f19596c, c2993i.f19596c) && Intrinsics.areEqual(this.f19597d, c2993i.f19597d) && this.f19598e == c2993i.f19598e && this.f19599f == c2993i.f19599f && Intrinsics.areEqual(this.f19600g, c2993i.f19600g) && Intrinsics.areEqual(this.f19601h, c2993i.f19601h) && Intrinsics.areEqual(this.f19602i, c2993i.f19602i) && Intrinsics.areEqual(this.j, c2993i.j) && Intrinsics.areEqual(this.k, c2993i.k) && Intrinsics.areEqual(this.f19603l, c2993i.f19603l) && Intrinsics.areEqual(this.f19604m, c2993i.f19604m) && Intrinsics.areEqual(this.f19605n, c2993i.f19605n) && Intrinsics.areEqual(this.f19606o, c2993i.f19606o) && Intrinsics.areEqual(this.f19607p, c2993i.f19607p) && Intrinsics.areEqual(this.f19608q, c2993i.f19608q) && Intrinsics.areEqual(this.f19609r, c2993i.f19609r) && Intrinsics.areEqual(this.f19610s, c2993i.f19610s) && Intrinsics.areEqual(this.f19611t, c2993i.f19611t);
    }

    public final int hashCode() {
        int iF = AbstractC3879d.f(AbstractC4549a.c(this.f19599f, AbstractC4549a.c(this.f19598e, AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f19594a), 31, this.f19595b), 31, this.f19596c), 31, this.f19597d), 31), 31), 31, this.f19600g);
        String str = this.f19601h;
        int iHashCode = (iF + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19602i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f19603l;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f19604m;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Set set = this.f19605n;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        String str7 = this.f19606o;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map map = this.f19607p;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map map2 = this.f19608q;
        int iHashCode10 = (iHashCode9 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.f19609r;
        int iHashCode11 = (iHashCode10 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str8 = this.f19610s;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f19611t;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        String string = a().toString();
        Intrinsics.checkNotNullExpressionValue(string, "claimsJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19594a);
        dest.writeString(this.f19595b);
        dest.writeString(this.f19596c);
        dest.writeString(this.f19597d);
        dest.writeLong(this.f19598e);
        dest.writeLong(this.f19599f);
        dest.writeString(this.f19600g);
        dest.writeString(this.f19601h);
        dest.writeString(this.f19602i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeString(this.f19603l);
        dest.writeString(this.f19604m);
        Set set = this.f19605n;
        if (set == null) {
            dest.writeStringList(null);
        } else {
            dest.writeStringList(new ArrayList(set));
        }
        dest.writeString(this.f19606o);
        dest.writeMap(this.f19607p);
        dest.writeMap(this.f19608q);
        dest.writeMap(this.f19609r);
        dest.writeString(this.f19610s);
        dest.writeString(this.f19611t);
    }

    public C2993i(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        AbstractC3003j.k(string, "jti");
        this.f19594a = string;
        String string2 = parcel.readString();
        AbstractC3003j.k(string2, "iss");
        this.f19595b = string2;
        String string3 = parcel.readString();
        AbstractC3003j.k(string3, "aud");
        this.f19596c = string3;
        String string4 = parcel.readString();
        AbstractC3003j.k(string4, "nonce");
        this.f19597d = string4;
        this.f19598e = parcel.readLong();
        this.f19599f = parcel.readLong();
        String string5 = parcel.readString();
        AbstractC3003j.k(string5, "sub");
        this.f19600g = string5;
        this.f19601h = parcel.readString();
        this.f19602i = parcel.readString();
        this.j = parcel.readString();
        this.k = parcel.readString();
        this.f19603l = parcel.readString();
        this.f19604m = parcel.readString();
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        this.f19605n = arrayListCreateStringArrayList != null ? Collections.unmodifiableSet(new HashSet(arrayListCreateStringArrayList)) : null;
        this.f19606o = parcel.readString();
        HashMap hashMap = parcel.readHashMap(IntCompanionObject.INSTANCE.getClass().getClassLoader());
        hashMap = hashMap == null ? null : hashMap;
        this.f19607p = hashMap != null ? Collections.unmodifiableMap(hashMap) : null;
        HashMap hashMap2 = parcel.readHashMap(StringCompanionObject.INSTANCE.getClass().getClassLoader());
        hashMap2 = hashMap2 == null ? null : hashMap2;
        this.f19608q = hashMap2 != null ? Collections.unmodifiableMap(hashMap2) : null;
        HashMap hashMap3 = parcel.readHashMap(StringCompanionObject.class.getClassLoader());
        hashMap3 = hashMap3 == null ? null : hashMap3;
        this.f19609r = hashMap3 != null ? Collections.unmodifiableMap(hashMap3) : null;
        this.f19610s = parcel.readString();
        this.f19611t = parcel.readString();
    }
}
