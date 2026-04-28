package com.kuaishou.security.kste.export;

/* JADX INFO: loaded from: classes3.dex */
public class KSTEResult {
    public byte[] result;
    public Code retCode;

    public enum Code {
        INVOKE_OK(0),
        INVOKE_FAIL(1),
        INVOKE_TIMEOUT(2),
        INVOKE_OFFLINE(3),
        INVOKE_PARAM_INVALID(4);

        public final int value;

        Code(int i7) {
            this.value = i7;
        }
    }

    public KSTEResult(Code code, byte[] bArr) {
        this.retCode = code;
        this.result = bArr;
    }

    public byte[] getResult() {
        return this.result;
    }

    public Code getRetCode() {
        return this.retCode;
    }

    public void setResult(byte[] bArr) {
        this.result = bArr;
    }

    public void setRetCode(Code code) {
        this.retCode = code;
    }
}
