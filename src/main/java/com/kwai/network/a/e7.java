package com.kwai.network.a;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes3.dex */
public class e7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f21988a = Charset.forName(com.mbridge.msdk.playercommon.exoplayer2.C.ASCII_NAME);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f21989b = Charset.forName("UTF-8");

    public static Charset a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
