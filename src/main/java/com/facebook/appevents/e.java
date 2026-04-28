package com.facebook.appevents;

import com.applovin.impl.N;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final HashSet f19506f = new HashSet();
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final JSONObject f19507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19511e;

    /* JADX WARN: Removed duplicated region for block: B:195:0x0351 A[LOOP:2: B:193:0x034b->B:195:0x0351, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x026a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r2
  0x0061: PHI (r2v21 java.lang.String) = (r2v0 java.lang.String), (r2v0 java.lang.String), (r2v20 java.lang.String) binds: [B:25:0x005f, B:46:0x00a6, B:43:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0179 A[Catch: all -> 0x016c, TRY_LEAVE, TryCatch #8 {all -> 0x016c, blocks: (B:77:0x0155, B:80:0x0161, B:82:0x0165, B:90:0x0179, B:91:0x017e, B:92:0x0195, B:94:0x019b, B:108:0x01c4, B:109:0x01cb, B:111:0x01cf, B:113:0x01d5, B:87:0x016f), top: B:224:0x0155 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e(java.lang.String r9, java.lang.String r10, java.lang.Double r11, android.os.Bundle r12, boolean r13, boolean r14, java.util.UUID r15) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.e.<init>(java.lang.String, java.lang.String, java.lang.Double, android.os.Bundle, boolean, boolean, java.util.UUID):void");
    }

    private final Object writeReplace() throws ObjectStreamException {
        String string = this.f19507a.toString();
        Intrinsics.checkNotNullExpressionValue(string, "jsonObject.toString()");
        return new d(string, this.f19511e, this.f19508b, this.f19509c);
    }

    public final String toString() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        JSONObject jSONObject = this.f19507a;
        return N.m("\"%s\", implicit: %b, json: %s", "java.lang.String.format(format, *args)", 3, new Object[]{jSONObject.optString("_eventName"), Boolean.valueOf(this.f19508b), jSONObject.toString()});
    }

    public e(String str, String str2, boolean z3, boolean z7) {
        JSONObject jSONObject = new JSONObject(str);
        this.f19507a = jSONObject;
        this.f19508b = z3;
        String strOptString = jSONObject.optString("_eventName");
        Intrinsics.checkNotNullExpressionValue(strOptString, "jsonObject.optString(Constants.EVENT_NAME_EVENT_KEY)");
        this.f19510d = strOptString;
        this.f19511e = str2;
        this.f19509c = z7;
    }
}
