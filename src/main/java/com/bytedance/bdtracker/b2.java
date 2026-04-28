package com.bytedance.bdtracker;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b2 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f17409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q1 f17410g;

    public b2(d dVar, Context context, q1 q1Var) {
        super(false, false);
        this.f17409f = dVar;
        this.f17408e = context;
        this.f17410g = q1Var;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "Package";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) throws JSONException {
        ApplicationInfo applicationInfo;
        String packageName = this.f17408e.getPackageName();
        if (TextUtils.isEmpty(this.f17410g.f17881c.getZiJieCloudPkg())) {
            jSONObject.put("package", packageName);
        } else {
            this.f17409f.f17455D.debug("has zijie pkg", new Object[0]);
            jSONObject.put("package", this.f17410g.f17881c.getZiJieCloudPkg());
            jSONObject.put("real_package_name", packageName);
        }
        try {
            int iA = t4.a(this.f17408e);
            jSONObject.put("app_version", !TextUtils.isEmpty(this.f17410g.f17881c.getVersion()) ? this.f17410g.f17881c.getVersion() : t4.b(this.f17408e));
            jSONObject.put("app_version_minor", !TextUtils.isEmpty(this.f17410g.f17881c.getVersionMinor()) ? this.f17410g.f17881c.getVersionMinor() : "");
            if (this.f17410g.f17881c.getVersionCode() != 0) {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, this.f17410g.f17881c.getVersionCode());
            } else {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_VERSIONCODE, iA);
            }
            if (this.f17410g.f17881c.getUpdateVersionCode() != 0) {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, this.f17410g.f17881c.getUpdateVersionCode());
            } else {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_UPDATEVERSIONCODE, iA);
            }
            if (this.f17410g.f17881c.getManifestVersionCode() != 0) {
                jSONObject.put("manifest_version_code", this.f17410g.f17881c.getManifestVersionCode());
            } else {
                jSONObject.put("manifest_version_code", iA);
            }
            if (!TextUtils.isEmpty(this.f17410g.f17881c.getAppName())) {
                jSONObject.put(TTVideoEngineInterface.PLAY_API_KEY_APPNAME, this.f17410g.f17881c.getAppName());
            }
            if (!TextUtils.isEmpty(this.f17410g.f17881c.getTweakedChannel())) {
                jSONObject.put("tweaked_channel", this.f17410g.f17881c.getTweakedChannel());
            }
            PackageInfo packageInfoA = t4.a(this.f17408e, packageName, 0);
            if (packageInfoA == null || (applicationInfo = packageInfoA.applicationInfo) == null) {
                return true;
            }
            int i7 = applicationInfo.labelRes;
            if (i7 <= 0) {
                return true;
            }
            try {
                jSONObject.put("display_name", this.f17408e.getString(i7));
                return true;
            } catch (Throwable unused) {
                return true;
            }
        } catch (Throwable th) {
            this.f17409f.f17455D.error("Load package info failed.", th, new Object[0]);
            return false;
        }
    }
}
