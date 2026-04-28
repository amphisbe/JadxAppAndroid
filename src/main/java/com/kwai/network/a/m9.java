package com.kwai.network.a;

import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class m9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Random f22705a = new Random();

    public static boolean a(float f5) {
        if (f5 <= 0.0f) {
            return false;
        }
        return f5 >= 1.0f || f22705a.nextFloat() <= f5;
    }
}
