package com.example.shortsky.data;

import b7.InterfaceC0981b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/example/shortsky/data/VpnEmulatorRule;", "", "vpn", "", "emulator", "<init>", "(ZZ)V", "getVpn", "()Z", "setVpn", "(Z)V", "getEmulator", "setEmulator", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class VpnEmulatorRule {

    @InterfaceC0981b("emulator")
    private boolean emulator;

    @InterfaceC0981b("vpn")
    private boolean vpn;

    /* JADX WARN: Illegal instructions before constructor call */
    public VpnEmulatorRule() {
        boolean z3 = false;
        this(z3, z3, 3, null);
    }

    public static /* synthetic */ VpnEmulatorRule copy$default(VpnEmulatorRule vpnEmulatorRule, boolean z3, boolean z7, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            z3 = vpnEmulatorRule.vpn;
        }
        if ((i7 & 2) != 0) {
            z7 = vpnEmulatorRule.emulator;
        }
        return vpnEmulatorRule.copy(z3, z7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getVpn() {
        return this.vpn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEmulator() {
        return this.emulator;
    }

    public final VpnEmulatorRule copy(boolean vpn, boolean emulator) {
        return new VpnEmulatorRule(vpn, emulator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpnEmulatorRule)) {
            return false;
        }
        VpnEmulatorRule vpnEmulatorRule = (VpnEmulatorRule) other;
        return this.vpn == vpnEmulatorRule.vpn && this.emulator == vpnEmulatorRule.emulator;
    }

    public final boolean getEmulator() {
        return this.emulator;
    }

    public final boolean getVpn() {
        return this.vpn;
    }

    public int hashCode() {
        return Boolean.hashCode(this.emulator) + (Boolean.hashCode(this.vpn) * 31);
    }

    public final void setEmulator(boolean z3) {
        this.emulator = z3;
    }

    public final void setVpn(boolean z3) {
        this.vpn = z3;
    }

    public String toString() {
        return "VpnEmulatorRule(vpn=" + this.vpn + ", emulator=" + this.emulator + ")";
    }

    public VpnEmulatorRule(boolean z3, boolean z7) {
        this.vpn = z3;
        this.emulator = z7;
    }

    public /* synthetic */ VpnEmulatorRule(boolean z3, boolean z7, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? false : z3, (i7 & 2) != 0 ? false : z7);
    }
}
