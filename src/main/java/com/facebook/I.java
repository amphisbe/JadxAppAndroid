package com.facebook;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.facebook.internal.AbstractC3003j;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class I implements Parcelable {
    public static final Parcelable.Creator<I> CREATOR = new C0827b(22);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Uri f19436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Uri f19437g;

    public I(String str, String str2, String str3, String str4, String str5, Uri uri, Uri uri2) {
        AbstractC3003j.k(str, "id");
        this.f19431a = str;
        this.f19432b = str2;
        this.f19433c = str3;
        this.f19434d = str4;
        this.f19435e = str5;
        this.f19436f = uri;
        this.f19437g = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        Uri uri2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        String str5 = this.f19431a;
        return ((str5 == null && ((I) obj).f19431a == null) || Intrinsics.areEqual(str5, ((I) obj).f19431a)) && (((str = this.f19432b) == null && ((I) obj).f19432b == null) || Intrinsics.areEqual(str, ((I) obj).f19432b)) && ((((str2 = this.f19433c) == null && ((I) obj).f19433c == null) || Intrinsics.areEqual(str2, ((I) obj).f19433c)) && ((((str3 = this.f19434d) == null && ((I) obj).f19434d == null) || Intrinsics.areEqual(str3, ((I) obj).f19434d)) && ((((str4 = this.f19435e) == null && ((I) obj).f19435e == null) || Intrinsics.areEqual(str4, ((I) obj).f19435e)) && ((((uri = this.f19436f) == null && ((I) obj).f19436f == null) || Intrinsics.areEqual(uri, ((I) obj).f19436f)) && (((uri2 = this.f19437g) == null && ((I) obj).f19437g == null) || Intrinsics.areEqual(uri2, ((I) obj).f19437g))))));
    }

    public final int hashCode() {
        String str = this.f19431a;
        int iHashCode = TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER + (str != null ? str.hashCode() : 0);
        String str2 = this.f19432b;
        if (str2 != null) {
            iHashCode = (iHashCode * 31) + str2.hashCode();
        }
        String str3 = this.f19433c;
        if (str3 != null) {
            iHashCode = (iHashCode * 31) + str3.hashCode();
        }
        String str4 = this.f19434d;
        if (str4 != null) {
            iHashCode = (iHashCode * 31) + str4.hashCode();
        }
        String str5 = this.f19435e;
        if (str5 != null) {
            iHashCode = (iHashCode * 31) + str5.hashCode();
        }
        Uri uri = this.f19436f;
        if (uri != null) {
            iHashCode = (iHashCode * 31) + uri.hashCode();
        }
        Uri uri2 = this.f19437g;
        return uri2 != null ? (iHashCode * 31) + uri2.hashCode() : iHashCode;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19431a);
        dest.writeString(this.f19432b);
        dest.writeString(this.f19433c);
        dest.writeString(this.f19434d);
        dest.writeString(this.f19435e);
        Uri uri = this.f19436f;
        dest.writeString(uri == null ? null : uri.toString());
        Uri uri2 = this.f19437g;
        dest.writeString(uri2 != null ? uri2.toString() : null);
    }

    public I(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.f19431a = jsonObject.optString("id", null);
        this.f19432b = jsonObject.optString("first_name", null);
        this.f19433c = jsonObject.optString("middle_name", null);
        this.f19434d = jsonObject.optString("last_name", null);
        this.f19435e = jsonObject.optString("name", null);
        String strOptString = jsonObject.optString("link_uri", null);
        this.f19436f = strOptString == null ? null : Uri.parse(strOptString);
        String strOptString2 = jsonObject.optString("picture_uri", null);
        this.f19437g = strOptString2 != null ? Uri.parse(strOptString2) : null;
    }

    public I(Parcel parcel) {
        this.f19431a = parcel.readString();
        this.f19432b = parcel.readString();
        this.f19433c = parcel.readString();
        this.f19434d = parcel.readString();
        this.f19435e = parcel.readString();
        String string = parcel.readString();
        this.f19436f = string == null ? null : Uri.parse(string);
        String string2 = parcel.readString();
        this.f19437g = string2 != null ? Uri.parse(string2) : null;
    }
}
