package com.facebook;

import a5.AbstractC0702b;
import android.os.Parcel;
import android.os.Parcelable;
import b1.C0827b;
import com.facebook.internal.AbstractC3003j;
import com.google.android.gms.fido.u2f.api.common.ClientData;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import java.io.IOException;
import java.security.spec.InvalidKeySpecException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2992h implements Parcelable {
    public static final Parcelable.Creator<C2992h> CREATOR = new C0827b(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3013j f19591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2993i f19592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19593e;

    public C2992h(String token, String expectedNonce) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(expectedNonce, "expectedNonce");
        AbstractC3003j.h(token, BidResponsed.KEY_TOKEN);
        AbstractC3003j.h(expectedNonce, "expectedNonce");
        boolean zC = false;
        List listD0 = mb.u.d0(token, new String[]{"."}, 0, 6);
        if (listD0.size() != 3) {
            throw new IllegalArgumentException("Invalid IdToken string");
        }
        String str = (String) listD0.get(0);
        String str2 = (String) listD0.get(1);
        String str3 = (String) listD0.get(2);
        this.f19589a = token;
        this.f19590b = expectedNonce;
        C3013j c3013j = new C3013j(str);
        this.f19591c = c3013j;
        this.f19592d = new C2993i(str2, expectedNonce);
        try {
            String strT = AbstractC0702b.t(c3013j.f19776c);
            if (strT != null) {
                zC = AbstractC0702b.C(AbstractC0702b.s(strT), str + '.' + str2, str3);
            }
        } catch (IOException | InvalidKeySpecException unused) {
        }
        if (!zC) {
            throw new IllegalArgumentException("Invalid Signature");
        }
        this.f19593e = str3;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("token_string", this.f19589a);
        jSONObject.put("expected_nonce", this.f19590b);
        C3013j c3013j = this.f19591c;
        c3013j.getClass();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("alg", c3013j.f19774a);
        jSONObject2.put(ClientData.KEY_TYPE, c3013j.f19775b);
        jSONObject2.put("kid", c3013j.f19776c);
        jSONObject.put("header", jSONObject2);
        jSONObject.put("claims", this.f19592d.a());
        jSONObject.put(InAppPurchaseMetaData.KEY_SIGNATURE, this.f19593e);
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
        if (!(obj instanceof C2992h)) {
            return false;
        }
        C2992h c2992h = (C2992h) obj;
        return Intrinsics.areEqual(this.f19589a, c2992h.f19589a) && Intrinsics.areEqual(this.f19590b, c2992h.f19590b) && Intrinsics.areEqual(this.f19591c, c2992h.f19591c) && Intrinsics.areEqual(this.f19592d, c2992h.f19592d) && Intrinsics.areEqual(this.f19593e, c2992h.f19593e);
    }

    public final int hashCode() {
        return this.f19593e.hashCode() + ((this.f19592d.hashCode() + ((this.f19591c.hashCode() + AbstractC3879d.f(AbstractC3879d.f(TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER, 31, this.f19589a), 31, this.f19590b)) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i7) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.f19589a);
        dest.writeString(this.f19590b);
        dest.writeParcelable(this.f19591c, i7);
        dest.writeParcelable(this.f19592d, i7);
        dest.writeString(this.f19593e);
    }

    public C2992h(Parcel parcel) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        AbstractC3003j.k(string, BidResponsed.KEY_TOKEN);
        this.f19589a = string;
        String string2 = parcel.readString();
        AbstractC3003j.k(string2, "expectedNonce");
        this.f19590b = string2;
        Parcelable parcelable = parcel.readParcelable(C3013j.class.getClassLoader());
        if (parcelable != null) {
            this.f19591c = (C3013j) parcelable;
            Parcelable parcelable2 = parcel.readParcelable(C2993i.class.getClassLoader());
            if (parcelable2 != null) {
                this.f19592d = (C2993i) parcelable2;
                String string3 = parcel.readString();
                AbstractC3003j.k(string3, InAppPurchaseMetaData.KEY_SIGNATURE);
                this.f19593e = string3;
                return;
            }
            throw new IllegalStateException("Required value was null.");
        }
        throw new IllegalStateException("Required value was null.");
    }
}
