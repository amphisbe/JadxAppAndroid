package com.kwai.network.a;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public interface ln {

    public interface a {
        void a(float f5, float f10, int i7, int i9);
    }

    void a(int i7);

    void a(@NonNull a aVar);

    default void a(@NonNull xh xhVar, View view) {
    }

    @Nullable
    View b(int i7);

    default void b() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidDisappear");
    }

    @NonNull
    View c();

    @Nullable
    vi c(int i7);

    default void d() {
    }

    default void e() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onWillDisappear");
    }

    int f();

    @Nullable
    default y2 g() {
        return null;
    }

    @Nullable
    View h();

    default String i() {
        return String.valueOf(k());
    }

    @Nullable
    default xh j() {
        return null;
    }

    int k();

    default void l() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidLoad");
    }

    default void m() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidUnload");
    }

    default void n() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onDidAppear");
    }

    int o();

    default void a() {
        gc.a("ADBrowserLogger", i() + "ADScene.ADLifecycle onWillAppear");
    }
}
