package com.ss.ttvideoengine.database;

/* JADX INFO: loaded from: classes4.dex */
public interface IKVStorageProvider {
    default IKVStorage getKVStorage(String str) {
        throw new UnsupportedOperationException("Not implemented on this provider");
    }
}
