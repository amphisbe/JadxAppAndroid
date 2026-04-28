package com.bytedance.adsdk.ZAy.ed.pc;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public enum pc implements ys {
    LEFT_PAREN("("),
    RIGHT_PAREN(")"),
    LEFT_BRACKET("["),
    RIGHT_BRACKET("]"),
    COMMA(",");

    private static final Map<String, pc> HFI;
    private final String qQ;

    static {
        HashMap map = new HashMap(128);
        HFI = map;
        for (pc pcVar : map.values()) {
            HFI.put(pcVar.ZAy(), pcVar);
        }
    }

    pc(String str) {
        this.qQ = str;
    }

    public static boolean ZAy(ys ysVar) {
        return ysVar instanceof pc;
    }

    public String ZAy() {
        return this.qQ;
    }
}
