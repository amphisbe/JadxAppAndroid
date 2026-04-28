package com.mbridge.msdk.mbsignalcommon.windvane;

/* JADX INFO: loaded from: classes3.dex */
public enum d {
    JS("js", "application/x-javascript"),
    CSS("css", "text/css"),
    JPG("jpg", "image/jpeg"),
    JPEG("jpep", "image/jpeg"),
    PNG("png", "image/png"),
    WEBP("webp", "image/webp"),
    GIF("gif", "image/gif"),
    HTM("htm", "text/html"),
    HTML("html", "text/html");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f26722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f26723b;

    d(String str, String str2) {
        this.f26722a = str;
        this.f26723b = str2;
    }

    public String a() {
        return this.f26723b;
    }

    public String b() {
        return this.f26722a;
    }
}
