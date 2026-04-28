package com.kwai.network.a;

import g8.EnumC3521a;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface qs {
    EnumC3521a[] value() default {EnumC3521a.f32383a};
}
