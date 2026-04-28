package com.bytedance.bdtracker;

import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
public final class i extends Lambda implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f17604a = new i();

    public i() {
        super(1);
    }

    @Override // W9.l
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke(String str) {
        return str == null ? "DDL failed" : (str.hashCode() == -1867169789 && str.equals("success")) ? "DDL response data empty" : str;
    }
}
