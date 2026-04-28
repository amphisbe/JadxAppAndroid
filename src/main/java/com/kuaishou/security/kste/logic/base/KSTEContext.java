package com.kuaishou.security.kste.logic.base;

/* JADX INFO: loaded from: classes3.dex */
public class KSTEContext {
    public static boolean bInterpLoadStatus = false;
    public static boolean bNeedUpdateBitcode = true;

    public enum Mode {
        SYNC(0),
        ASYNC(1);

        public final int value;

        Mode(int i7) {
            this.value = i7;
        }

        public int getIntValue() {
            return this.value;
        }
    }
}
