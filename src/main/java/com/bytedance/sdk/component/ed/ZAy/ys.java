package com.bytedance.sdk.component.ed.ZAy;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ys extends TH {
    List<String> ZAy;
    List<String> ed;

    public ys(List<String> list, List<String> list2) {
        this.ZAy = list;
        this.ed = list2;
    }

    public static final class ZAy {
        private final List<String> ZAy = new ArrayList();
        private final List<String> ed = new ArrayList();

        public ZAy ZAy(String str, String str2) {
            this.ZAy.add(str);
            this.ed.add(str2);
            return this;
        }

        public ys ZAy() {
            return new ys(this.ZAy, this.ed);
        }
    }
}
