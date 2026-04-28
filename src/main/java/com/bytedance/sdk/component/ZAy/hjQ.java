package com.bytedance.sdk.component.ZAy;

/* JADX INFO: loaded from: classes.dex */
public enum hjQ {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    @Override // java.lang.Enum
    public String toString() {
        return this == PRIVATE ? "private" : this == PROTECTED ? "protected" : "public";
    }
}
