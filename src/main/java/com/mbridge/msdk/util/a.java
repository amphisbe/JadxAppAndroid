package com.mbridge.msdk.util;

import android.text.TextUtils;
import com.just.agentweb.DefaultWebClient;
import com.ss.mediakit.medialoader.AVMDLDataLoader;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static int a(int i7, String str) {
        int i9;
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (TextUtils.isEmpty(str)) {
            return i7;
        }
        int i10 = 15;
        if (str.startsWith("errorCode: ") && str.length() > 16) {
            return Integer.parseInt(str.substring(11, 15));
        }
        if (!str.equals("do not have sorceList")) {
            if (!str.equals("Network error,UnknownHostException")) {
                if (!str.equals("v3 is timeout")) {
                    if (!str.equals("Current unit is loading!") && !str.equals("current unit is loading")) {
                        if (!str.equals("Network error,I/O exception response null")) {
                            if (!str.equals("Network error,ConnectException")) {
                                if (!str.equals("Network error,socket timeout exception")) {
                                    if (!str.equals("Network error,disconnected network exception")) {
                                        if (!str.equals("Network error,timeout exception")) {
                                            if (!str.startsWith("Network error,please check state code")) {
                                                if (!str.equals("Network error,I/O exception contents null")) {
                                                    if (!str.equals("Network unknown error")) {
                                                        if (str.equals("Network error,I/O exception")) {
                                                            i9 = i7 + 600;
                                                            i10 = 13;
                                                        } else if (str.equals("web env is not support")) {
                                                            i9 = i7 + 600;
                                                            i10 = 14;
                                                        } else if (str.equals("Network error,unknown")) {
                                                            i9 = i7 + 600;
                                                        } else if (str.equals("Network error，sslp exception")) {
                                                            i9 = i7 + 600;
                                                            i10 = 16;
                                                        } else if (str.startsWith("Cast exception, return data")) {
                                                            i9 = i7 + 600;
                                                            i10 = 17;
                                                        } else if (str.equals("REQUEST_TIMEOUT")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.startsWith("The server returns an exception")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("APP ALREADY INSTALLED") || str.equals("Need show campaign list is NULL!")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.startsWith("load no ad")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("No video campaign")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("EXCEPTION_RETURN_EMPTY")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                                                            i9 = i7 + 700;
                                                        } else if (str.equals("banner res load failed")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.equals("resource load timeout is tpl: false")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.startsWith("resource download failed")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.equals("temp preload success but isReady false")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.equals("temp resource download failed")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.equals("tpl temp resource download failed")) {
                                                            i9 = i7 + 800;
                                                        } else if (str.equals("resource load timeout is tpl: true")) {
                                                            i9 = i7 + 800;
                                                        } else {
                                                            if (!str.startsWith(DefaultWebClient.HTTPS_SCHEME) && !str.startsWith(DefaultWebClient.HTTP_SCHEME)) {
                                                                if (str.equals("mraid resource write fail")) {
                                                                    i9 = i7 + 800;
                                                                } else if (str.startsWith("data save failed:")) {
                                                                    i9 = i7 + 800;
                                                                } else {
                                                                    if (!str.equals("resource load timeout")) {
                                                                        if (str.startsWith("tpl temp preload failed")) {
                                                                            i9 = i7 + 800;
                                                                        }
                                                                        return i7;
                                                                    }
                                                                    i9 = i7 + 800;
                                                                }
                                                            }
                                                            i9 = i7 + 800;
                                                        }
                                                        return i9 + i10;
                                                    }
                                                    i9 = i7 + 600;
                                                    i10 = 12;
                                                    return i9 + i10;
                                                }
                                                i9 = i7 + 600;
                                                i10 = 11;
                                                return i9 + i10;
                                            }
                                            i9 = i7 + 600;
                                            i10 = 10;
                                            return i9 + i10;
                                        }
                                        i9 = i7 + 600;
                                        i10 = 9;
                                        return i9 + i10;
                                    }
                                    i9 = i7 + 600;
                                    i10 = 8;
                                    return i9 + i10;
                                }
                                i9 = i7 + 600;
                                i10 = 7;
                                return i9 + i10;
                            }
                            i9 = i7 + 600;
                            i10 = 6;
                            return i9 + i10;
                        }
                        i9 = i7 + 600;
                        i10 = 5;
                        return i9 + i10;
                    }
                    i9 = i7 + 600;
                    i10 = 4;
                    return i9 + i10;
                }
                i9 = i7 + 600;
                i10 = 3;
                return i9 + i10;
            }
            i9 = i7 + 600;
            i10 = 2;
            return i9 + i10;
        }
        i9 = i7 + 600;
        i10 = 1;
        return i9 + i10;
    }

    public static int b(int i7, String str) {
        return i7 + AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
    }
}
