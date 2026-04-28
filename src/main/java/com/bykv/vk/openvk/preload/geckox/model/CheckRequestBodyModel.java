package com.bykv.vk.openvk.preload.geckox.model;

import com.bykv.vk.openvk.preload.a.a.b;
import com.bytedance.vodsetting.Module;
import com.kuaishou.weapon.p0.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CheckRequestBodyModel {

    @b(a = Module.COMMON)
    private Common common;

    @b(a = "custom")
    private Map<String, Map<String, Object>> custom;

    @b(a = "deployment")
    private Map<String, List<ChannelInfo>> deployment;

    @b(a = "deployments")
    private Map<String, Object> deployments;

    @b(a = "local")
    private Map<String, Map<String, LocalChannel>> local;

    public static class Channel {

        @b(a = t.j)
        String channelName;

        @b(a = "l_v")
        public String localVersion;

        public Channel(String str) {
            this.channelName = str;
        }
    }

    public static class ChannelInfo {

        @b(a = "channel")
        private String channel;

        @b(a = "local_version")
        private long localVersion;

        public ChannelInfo(String str, long j) {
            this.channel = str;
            this.localVersion = j;
        }
    }

    public static class Channels {

        @b(a = "channels")
        public List<Channel> channels = new ArrayList();
    }

    public static class Group {

        @b(a = "group_name")
        public String groupName;

        @b(a = "target_channels")
        public List<TargetChannel> targetChannels;
    }

    public enum GroupType {
        NORMAL("normal"),
        HIGHPRIORITY("high_priority");

        private String value;

        GroupType(String str) {
            this.value = str;
        }

        public final String getValue() {
            return this.value;
        }
    }

    public static class LocalChannel {

        @b(a = "l_v")
        public Long localVersion;
    }

    public static class ProcessorParams {

        @b(a = "domain")
        public String domain;
    }

    public static class TargetChannel {

        @b(a = t.j)
        public String channelName;

        @b(a = "t_v")
        public Long targetVersion;

        public TargetChannel() {
        }

        public TargetChannel(String str) {
            this.channelName = str;
        }

        public TargetChannel(String str, Long l9) {
            this.channelName = str;
            this.targetVersion = l9;
        }
    }

    public void putChannelInfo(String str, List<ChannelInfo> list) {
        if (this.deployment == null) {
            this.deployment = new HashMap();
        }
        this.deployment.put(str, list);
    }

    public void setCommon(Common common) {
        this.common = common;
    }

    public void setCustom(Map<String, Map<String, Object>> map) {
        this.custom = map;
    }

    public void setDeployments(Map<String, Object> map) {
        this.deployments = map;
    }

    public void setLocal(Map<String, Map<String, LocalChannel>> map) {
        this.local = map;
    }
}
