package com.applovin.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: com.applovin.impl.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1128x {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static C1128x f16239e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Object f16240f = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bundle f16241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f16242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f16244d;

    private C1128x(Context context) throws Throwable {
        Bundle bundle;
        int iIntValue;
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            bundle = applicationInfo.metaData;
        } catch (PackageManager.NameNotFoundException e2) {
            e = e2;
            bundle = null;
        } catch (Throwable th) {
            th = th;
            bundle = null;
            this.f16241a = bundle;
            this.f16244d = null;
            throw th;
        }
        try {
            try {
                String str = applicationInfo.processName;
                this.f16241a = bundle;
                this.f16244d = str;
            } catch (Throwable th2) {
                th = th2;
                this.f16241a = bundle;
                this.f16244d = null;
                throw th;
            }
        } catch (PackageManager.NameNotFoundException e10) {
            e = e10;
            com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to get meta data.", e);
            this.f16241a = bundle;
            this.f16244d = null;
        }
        boolean z3 = false;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            int eventType = xmlResourceParserOpenXmlResourceParser.getEventType();
            iIntValue = 0;
            boolean zBooleanValue = false;
            do {
                if (2 == eventType) {
                    try {
                        if (xmlResourceParserOpenXmlResourceParser.getName().equals(MimeTypes.BASE_TYPE_APPLICATION)) {
                            for (int i7 = 0; i7 < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i7++) {
                                String attributeName = xmlResourceParserOpenXmlResourceParser.getAttributeName(i7);
                                String attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(i7);
                                if (attributeName.equals("networkSecurityConfig")) {
                                    iIntValue = Integer.valueOf(attributeValue.substring(1)).intValue();
                                } else if (attributeName.equals("usesCleartextTraffic")) {
                                    zBooleanValue = Boolean.valueOf(attributeValue).booleanValue();
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        z3 = zBooleanValue;
                        try {
                            com.applovin.impl.sdk.o.c("AndroidManifest", "Failed to parse AndroidManifest.xml.", th);
                            return;
                        } finally {
                            this.f16242b = iIntValue;
                            this.f16243c = z3;
                        }
                    }
                }
                eventType = xmlResourceParserOpenXmlResourceParser.next();
            } while (eventType != 1);
            this.f16242b = iIntValue;
            this.f16243c = zBooleanValue;
        } catch (Throwable th4) {
            th = th4;
            iIntValue = 0;
        }
    }

    public static C1128x a(Context context) {
        C1128x c1128x;
        synchronized (f16240f) {
            try {
                if (f16239e == null) {
                    f16239e = new C1128x(context);
                }
                c1128x = f16239e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1128x;
    }

    public boolean a(String str) {
        Bundle bundle = this.f16241a;
        if (bundle != null) {
            return bundle.containsKey(str);
        }
        return false;
    }

    public boolean a(String str, boolean z3) {
        Bundle bundle = this.f16241a;
        return bundle != null ? bundle.getBoolean(str, z3) : z3;
    }

    public String a() {
        return this.f16244d;
    }
}
