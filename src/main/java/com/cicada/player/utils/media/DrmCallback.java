package com.cicada.player.utils.media;

/* JADX INFO: loaded from: classes2.dex */
public interface DrmCallback {
    byte[] requestKey(String str, byte[] bArr);

    byte[] requestProvision(String str, byte[] bArr);
}
