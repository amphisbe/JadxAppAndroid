package com.applovin.impl;

import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f16252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.applovin.impl.sdk.k f16253b;

    public x1(Map map, com.applovin.impl.sdk.k kVar) {
        this.f16252a = map == null ? Collections.emptyMap() : map;
        this.f16253b = kVar;
    }

    public Drawable a() {
        Object obj = this.f16252a.get("google_watermark");
        if (!a(obj)) {
            this.f16253b.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f16253b.O().b("GoogleWatermarkGenerator", "Unable to render invalid watermark: " + obj);
            }
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode((String) obj, 0);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.applovin.impl.sdk.k.o().getResources(), BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            return bitmapDrawable;
        } catch (Throwable th) {
            this.f16253b.O();
            if (com.applovin.impl.sdk.o.a()) {
                this.f16253b.O().a("GoogleWatermarkGenerator", "Failed to render watermark", th);
            }
            return null;
        }
    }

    public String b() {
        return "google watermark";
    }

    public boolean c() {
        return a(this.f16252a.get("google_watermark"));
    }

    private boolean a(Object obj) {
        return (obj instanceof String) && StringUtils.isValidString((String) obj);
    }
}
