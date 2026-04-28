package com.bytedance.vcloud.abrmodule;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ABRResult {
    private List<ABRResultElement> elements = new ArrayList();

    public void add(ABRResultElement aBRResultElement) {
        this.elements.add(aBRResultElement);
    }

    public ABRResultElement get(int i7) {
        return this.elements.get(i7);
    }

    public int size() {
        return this.elements.size();
    }
}
