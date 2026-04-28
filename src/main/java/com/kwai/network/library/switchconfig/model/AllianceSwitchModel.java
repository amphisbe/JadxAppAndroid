package com.kwai.network.library.switchconfig.model;

import androidx.annotation.Keep;
import com.kwai.network.a.t7;
import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class AllianceSwitchModel extends t7 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f24162a;

    public static class SwitchItemModel extends t7 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f24164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f24165c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f24166d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public t7 f24167e;

        @Keep
        public SwitchItemModel() {
        }
    }

    public static class SwitchItemWrap extends t7 implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f24168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public ArrayList f24169b;

        @Keep
        public SwitchItemWrap() {
        }
    }

    @Keep
    public AllianceSwitchModel() {
    }
}
