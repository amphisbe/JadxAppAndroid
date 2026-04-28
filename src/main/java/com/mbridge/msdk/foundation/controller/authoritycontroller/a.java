package com.mbridge.msdk.foundation.controller.authoritycontroller;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f25148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f25149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f25150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f25151d;

    public void a(int i7) {
        this.f25148a = i7;
        this.f25149b = i7;
        this.f25150c = i7;
    }

    public void authDeviceIdStatus(int i7) {
        this.f25149b = i7;
    }

    public void authGenDataStatus(int i7) {
        this.f25148a = i7;
    }

    public void authOtherDataStatus(int i7) {
        this.f25151d = i7;
    }

    public void authSerialIdStatus(int i7) {
        this.f25150c = i7;
    }

    public int getAuthDeviceIdStatus() {
        return this.f25149b;
    }

    public int getAuthGenDataStatus() {
        return this.f25148a;
    }

    public int getAuthSerialIdStatus() {
        return this.f25150c;
    }

    public int getOtherDataStatus() {
        return this.f25151d;
    }

    public int getStatusByKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            str.getClass();
            switch (str) {
                case "authority_serial_id":
                    return this.f25150c;
                case "authority_device_id":
                    return this.f25149b;
                case "authority_general_data":
                    return this.f25148a;
                case "authority_other":
                    return this.f25151d;
            }
        }
        return 1;
    }
}
