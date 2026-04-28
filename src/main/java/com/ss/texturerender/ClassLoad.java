package com.ss.texturerender;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("UTILS")
class ClassLoad {
    @CalledByNative
    public static Object getClassLoader() {
        return ClassLoad.class.getClassLoader();
    }
}
