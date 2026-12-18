package com.motorola.buds.core.metrics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.dao.GeminiMetricsDao;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import com.motorola.buds.core.prefs.MetricsPreferences;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsManager$recordGeminiAction$1", f = "MetricsManager.kt", l = {244, 588, 252, 268}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class MetricsManager$recordGeminiAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Mutex j;
    public MetricsManager k;
    public String l;
    public String m;
    public GeminiMetricsDao n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public final /* synthetic */ MetricsManager s;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsManager$recordGeminiAction$1(MetricsManager metricsManager, String str, String str2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.s = metricsManager;
        this.t = str;
        this.u = str2;
        this.v = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsManager$recordGeminiAction$1(this.s, this.t, this.u, this.v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsManager$recordGeminiAction$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0254  */
    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[PHI: r5 r7 r8 r9 r10 r12 r13 r14 r15
  0x0050: PHI (r5v12 int) = (r5v11 int), (r5v17 int) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r7v8 java.lang.Object) = (r7v7 java.lang.Object), (r7v16 java.lang.Object) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r8v5 boolean) = (r8v4 boolean), (r8v9 boolean) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r9v1 int) = (r9v0 int), (r9v2 int) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r10v4 com.motorola.buds.core.database.dao.GeminiMetricsDao) = 
  (r10v3 com.motorola.buds.core.database.dao.GeminiMetricsDao)
  (r10v5 com.motorola.buds.core.database.dao.GeminiMetricsDao)
 binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r12v5 java.lang.String) = (r12v4 java.lang.String), (r12v7 java.lang.String) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r13v4 java.lang.String) = (r13v3 java.lang.String), (r13v9 java.lang.String) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r14v7 com.motorola.buds.core.metrics.MetricsManager) = (r14v6 com.motorola.buds.core.metrics.MetricsManager), (r14v9 com.motorola.buds.core.metrics.MetricsManager) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r15v7 kotlinx.coroutines.sync.Mutex) = (r15v6 kotlinx.coroutines.sync.Mutex), (r15v9 kotlinx.coroutines.sync.Mutex) binds: [B:49:0x0100, B:19:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:53:0x0108 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0132  */
    /* JADX WARN: Code duplicated, block: B:57:0x013b  */
    /* JADX WARN: Code duplicated, block: B:58:0x013d A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0149 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0154 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x015f A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x016b A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0176 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0181 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0189  */
    /* JADX WARN: Code duplicated, block: B:73:0x018b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x018d A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0198 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x01a3 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b9 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:85:0x01cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01d9 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e3 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x01f8 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0202 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x020a A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x0225 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0227 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0231 A[Catch: all -> 0x0054, Exception -> 0x0058, TryCatch #5 {Exception -> 0x0058, all -> 0x0054, blocks: (B:18:0x0047, B:51:0x0104, B:53:0x0108, B:55:0x0134, B:56:0x0138, B:96:0x020a, B:58:0x013d, B:62:0x0149, B:100:0x023a, B:63:0x0154, B:64:0x015f, B:68:0x016b, B:69:0x0176, B:70:0x0181, B:74:0x018d, B:75:0x0198, B:76:0x01a3, B:80:0x01ae, B:81:0x01b9, B:82:0x01c4, B:86:0x01cf, B:87:0x01d9, B:88:0x01e3, B:92:0x01ee, B:93:0x01f8, B:94:0x0202, B:98:0x0227, B:99:0x0231, B:48:0x00e2), top: B:119:0x0012 }] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x020a, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0059: MOVE (r6 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]) (LINE:90), block:B:24:0x0059 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x0055: MOVE (r7 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:86), block:B:22:0x0055 */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x005a: MOVE (r7 I:??[OBJECT, ARRAY]) = (r15 I:??[OBJECT, ARRAY]) (LINE:91), block:B:24:0x0059 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        Mutex mutex2;
        MetricsManager metricsManager;
        MetricsManager metricsManager2;
        Mutex mutex3;
        Mutex mutex4;
        Object objO;
        Mutex mutex5;
        String str;
        String str2;
        boolean z;
        MetricsManager metricsManager3;
        int i;
        GeminiMetricsDao geminiMetricsDaoA;
        Object metrics;
        String str3;
        GeminiMetricsEntity geminiMetricsEntity;
        boolean z2;
        String str4;
        String str5;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = this.r;
        int i3 = 0;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                MetricsPreferences metricsPreferences = this.s.b;
                this.r = 1;
                objO = FlowKt.o(metricsPreferences.b, this);
                if (objO != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    i = this.p;
                    z = this.o;
                    str2 = this.m;
                    str = this.l;
                    metricsManager3 = this.k;
                    mutex4 = this.j;
                    ResultKt.b(obj);
                    geminiMetricsDaoA = metricsManager3.a.g.A();
                    this.j = mutex4;
                    this.k = metricsManager3;
                    this.l = str;
                    this.m = str2;
                    this.n = geminiMetricsDaoA;
                    this.o = z;
                    this.p = i;
                    this.q = 0;
                    this.r = 3;
                    metrics = geminiMetricsDaoA.getMetrics(str, this);
                    if (metrics == coroutineSingletons) {
                        str3 = str;
                        geminiMetricsEntity = (GeminiMetricsEntity) metrics;
                        if (geminiMetricsEntity == null) {
                            geminiMetricsEntity = new GeminiMetricsEntity(str3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, null);
                        }
                        switch (str2.hashCode()) {
                            case -1351533503:
                                if (!str2.equals("cs_rec")) {
                                    if (z) {
                                        geminiMetricsEntity.setCrSuccessCnt(geminiMetricsEntity.getCrSuccessCnt() + 1);
                                    } else {
                                        geminiMetricsEntity.setCrFailCnt(geminiMetricsEntity.getCrFailCnt() + 1);
                                    }
                                    this.j = mutex4;
                                    this.k = metricsManager3;
                                    this.l = str3;
                                    this.m = str2;
                                    this.n = null;
                                    this.o = z;
                                    this.p = i;
                                    this.q = i3;
                                    this.r = 4;
                                    if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                        z2 = z;
                                        str4 = str2;
                                        str5 = str3;
                                        metricsManager2 = metricsManager3;
                                        mutex2 = mutex4;
                                        metricsManager2.getClass();
                                        BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                        mutex4 = mutex2;
                                    }
                                } else {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                }
                                mutex4.d(null);
                                return Unit.a;
                            case -1184388804:
                                if (!str2.equals("in_ear")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setIeSuccessCnt(geminiMetricsEntity.getIeSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setIeFailCnt(geminiMetricsEntity.getIeFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            case -1066829358:
                                if (!str2.equals("eq_preset")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setEqSuccessCnt(geminiMetricsEntity.getEqSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setEqFailCnt(geminiMetricsEntity.getEqFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            case 3062566:
                                if (!str2.equals("crtk")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setCtSuccessCnt(geminiMetricsEntity.getCtSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setCtFailCnt(geminiMetricsEntity.getCtFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            case 1371911280:
                                if (!str2.equals("noise_ctrl")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setNcSuccessCnt(geminiMetricsEntity.getNcSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setNcFailCnt(geminiMetricsEntity.getNcFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            case 1526998327:
                                if (!str2.equals("vol_boost")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setVbSuccessCnt(geminiMetricsEntity.getVbSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setVbFailCnt(geminiMetricsEntity.getVbFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            case 1998558990:
                                if (!str2.equals("dual_cn")) {
                                    metricsManager3.getClass();
                                    Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                if (z) {
                                    geminiMetricsEntity.setDcSuccessCnt(geminiMetricsEntity.getDcSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setDcFailCnt(geminiMetricsEntity.getDcFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                    mutex4.d(null);
                                    return Unit.a;
                                }
                                break;
                            default:
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                        }
                    }
                    return coroutineSingletons;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        j.m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z2 = this.o;
                    str4 = this.m;
                    str5 = this.l;
                    metricsManager2 = this.k;
                    mutex2 = this.j;
                    try {
                        try {
                            ResultKt.b(obj);
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                        } catch (Exception e) {
                            e = e;
                            metricsManager2.getClass();
                            Log.e("MetricsManager", "recordGeminiAction error: " + e.getMessage(), null);
                        }
                        mutex4 = mutex2;
                        mutex4.d(null);
                        return Unit.a;
                    } catch (Throwable th) {
                        th = th;
                        mutex2.d(null);
                        throw th;
                    }
                }
                i3 = this.q;
                i = this.p;
                boolean z3 = this.o;
                GeminiMetricsDao geminiMetricsDao = this.n;
                str2 = this.m;
                str = this.l;
                metricsManager3 = this.k;
                mutex4 = this.j;
                ResultKt.b(obj);
                geminiMetricsDaoA = geminiMetricsDao;
                z = z3;
                metrics = obj;
                str3 = str;
                geminiMetricsEntity = (GeminiMetricsEntity) metrics;
                if (geminiMetricsEntity == null) {
                    geminiMetricsEntity = new GeminiMetricsEntity(str3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, null);
                }
                switch (str2.hashCode()) {
                    case -1351533503:
                        if (!str2.equals("cs_rec")) {
                            if (z) {
                                geminiMetricsEntity.setCrSuccessCnt(geminiMetricsEntity.getCrSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setCrFailCnt(geminiMetricsEntity.getCrFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                            }
                            return coroutineSingletons;
                        }
                        metricsManager3.getClass();
                        Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                        mutex4.d(null);
                        return Unit.a;
                    case -1184388804:
                        if (!str2.equals("in_ear")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setIeSuccessCnt(geminiMetricsEntity.getIeSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setIeFailCnt(geminiMetricsEntity.getIeFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    case -1066829358:
                        if (!str2.equals("eq_preset")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setEqSuccessCnt(geminiMetricsEntity.getEqSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setEqFailCnt(geminiMetricsEntity.getEqFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    case 3062566:
                        if (!str2.equals("crtk")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setCtSuccessCnt(geminiMetricsEntity.getCtSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setCtFailCnt(geminiMetricsEntity.getCtFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    case 1371911280:
                        if (!str2.equals("noise_ctrl")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setNcSuccessCnt(geminiMetricsEntity.getNcSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setNcFailCnt(geminiMetricsEntity.getNcFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    case 1526998327:
                        if (!str2.equals("vol_boost")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setVbSuccessCnt(geminiMetricsEntity.getVbSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setVbFailCnt(geminiMetricsEntity.getVbFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    case 1998558990:
                        if (!str2.equals("dual_cn")) {
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                        }
                        if (z) {
                            geminiMetricsEntity.setDcSuccessCnt(geminiMetricsEntity.getDcSuccessCnt() + 1);
                        } else {
                            geminiMetricsEntity.setDcFailCnt(geminiMetricsEntity.getDcFailCnt() + 1);
                        }
                        this.j = mutex4;
                        this.k = metricsManager3;
                        this.l = str3;
                        this.m = str2;
                        this.n = null;
                        this.o = z;
                        this.p = i;
                        this.q = i3;
                        this.r = 4;
                        if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                            z2 = z;
                            str4 = str2;
                            str5 = str3;
                            metricsManager2 = metricsManager3;
                            mutex2 = mutex4;
                            metricsManager2.getClass();
                            BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                            mutex4 = mutex2;
                            mutex4.d(null);
                            return Unit.a;
                        }
                        return coroutineSingletons;
                    default:
                        metricsManager3.getClass();
                        Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                        mutex4.d(null);
                        return Unit.a;
                }
            }
            ResultKt.b(obj);
            objO = obj;
            boolean zBooleanValue = ((Boolean) objO).booleanValue();
            MetricsManager metricsManager4 = this.s;
            if (!zBooleanValue) {
                metricsManager4.getClass();
                BudsLogger.a("MetricsManager", "recordGeminiAction skipped: User consent disabled.");
                return Unit.a;
            }
            String str6 = this.t;
            synchronized (metricsManager4.m) {
                try {
                    LinkedHashMap linkedHashMap = metricsManager4.n;
                    Object mutexImpl = linkedHashMap.get(str6);
                    if (mutexImpl == null) {
                        mutexImpl = new MutexImpl();
                        linkedHashMap.put(str6, mutexImpl);
                    }
                    mutex5 = (Mutex) mutexImpl;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            MetricsManager metricsManager5 = this.s;
            String str7 = this.t;
            String str8 = this.u;
            boolean z4 = this.v;
            this.j = mutex5;
            this.k = metricsManager5;
            this.l = str7;
            this.m = str8;
            this.o = z4;
            this.p = 0;
            this.r = 2;
            if (mutex5.a(this) != coroutineSingletons) {
                str = str7;
                str2 = str8;
                z = z4;
                mutex4 = mutex5;
                metricsManager3 = metricsManager5;
                i = 0;
                geminiMetricsDaoA = metricsManager3.a.g.A();
                this.j = mutex4;
                this.k = metricsManager3;
                this.l = str;
                this.m = str2;
                this.n = geminiMetricsDaoA;
                this.o = z;
                this.p = i;
                this.q = 0;
                this.r = 3;
                metrics = geminiMetricsDaoA.getMetrics(str, this);
                if (metrics == coroutineSingletons) {
                    str3 = str;
                    geminiMetricsEntity = (GeminiMetricsEntity) metrics;
                    if (geminiMetricsEntity == null) {
                        geminiMetricsEntity = new GeminiMetricsEntity(str3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32766, null);
                    }
                    switch (str2.hashCode()) {
                        case -1351533503:
                            if (!str2.equals("cs_rec")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            } else {
                                if (z) {
                                    geminiMetricsEntity.setCrSuccessCnt(geminiMetricsEntity.getCrSuccessCnt() + 1);
                                } else {
                                    geminiMetricsEntity.setCrFailCnt(geminiMetricsEntity.getCrFailCnt() + 1);
                                }
                                this.j = mutex4;
                                this.k = metricsManager3;
                                this.l = str3;
                                this.m = str2;
                                this.n = null;
                                this.o = z;
                                this.p = i;
                                this.q = i3;
                                this.r = 4;
                                if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                    z2 = z;
                                    str4 = str2;
                                    str5 = str3;
                                    metricsManager2 = metricsManager3;
                                    mutex2 = mutex4;
                                    metricsManager2.getClass();
                                    BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                    mutex4 = mutex2;
                                }
                            }
                            mutex4.d(null);
                            return Unit.a;
                        case -1184388804:
                            if (!str2.equals("in_ear")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setIeSuccessCnt(geminiMetricsEntity.getIeSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setIeFailCnt(geminiMetricsEntity.getIeFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        case -1066829358:
                            if (!str2.equals("eq_preset")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setEqSuccessCnt(geminiMetricsEntity.getEqSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setEqFailCnt(geminiMetricsEntity.getEqFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        case 3062566:
                            if (!str2.equals("crtk")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setCtSuccessCnt(geminiMetricsEntity.getCtSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setCtFailCnt(geminiMetricsEntity.getCtFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        case 1371911280:
                            if (!str2.equals("noise_ctrl")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setNcSuccessCnt(geminiMetricsEntity.getNcSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setNcFailCnt(geminiMetricsEntity.getNcFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        case 1526998327:
                            if (!str2.equals("vol_boost")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setVbSuccessCnt(geminiMetricsEntity.getVbSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setVbFailCnt(geminiMetricsEntity.getVbFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        case 1998558990:
                            if (!str2.equals("dual_cn")) {
                                metricsManager3.getClass();
                                Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                                mutex4.d(null);
                                return Unit.a;
                            }
                            if (z) {
                                geminiMetricsEntity.setDcSuccessCnt(geminiMetricsEntity.getDcSuccessCnt() + 1);
                            } else {
                                geminiMetricsEntity.setDcFailCnt(geminiMetricsEntity.getDcFailCnt() + 1);
                            }
                            this.j = mutex4;
                            this.k = metricsManager3;
                            this.l = str3;
                            this.m = str2;
                            this.n = null;
                            this.o = z;
                            this.p = i;
                            this.q = i3;
                            this.r = 4;
                            if (geminiMetricsDaoA.insertOrUpdate(geminiMetricsEntity, this) != coroutineSingletons) {
                                z2 = z;
                                str4 = str2;
                                str5 = str3;
                                metricsManager2 = metricsManager3;
                                mutex2 = mutex4;
                                metricsManager2.getClass();
                                BudsLogger.a("MetricsManager", "recordGeminiAction: updated " + str4 + " (isSuccess=" + z2 + ") for " + str5);
                                mutex4 = mutex2;
                                mutex4.d(null);
                                return Unit.a;
                            }
                            break;
                        default:
                            metricsManager3.getClass();
                            Log.w("MetricsManager", "recordGeminiAction: unmapped setting '" + str2 + "'");
                            mutex4.d(null);
                            return Unit.a;
                    }
                }
            }
            return coroutineSingletons;
        } catch (Exception e2) {
            e = e2;
            metricsManager2 = metricsManager;
            mutex2 = mutex3;
        } catch (Throwable th3) {
            th = th3;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }
}
