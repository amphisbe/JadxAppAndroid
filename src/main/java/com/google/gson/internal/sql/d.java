package com.google.gson.internal.sql;

import com.google.gson.internal.bind.AbstractC3034c;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AbstractC3034c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20637c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Class cls, int i7) {
        super(cls);
        this.f20637c = i7;
    }

    @Override // com.google.gson.internal.bind.AbstractC3034c
    public final Date b(Date date) {
        switch (this.f20637c) {
            case 0:
                return new java.sql.Date(date.getTime());
            default:
                return new Timestamp(date.getTime());
        }
    }
}
