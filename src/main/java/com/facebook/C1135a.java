package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import b1.C0827b;
import com.facebook.internal.AbstractC3003j;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1135a implements Parcelable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Date f19456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f19457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f19458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f19459d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19460e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final EnumC2991g f19461f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Date f19462g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19463h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f19464i;
    public final Date j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Date f19453l = new Date(Long.MAX_VALUE);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Date f19454m = new Date();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC2991g f19455n = EnumC2991g.FACEBOOK_APPLICATION_WEB;
    public static final Parcelable.Creator<C1135a> CREATOR = new C0827b(16);

    public /* synthetic */ C1135a(String str, String str2, String str3, Collection collection, Collection collection2, Collection collection3, EnumC2991g enumC2991g, Date date, Date date2, Date date3) {
        this(str, str2, str3, collection, collection2, collection3, enumC2991g, date, date2, date3, "facebook");
    }

    public static String a() {
        throw null;
    }

    public final JSONObject b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", 1);
        jSONObject.put(BidResponsed.KEY_TOKEN, this.f19460e);
        jSONObject.put("expires_at", this.f19456a.getTime());
        jSONObject.put("permissions", new JSONArray((Collection) this.f19457b));
        jSONObject.put("declined_permissions", new JSONArray((Collection) this.f19458c));
        jSONObject.put("expired_permissions", new JSONArray((Collection) this.f19459d));
        jSONObject.put("last_refresh", this.f19462g.getTime());
        jSONObject.put("source", this.f19461f.name());
        jSONObject.put("application_id", this.f19463h);
        jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_USERID, this.f19464i);
        jSONObject.put("data_access_expiration_time", this.j.getTime());
        String str = this.k;
        if (str != null) {
            jSONObject.put("graph_domain", str);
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
        if (!(obj instanceof C1135a)) {
            return false;
        }
        C1135a c1135a = (C1135a) obj;
        if (Intrinsics.areEqual(this.f19456a, c1135a.f19456a) && Intrinsics.areEqual(this.f19457b, c1135a.f19457b) && Intrinsics.areEqual(this.f19458c, c1135a.f19458c) && Intrinsics.areEqual(this.f19459d, c1135a.f19459d) && Intrinsics.areEqual(this.f19460e, c1135a.f19460e) && this.f19461f == c1135a.f19461f && Intrinsics.areEqual(this.f19462g, c1135a.f19462g) && Intrinsics.areEqual(this.f19463h, c1135a.f19463h) && Intrinsics.areEqual(this.f19464i, c1135a.f19464i) && Intrinsics.areEqual(this.j, c1135a.j)) {
            String str = this.k;
            String str2 = c1135a.k;
            if (str == null ? str2 == null : Intrinsics.areEqual(str, str2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.j.hashCode() + AbstractC3879d.f(AbstractC3879d.f((this.f19462g.hashCode() + ((this.f19461f.hashCode() + AbstractC3879d.f((this.f19459d.hashCode() + ((this.f19458c.hashCode() + ((this.f19457b.hashCode() + ((this.f19456a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31)) * 31)) * 31)) * 31, 31, this.f19460e)) * 31)) * 31, 31, this.f19463h), 31, this.f19464i)) * 31;
        String str = this.k;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{AccessToken token:ACCESS_TOKEN_REMOVED permissions:[");
        v vVar = v.f19952a;
        v.h(H.f19424b);
        sb2.append(TextUtils.join(", ", this.f19457b));
        sb2.append("]}");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.f19456a.getTime());
        dest.writeStringList(new ArrayList(this.f19457b));
        dest.writeStringList(new ArrayList(this.f19458c));
        dest.writeStringList(new ArrayList(this.f19459d));
        dest.writeString(this.f19460e);
        dest.writeString(this.f19461f.name());
        dest.writeLong(this.f19462g.getTime());
        dest.writeString(this.f19463h);
        dest.writeString(this.f19464i);
        dest.writeLong(this.j.getTime());
        dest.writeString(this.k);
    }

    public C1135a(String accessToken, String applicationId, String userId, Collection collection, Collection collection2, Collection collection3, EnumC2991g enumC2991g, Date date, Date date2, Date date3, String str) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        AbstractC3003j.h(accessToken, "accessToken");
        AbstractC3003j.h(applicationId, "applicationId");
        AbstractC3003j.h(userId, "userId");
        Date date4 = f19453l;
        this.f19456a = date == null ? date4 : date;
        Set setUnmodifiableSet = Collections.unmodifiableSet(collection != null ? new HashSet(collection) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(if (permissions != null) HashSet(permissions) else HashSet())");
        this.f19457b = setUnmodifiableSet;
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(collection2 != null ? new HashSet(collection2) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(\n            if (declinedPermissions != null) HashSet(declinedPermissions) else HashSet())");
        this.f19458c = setUnmodifiableSet2;
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(collection3 != null ? new HashSet(collection3) : new HashSet());
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(\n            if (expiredPermissions != null) HashSet(expiredPermissions) else HashSet())");
        this.f19459d = setUnmodifiableSet3;
        this.f19460e = accessToken;
        enumC2991g = enumC2991g == null ? f19455n : enumC2991g;
        if (str != null && str.equals("instagram")) {
            int iOrdinal = enumC2991g.ordinal();
            if (iOrdinal == 1) {
                enumC2991g = EnumC2991g.INSTAGRAM_APPLICATION_WEB;
            } else if (iOrdinal == 4) {
                enumC2991g = EnumC2991g.INSTAGRAM_WEB_VIEW;
            } else if (iOrdinal == 5) {
                enumC2991g = EnumC2991g.INSTAGRAM_CUSTOM_CHROME_TAB;
            }
        }
        this.f19461f = enumC2991g;
        this.f19462g = date2 == null ? f19454m : date2;
        this.f19463h = applicationId;
        this.f19464i = userId;
        this.j = (date3 == null || date3.getTime() == 0) ? date4 : date3;
        this.k = str == null ? "facebook" : str;
    }

    public C1135a(Parcel parcel) {
        EnumC2991g enumC2991gValueOf;
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.f19456a = new Date(parcel.readLong());
        ArrayList arrayList = new ArrayList();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(HashSet(permissionsList))");
        this.f19457b = setUnmodifiableSet;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet2 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet2, "unmodifiableSet(HashSet(permissionsList))");
        this.f19458c = setUnmodifiableSet2;
        arrayList.clear();
        parcel.readStringList(arrayList);
        Set setUnmodifiableSet3 = Collections.unmodifiableSet(new HashSet(arrayList));
        Intrinsics.checkNotNullExpressionValue(setUnmodifiableSet3, "unmodifiableSet(HashSet(permissionsList))");
        this.f19459d = setUnmodifiableSet3;
        String string = parcel.readString();
        AbstractC3003j.k(string, BidResponsed.KEY_TOKEN);
        this.f19460e = string;
        String string2 = parcel.readString();
        if (string2 != null) {
            enumC2991gValueOf = EnumC2991g.valueOf(string2);
        } else {
            enumC2991gValueOf = f19455n;
        }
        this.f19461f = enumC2991gValueOf;
        this.f19462g = new Date(parcel.readLong());
        String string3 = parcel.readString();
        AbstractC3003j.k(string3, "applicationId");
        this.f19463h = string3;
        String string4 = parcel.readString();
        AbstractC3003j.k(string4, "userId");
        this.f19464i = string4;
        this.j = new Date(parcel.readLong());
        this.k = parcel.readString();
    }
}
