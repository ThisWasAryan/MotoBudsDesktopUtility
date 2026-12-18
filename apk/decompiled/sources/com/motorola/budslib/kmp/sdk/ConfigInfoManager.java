package com.motorola.budslib.kmp.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.budslib.kmp.sdk.constant.BudsConfigType;
import com.motorola.budslib.kmp.sdk.constant.BudsInfoType;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ToggleConfigs;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/ConfigInfoManager;", "", "Status", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ConfigInfoManager {
    public final Object a = new Object();
    public final LinkedHashMap b = new LinkedHashMap();
    public final LinkedHashMap c = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/budslib/kmp/sdk/ConfigInfoManager$Status;", "", "twslib-kmp_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Status {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[BudsConfigType.values().length];
            try {
                iArr[15] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BudsConfigType.Companion companion = BudsConfigType.h;
                iArr[16] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BudsConfigType.Companion companion2 = BudsConfigType.h;
                iArr[17] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BudsConfigType.Companion companion3 = BudsConfigType.h;
                iArr[18] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                BudsConfigType.Companion companion4 = BudsConfigType.h;
                iArr[13] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                BudsConfigType.Companion companion5 = BudsConfigType.h;
                iArr[14] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public final BudsConfig a(BudsConfigType budsConfigType) {
        BudsConfig budsConfig;
        synchronized (this.a) {
            try {
                switch (budsConfigType.ordinal()) {
                    case 13:
                    case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                        budsConfigType = BudsConfigType.m;
                        break;
                    case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                    case 16:
                    case 17:
                    case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                        budsConfigType = BudsConfigType.n;
                        break;
                }
                LinkedHashMap linkedHashMap = this.b;
                Object obj = linkedHashMap.get(budsConfigType);
                if (obj == null) {
                    obj = (BudsConfig) budsConfigType.g.invoke();
                    linkedHashMap.put(budsConfigType, obj);
                }
                budsConfig = (BudsConfig) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return budsConfig;
    }

    public final EqualiserConfig b() {
        EqualiserConfig equaliserConfig;
        synchronized (this.a) {
            BudsConfig budsConfigA = a(BudsConfigType.n);
            budsConfigA.getClass();
            equaliserConfig = (EqualiserConfig) budsConfigA;
        }
        return equaliserConfig;
    }

    public final BudsInfo c(BudsInfoType budsInfoType) {
        BudsInfo budsInfo;
        synchronized (this.a) {
            try {
                LinkedHashMap linkedHashMap = this.c;
                Object obj = linkedHashMap.get(budsInfoType);
                if (obj == null) {
                    obj = (BudsInfo) budsInfoType.g.invoke();
                    linkedHashMap.put(budsInfoType, obj);
                }
                budsInfo = (BudsInfo) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return budsInfo;
    }

    public final void d(AudioSharingConfig audioSharingConfig) {
        AudioSharingConfig audioSharingConfig2;
        if (audioSharingConfig == null) {
            return;
        }
        synchronized (this.a) {
            synchronized (this.a) {
                BudsConfig budsConfigA = a(BudsConfigType.o);
                budsConfigA.getClass();
                audioSharingConfig2 = (AudioSharingConfig) budsConfigA;
            }
            audioSharingConfig2.b = audioSharingConfig.b;
            audioSharingConfig2.c = audioSharingConfig.c;
            audioSharingConfig2.d = audioSharingConfig.d;
            String str = audioSharingConfig.e;
            str.getClass();
            audioSharingConfig2.e = str;
            byte[] bArr = audioSharingConfig.f;
            bArr.getClass();
            audioSharingConfig2.f = bArr;
        }
    }

    public final void e(int i, EqualiserConfig equaliserConfig) {
        synchronized (this.a) {
            try {
                EqualiserConfig equaliserConfigB = b();
                if (i == 0) {
                    equaliserConfigB.b = equaliserConfig.b;
                } else if (i == 1) {
                    equaliserConfigB.c = equaliserConfig.c;
                    List list = equaliserConfig.f;
                    list.getClass();
                    equaliserConfigB.f = list;
                } else if (i == 2) {
                    equaliserConfigB.e = equaliserConfig.e;
                } else if (i != 3) {
                    List list2 = equaliserConfig.g;
                    list2.getClass();
                    equaliserConfigB.g = list2;
                } else {
                    equaliserConfigB.d = equaliserConfig.d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(ToggleUnit toggleUnit) {
        ToggleConfigs toggleConfigs;
        synchronized (this.a) {
            synchronized (this.a) {
                BudsConfig budsConfigA = a(BudsConfigType.l);
                budsConfigA.getClass();
                toggleConfigs = (ToggleConfigs) budsConfigA;
            }
            int i = toggleUnit.c;
            int i2 = toggleUnit.b;
            int i3 = toggleUnit.a;
            if (i3 == 0) {
                int[] iArr = toggleConfigs.b;
                if (i2 < iArr.length) {
                    iArr[i2] = i;
                }
            } else if (i3 == 1) {
                int[] iArr2 = toggleConfigs.c;
                if (i2 < iArr2.length) {
                    iArr2[i2] = i;
                }
            }
        }
    }
}
