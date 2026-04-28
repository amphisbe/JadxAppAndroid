package com.ss.texturerender;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class TextureRenderHelper {
    public static Class<?> getClzUsingPluginLoader(int i7, String str) throws Exception {
        if (i7 < 0 || TextUtils.isEmpty(str)) {
            throw new Exception("pluginName or/and className is empty");
        }
        ClassLoader classLoader = TextureRenderConfig.getClassLoader(i7);
        return classLoader == null ? Class.forName(str) : Class.forName(str, true, classLoader);
    }
}
