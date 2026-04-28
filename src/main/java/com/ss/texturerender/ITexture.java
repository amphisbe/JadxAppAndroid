package com.ss.texturerender;

/* JADX INFO: loaded from: classes3.dex */
public interface ITexture extends IRef {
    int getTexTarget();

    int lock();

    int tryLock(int i7);

    void unlock();
}
