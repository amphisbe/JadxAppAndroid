package com.ss.ttvideoengine.portrait;

/* JADX INFO: loaded from: classes4.dex */
public interface IPortrait {
    public static final IPortrait EMPTY = new IPortrait() { // from class: com.ss.ttvideoengine.portrait.IPortrait.1
    };
    public static final int ID_NETWORK = 1;

    default int getId() {
        return 0;
    }
}
