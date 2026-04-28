package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import b1.C0827b;
import com.facebook.internal.AbstractC3003j;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import mb.AbstractC3930a;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3013j implements Parcelable {
    public static final Parcelable.Creator<C3013j> CREATOR = new C0827b(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19776c;

    public C3013j(String encodedHeaderString) throws JSONException {
        Intrinsics.checkNotNullParameter(encodedHeaderString, "encodedHeaderString");
        AbstractC3003j.h(encodedHeaderString, "encodedHeaderString");
        byte[] decodedBytes = Base64.decode(encodedHeaderString, 0);
        Intrinsics.checkNotNullExpressionValue(decodedBytes, "decodedBytes");
        Charset charset = AbstractC3930a.f34522a;
        try {
            JSONObject jSONObject = new JSONObject(new String(decodedBytes, charset));
            String alg = jSONObject.optString("alg");
            Intrinsics.checkNotNullExpressionValue(alg, "alg");
            boolean z3 = alg.length() > 0 && Intrinsics.areEqual(alg, "RS256");
            String strOptString = jSONObject.optString("kid");
            Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObj.optString(\"kid\")");
            boolean z7 = strOptString.length() > 0;
            String strOptString2 = jSONObject.optString(ClientData.KEY_TYPE);
            Intrinsics.checkNotNullExpressionValue(strOptString2, "jsonObj.optString(\"typ\")");
            boolean z10 = strOptString2.length() > 0;
            if (z3 && z7 && z10) {
                byte[] decodedBytes2 = Base64.decode(encodedHeaderString, 0);
                Intrinsics.checkNotNullExpressionValue(decodedBytes2, "decodedBytes");
                JSONObject jSONObject2 = new JSONObject(new String(decodedBytes2, charset));
                String string = jSONObject2.getString("alg");
                Intrinsics.checkNotNullExpressionValue(string, "jsonObj.getString(\"alg\")");
                this.f19774a = string;
                String string2 = jSONObject2.getString(ClientData.KEY_TYPE);
                Intrinsics.checkNotNullExpressionValue(string2, "jsonObj.getString(\"typ\")");
                this.f19775b = string2;
                String string3 = jSONObject2.getString("kid");
                Intrinsics.checkNotNullExpressionValue(string3, "jsonObj.getString(\"kid\")");
                this.f19776c = string3;
                return;
            }
        } catch (JSONException unused) {
        }
        throw new IllegalArgumentException("Invalid Header");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3013j)) {
            return false;
        }
        C3013j c3013j = (C3013j) obj;
        return Intrinsics.areEqual(this.f19774a, c3013j.f19774a) && Intrinsics.areEqual(this.f19775b, c3013j.f19775b) && Intrinsics.areEqual(this.f19776c, c3013j.f19776c);
    }

    public final int hashCode() {
        return this.f19776c.hashCode() + AbstractC3879d.f(AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f19774a), 31, this.f19775b);
    }

    public final String toString() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("alg", this.f19774a);
        jSONObject.put(ClientData.KEY_TYPE, this.f19775b);
        jSONObject.put("kid", this.f19776c);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "headerJsonObject.toString()");
        return string;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19774a);
        dest.writeString(this.f19775b);
        dest.writeString(this.f19776c);
    }

    public C3013j(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        AbstractC3003j.k(string, "alg");
        this.f19774a = string;
        String string2 = parcel.readString();
        AbstractC3003j.k(string2, ClientData.KEY_TYPE);
        this.f19775b = string2;
        String string3 = parcel.readString();
        AbstractC3003j.k(string3, "kid");
        this.f19776c = string3;
    }
}
