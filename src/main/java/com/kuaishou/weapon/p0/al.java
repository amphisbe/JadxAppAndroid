package com.kuaishou.weapon.p0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class al {
    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            String[] strArr = {"persist.sys.virtual_camera_flag", "persist.sys.camera_type", "persist.sys.camera_rotation"};
            int i7 = 0;
            for (int i9 = 0; i9 < 3; i9++) {
                String strA = aa.a().a(strArr[i9]);
                if (!TextUtils.isEmpty(strA)) {
                    String str = strArr[i9];
                    jSONObject.put(str.substring(str.lastIndexOf(46) + 1), strA);
                }
            }
            try {
                Class.forName("android.hardware.mockcamera.MockCamera");
                jSONObject.put("MockCamera", 1);
            } catch (ClassNotFoundException unused) {
            }
            String[] strArr2 = {"/sdcard/.imei.txt", "/sdcard/key.txt", "/sdcard/video/1.mp4", "/sdcard/video/test.txt", "/sdcard/video/.aa", "/sdcard/video/.new", "/sdcard/video/.old"};
            for (int i10 = 2; i10 < 7; i10++) {
                if (new File(strArr2[i10]).exists()) {
                    i7 |= 1 << i10;
                }
            }
            if (i7 > 0) {
                jSONObject.put("files", i7);
            }
        } catch (Exception unused2) {
        }
        return jSONObject;
    }

    public static JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            String[] strArr = {"/system/lib/.aa", "/sdcard/my/34.png", "/sdcard/my/do_not_change.txt", "/sdcard/my/34.mp4", "/sdcard/my/44.mp4", "/sdcard/QQ=99932701/", "/sdcard/QQ=99932701/Dict.txt"};
            int i7 = 0;
            for (int i9 = 0; i9 < 7; i9++) {
                if (new File(strArr[i9]).exists()) {
                    i7 |= 1 << i9;
                }
            }
            if (i7 > 0) {
                jSONObject.put("files", i7);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static int c() {
        String[] strArr = {"/system/lib.aa", "/system/lib/ccc"};
        int i7 = 0;
        for (int i9 = 0; i9 < 2; i9++) {
            try {
                if (new File(strArr[i9]).exists()) {
                    i7 |= 1 << i9;
                }
            } catch (Exception unused) {
            }
        }
        return i7;
    }

    public static boolean a(Context context) {
        try {
            String[] strArr = {"/storage/emulated/0/DCIM/Camera/virtual.mp4", "/storage/emulated/0/DCIM/Camera1/virtual.mp4", "/storage/emulated/0/DCIM/Camera1/no-silent.jpg", "/storage/emulated/0/DCIM/Camera1/disable.jpg", "/storage/emulated/0/DCIM/Camera1/no_toast.jpg"};
            for (int i7 = 0; i7 < 5; i7++) {
                if (new File(strArr[i7]).exists()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static JSONObject b(Context context) {
        String[] strArr = {"/sdcard/my/44.mp4", "/system/lib/lic"};
        String[] strArr2 = {"com.yky"};
        JSONObject jSONObject = new JSONObject();
        try {
            int iA = bn.a(strArr);
            if (iA > 0) {
                jSONObject.put("f", iA);
            }
            context.getPackageManager().getApplicationInfo(strArr2[0], 0);
            jSONObject.put(strArr2[0], 1);
        } catch (PackageManager.NameNotFoundException | JSONException | Exception unused) {
        }
        return jSONObject;
    }
}
