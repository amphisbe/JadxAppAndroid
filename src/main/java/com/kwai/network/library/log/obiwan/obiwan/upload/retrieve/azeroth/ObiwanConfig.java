package com.kwai.network.library.log.obiwan.obiwan.upload.retrieve.azeroth;

import androidx.annotation.Keep;
import com.kwai.network.a.t7;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ObiwanConfig extends t7 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LogConfig f24153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f24154b = Collections.emptyList();

    public static class LogConfig extends t7 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f24155a = 3;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f24156b = 10;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f24157c = 500;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f24158d = 30;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f24159e = 50;

        @Keep
        public LogConfig() {
        }
    }

    public static class Task extends t7 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24160a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f24161b;

        @Keep
        public Task() {
        }
    }

    @Keep
    public ObiwanConfig() {
    }
}
