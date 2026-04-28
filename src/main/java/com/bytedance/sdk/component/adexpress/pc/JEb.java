package com.bytedance.sdk.component.adexpress.pc;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public class JEb {

    public enum ZAy {
        HTML("text/html"),
        CSS("text/css"),
        JS("application/x-javascript"),
        IMAGE("image/*");

        private String ys;

        ZAy(String str) {
            this.ys = str;
        }

        public String ZAy() {
            return this.ys;
        }
    }

    public static ZAy ZAy(String str) {
        ZAy zAy = ZAy.IMAGE;
        if (!TextUtils.isEmpty(str)) {
            try {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    if (path.endsWith(".css")) {
                        zAy = ZAy.CSS;
                    } else if (path.endsWith(".js")) {
                        zAy = ZAy.JS;
                    } else if (!path.endsWith(".jpg") && !path.endsWith(".gif") && !path.endsWith(".png") && !path.endsWith(".jpeg") && !path.endsWith(".webp") && !path.endsWith(".bmp") && !path.endsWith(".ico") && path.endsWith(".html")) {
                        zAy = ZAy.HTML;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return zAy;
    }

    public static boolean ed(String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null) {
            return false;
        }
        String path = uri.getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        return path.endsWith(".gif");
    }
}
