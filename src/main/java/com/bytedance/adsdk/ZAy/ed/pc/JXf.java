package com.bytedance.adsdk.ZAy.ed.pc;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public enum JXf implements ys {
    QUESTION("?", 0),
    COLON(":", 0),
    DOUBLE_AMP("&&", 1),
    DOUBLE_BAR("||", 1),
    EQ("==", 2),
    GT(">", 2),
    LT("<", 2),
    LT_EQ("<=", 2),
    GT_EQ(">=", 2),
    NOT_EQ("!=", 2),
    PLUS("+", 3),
    MINUS("-", 3),
    MULTI("*", 4),
    DIVISION("/", 4),
    MOD("%", 4);

    private final String YF;
    private final int blP;
    private static final Map<String, JXf> NJ = new HashMap(128);
    private static final Set<JXf> uLe = new HashSet();

    static {
        for (JXf jXf : values()) {
            NJ.put(jXf.ZAy(), jXf);
            uLe.add(jXf);
        }
    }

    JXf(String str, int i7) {
        this.YF = str;
        this.blP = i7;
    }

    public static JXf ZAy(String str) {
        return NJ.get(str);
    }

    public int ed() {
        return this.blP;
    }

    public static boolean ZAy(ys ysVar) {
        return ysVar instanceof JXf;
    }

    public String ZAy() {
        return this.YF;
    }
}
