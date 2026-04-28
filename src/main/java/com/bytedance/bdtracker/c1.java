package com.bytedance.bdtracker;

import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class c1 extends b1 {
    public c1(HashSet<String> hashSet, HashMap<String, HashSet<String>> map) {
        super(hashSet, map);
    }

    @Override // com.bytedance.bdtracker.b1
    public boolean a(String str) {
        return !this.f17406a.contains(str);
    }

    @Override // com.bytedance.bdtracker.b1
    public boolean a(HashSet<String> hashSet, String str) {
        return !hashSet.contains(str);
    }
}
