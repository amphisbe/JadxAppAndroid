package com.android.billingclient.api;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzcv {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f12803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BillingResult f12804b;

    public zzcv(BillingResult billingResult, List list) {
        this.f12803a = list;
        this.f12804b = billingResult;
    }

    public final BillingResult zza() {
        return this.f12804b;
    }

    public final List zzb() {
        return this.f12803a;
    }
}
