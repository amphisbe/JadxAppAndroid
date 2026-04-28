package com.kwai.network.a;

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface vi {

    public interface a {
        @NonNull
        nj a();

        float b();

        @NonNull
        Rect c();
    }

    @Nullable
    default View a() {
        return null;
    }

    @NonNull
    a b();

    @Nullable
    a c();

    @Nullable
    View d();
}
