package com.kwai.network.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import java.net.URI;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import mb.AbstractC3930a;

/* JADX INFO: loaded from: classes3.dex */
public final class h6 implements g6 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f22251b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap<String, String> f22254e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f22250a = "KSTESecurityRequest";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22252c = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22253d = ServiceManager.getContext().getSharedPreferences("net_idc_file_name", 0).getBoolean("net_idc_sp_key_sig_config", false);

    public h6() {
        HashMap<String, String> map = new HashMap<>();
        map.put(e("/rest/n/adintl/KwaiNetwork/sdk/getSdkAd"), "/rest/n/adintl/KwaiNetwork/sdk/getSdkAdSig");
        this.f22254e = map;
    }

    @Override // com.kwai.network.a.g6
    public String a(String str) {
        try {
            URI uri = new URI(str);
            String strE = e(uri.getPath());
            gc.d(this.f22250a, "getEncryptUrl: key" + strE);
            String str2 = this.f22254e.get(strE);
            if (str2 == null) {
                return null;
            }
            URI uri2 = new URI(uri.getScheme(), uri.getUserInfo(), uri.getHost(), uri.getPort(), str2, uri.getQuery(), uri.getFragment());
            gc.d(this.f22250a, "getEncryptUrl success : Original URL: " + str + " New URL: " + uri2);
            return uri2.toString();
        } catch (Exception e2) {
            gc.c(this.f22250a, "getEncryptUrl error: " + e2);
            return null;
        }
    }

    @Override // com.kwai.network.a.g6
    public String b() {
        return "1.0";
    }

    @Override // com.kwai.network.a.g6
    public void c() {
        gc.d(this.f22250a, "onServiceVerifySuccess");
        this.f22251b = 0;
    }

    @Override // com.kwai.network.a.g6
    public void d(String str) {
        gc.c(this.f22250a, "onServiceVerifyError:" + str);
        this.f22251b = this.f22251b + 1;
        ((d9) c9.f21864d).b("alliance_sdk_network_unsign_error", Z1.a.l("network_unsign_error: ", str));
    }

    @Override // com.kwai.network.a.g6
    public boolean e() {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        boolean zA = e0Var != null ? e0Var.a((h0) d5.SWITCH_ENABLE_INIT_KSTE_TASK, false) : false;
        if (this.f22253d != zA) {
            SharedPreferences.Editor editorEdit = ServiceManager.getContext().getSharedPreferences("net_idc_file_name", 0).edit();
            editorEdit.putBoolean("net_idc_sp_key_sig_config", zA);
            editorEdit.apply();
            this.f22253d = zA;
        }
        if (!zA) {
            return false;
        }
        gc.d(this.f22250a, "serverCount: " + this.f22251b + " localCount: " + this.f22252c);
        return this.f22252c < 3 && this.f22251b < 3;
    }

    public final void f(String str) {
        gc.d(this.f22250a, "onLocalKSTEError: " + str);
        this.f22252c = this.f22252c + 1;
        ((d9) c9.f21864d).b("alliance_sdk_network_sign_error", Z1.a.l("onLocalKSTEError:", str));
    }

    @Override // com.kwai.network.a.g6
    public void a(boolean z3, String str) {
        gc.d(this.f22250a, "onInitComplete: " + z3 + ", " + str);
        if (z3) {
            this.f22252c = 0;
            return;
        }
        ((d9) c9.f21864d).b("alliance_sdk_network_init_error", Z1.a.l("KSTE InitError: ", str));
    }

    @Override // com.kwai.network.a.g6
    public String b(String str) {
        try {
            gc.d(this.f22250a, "doDecrypt start {" + str + '}');
            byte[] bArrA = st.f23276a.a(ServiceManager.getContext(), C3139f.d(str));
            String str2 = this.f22250a;
            StringBuilder sb2 = new StringBuilder("doDecrypt done bytes.size=");
            sb2.append(bArrA != null ? Integer.valueOf(bArrA.length) : null);
            gc.d(str2, sb2.toString());
            if (bArrA != null) {
                if (!(bArrA.length == 0)) {
                    Charset charset = StandardCharsets.UTF_8;
                    Intrinsics.checkNotNullExpressionValue(charset, "StandardCharsets.UTF_8");
                    return new String(bArrA, charset);
                }
            }
            f("Decrypt Empty");
        } catch (Throwable th) {
            f("Decrypt error: " + th.getMessage());
        }
        return null;
    }

    @Override // com.kwai.network.a.g6
    public byte[] c(String str) {
        byte[] bytes;
        try {
            qt qtVar = st.f23276a;
            Context context = ServiceManager.getContext();
            if (str != null) {
                bytes = str.getBytes(AbstractC3930a.f34522a);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            } else {
                bytes = null;
            }
            byte[] bArrB = qtVar.b(context, bytes);
            if (bArrB == null || bArrB.length == 0) {
                f("Encrypt Empty");
            }
            String str2 = this.f22250a;
            StringBuilder sb2 = new StringBuilder("doEncrypt: ");
            sb2.append(str);
            sb2.append(" Encrypted ");
            sb2.append(bArrB == null ? null : Base64.encodeToString(bArrB, 0));
            gc.d(str2, sb2.toString());
            return bArrB;
        } catch (Exception e2) {
            f(e2.getMessage());
            return null;
        }
    }

    public final String e(String str) {
        if (str == null || str.length() == 0 || mb.u.H(str, "/", false)) {
            return null;
        }
        int iT = mb.u.T(str, "/", 0, 6);
        if (iT == -1) {
            return str;
        }
        String strSubstring = str.substring(iT + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }
}
