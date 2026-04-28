package com.mbridge.msdk.foundation.download;

/* JADX INFO: loaded from: classes3.dex */
public enum DownloadResourceType {
    DOWNLOAD_RESOURCE_TYPE_VIDEO(0),
    DOWNLOAD_RESOURCE_TYPE_ZIP(1),
    DOWNLOAD_RESOURCE_TYPE_IMAGE(2),
    DOWNLOAD_RESOURCE_TYPE_HTML(3),
    DOWNLOAD_RESOURCE_TYPE_OTHER(4),
    DOWNLOAD_RESOURCE_TYPE_APK(5);

    public int resourceType;

    DownloadResourceType(int i7) {
        this.resourceType = i7;
    }

    public static DownloadResourceType getDownloadResourceType(int i7) {
        if (i7 == 0) {
            return DOWNLOAD_RESOURCE_TYPE_VIDEO;
        }
        if (i7 == 1) {
            return DOWNLOAD_RESOURCE_TYPE_ZIP;
        }
        if (i7 == 2) {
            return DOWNLOAD_RESOURCE_TYPE_IMAGE;
        }
        if (i7 == 3) {
            return DOWNLOAD_RESOURCE_TYPE_HTML;
        }
        if (i7 == 4) {
            return DOWNLOAD_RESOURCE_TYPE_OTHER;
        }
        if (i7 != 5) {
            return null;
        }
        return DOWNLOAD_RESOURCE_TYPE_APK;
    }
}
