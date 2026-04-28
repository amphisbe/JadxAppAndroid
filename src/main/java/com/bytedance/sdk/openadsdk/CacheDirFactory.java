package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ZAy.ed;
import com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ZAy.ZAy;
import com.bytedance.sdk.component.utils.qQ;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class CacheDirFactory {
    public static volatile ed MEDIA_CACHE_DIR = null;
    public static String ROOT_DIR = null;
    public static final int SPLASH_USE_INTERNAL_STORAGE = 1;
    private static String ZAy;

    private static ed ZAy() {
        if (MEDIA_CACHE_DIR == null) {
            synchronized (CacheDirFactory.class) {
                try {
                    if (MEDIA_CACHE_DIR == null) {
                        ZAy zAy = new ZAy();
                        MEDIA_CACHE_DIR = zAy;
                        zAy.ZAy(getRootDir());
                        MEDIA_CACHE_DIR.pc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return MEDIA_CACHE_DIR;
    }

    public static int getCacheType() {
        return 1;
    }

    public static String getDiskCacheDirPath(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getRootDir());
        return e.i(sb2, File.separator, str);
    }

    public static ed getICacheDir(int i7) {
        return ZAy();
    }

    public static String getImageCacheDir(String str) {
        if (ZAy == null) {
            ZAy = getDiskCacheDirPath(str);
        }
        return ZAy;
    }

    public static String getRootDir() {
        if (!TextUtils.isEmpty(ROOT_DIR)) {
            return ROOT_DIR;
        }
        File fileZAy = qQ.ZAy(uLe.ZAy(), com.bytedance.sdk.openadsdk.multipro.ed.JXf(), "tt_ad");
        if (fileZAy.isFile()) {
            fileZAy.delete();
        }
        if (!fileZAy.exists()) {
            fileZAy.mkdirs();
        }
        String absolutePath = fileZAy.getAbsolutePath();
        ROOT_DIR = absolutePath;
        return absolutePath;
    }
}
