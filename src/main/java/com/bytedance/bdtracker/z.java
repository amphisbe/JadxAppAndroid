package com.bytedance.bdtracker;

import android.text.TextUtils;
import com.bytedance.applog.encryptor.IEncryptorType;
import com.bytedance.mpaas.IEncryptor;

/* JADX INFO: loaded from: classes.dex */
public class z implements IEncryptorType, IEncryptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IEncryptor f18081a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18082b;

    public z(IEncryptor iEncryptor, String str) {
        this.f18081a = iEncryptor;
        this.f18082b = str;
    }

    @Override // com.bytedance.mpaas.IEncryptor
    public byte[] encrypt(byte[] bArr, int i7) {
        IEncryptor iEncryptor = this.f18081a;
        return iEncryptor == null ? bArr : iEncryptor.encrypt(bArr, i7);
    }

    @Override // com.bytedance.applog.encryptor.IEncryptorType
    public String encryptorType() {
        return TextUtils.isEmpty(this.f18082b) ? "a" : this.f18082b;
    }
}
