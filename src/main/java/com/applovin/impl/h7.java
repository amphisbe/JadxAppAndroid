package com.applovin.impl;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class h7 implements d4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f14079a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f14080b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Uri f14081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Uri f14082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f14083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f14084f;

    public static h7 a(c8 c8Var, com.applovin.impl.sdk.k kVar) {
        if (c8Var == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (kVar == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        c8 c8VarC = c8Var.c("StaticResource");
        if (c8VarC == null || !URLUtil.isValidUrl(c8VarC.d())) {
            kVar.O();
            if (!com.applovin.impl.sdk.o.a()) {
                return null;
            }
            kVar.O().b("VastIndustryIcon", "Unable to create industry icon.  No valid image URL found.");
            return null;
        }
        h7 h7Var = new h7();
        h7Var.f14081c = Uri.parse(c8VarC.d());
        c8 c8VarB = c8Var.b("IconClickThrough");
        if (c8VarB != null && URLUtil.isValidUrl(c8VarB.d())) {
            h7Var.f14082d = Uri.parse(c8VarB.d());
        }
        String str = (String) c8Var.a().get("width");
        int i7 = 0;
        int i9 = (str == null || Integer.parseInt(str) <= 0) ? 0 : Integer.parseInt(str);
        String str2 = (String) c8Var.a().get("height");
        if (str2 != null && Integer.parseInt(str2) > 0) {
            i7 = Integer.parseInt(str2);
        }
        int iIntValue = ((Integer) kVar.a(l4.f14616x4)).intValue();
        if (i9 <= 0 || i7 <= 0) {
            h7Var.f14084f = iIntValue;
            h7Var.f14083e = iIntValue;
        } else {
            double d9 = i9 / i7;
            int iMin = Math.min(Math.max(i9, i7), iIntValue);
            if (i9 >= i7) {
                h7Var.f14083e = iMin;
                h7Var.f14084f = (int) (((double) iMin) / d9);
            } else {
                h7Var.f14084f = iMin;
                h7Var.f14083e = (int) (((double) iMin) * d9);
            }
        }
        return h7Var;
    }

    public Set b() {
        return this.f14079a;
    }

    public Uri c() {
        return this.f14082d;
    }

    public int d() {
        return this.f14084f;
    }

    public Uri e() {
        return this.f14081c;
    }

    public Set f() {
        return this.f14080b;
    }

    public int g() {
        return this.f14083e;
    }

    public String toString() {
        return "VastIndustryIcon{imageUri='" + e() + "', clickUri='" + c() + "', width=" + g() + ", height=" + d() + "}";
    }

    public static ImageView a(Uri uri, Context context, com.applovin.impl.sdk.k kVar) {
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setClickable(true);
        imageView.setVisibility(8);
        ImageViewUtils.setImageUri(imageView, uri, kVar);
        return imageView;
    }

    public static h7 a(JSONObject jSONObject, com.applovin.impl.sdk.k kVar) {
        l7 l7VarA;
        l7 l7VarA2;
        if (jSONObject == null) {
            return null;
        }
        h7 h7Var = new h7();
        String string = JsonUtils.getString(jSONObject, "image_uri", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        h7Var.f14081c = Uri.parse(string);
        JSONArray jSONArrayU = Z1.a.u("click_trackers", jSONObject);
        for (int i7 = 0; i7 < jSONArrayU.length(); i7++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONArrayU, i7, (JSONObject) null);
            if (jSONObject2 != null && (l7VarA2 = l7.a(jSONObject2, kVar)) != null) {
                h7Var.f14079a.add(l7VarA2);
            }
        }
        JSONArray jSONArrayU2 = Z1.a.u("view_trackers", jSONObject);
        for (int i9 = 0; i9 < jSONArrayU2.length(); i9++) {
            JSONObject jSONObject3 = JsonUtils.getJSONObject(jSONArrayU2, i9, (JSONObject) null);
            if (jSONObject3 != null && (l7VarA = l7.a(jSONObject3, kVar)) != null) {
                h7Var.f14080b.add(l7VarA);
            }
        }
        String string2 = JsonUtils.getString(jSONObject, "click_uri", null);
        h7Var.f14082d = StringUtils.isValidString(string2) ? Uri.parse(string2) : null;
        h7Var.f14083e = JsonUtils.getInt(jSONObject, "width", 0);
        h7Var.f14084f = JsonUtils.getInt(jSONObject, "height", 0);
        return h7Var;
    }

    @Override // com.applovin.impl.d4
    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = this.f14079a.iterator();
        while (it.hasNext()) {
            jSONArray.put(((l7) it.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "click_trackers", jSONArray);
        JSONArray jSONArray2 = new JSONArray();
        Iterator it2 = this.f14080b.iterator();
        while (it2.hasNext()) {
            jSONArray.put(((l7) it2.next()).a());
        }
        JsonUtils.putJsonArray(jSONObject, "view_trackers", jSONArray2);
        Uri uri = this.f14081c;
        JsonUtils.putString(jSONObject, "image_uri", uri == null ? null : uri.toString());
        Uri uri2 = this.f14082d;
        JsonUtils.putString(jSONObject, "click_uri", uri2 != null ? uri2.toString() : null);
        JsonUtils.putInt(jSONObject, "width", this.f14083e);
        JsonUtils.putInt(jSONObject, "height", this.f14084f);
        return jSONObject;
    }
}
