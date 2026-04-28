package com.blankj.utilcode.util;

import android.app.Application;
import androidx.core.content.FileProvider;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes.dex */
public class UtilsFileProvider extends FileProvider {
    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public final boolean onCreate() {
        AbstractC4667b.k((Application) getContext().getApplicationContext());
        return true;
    }
}
