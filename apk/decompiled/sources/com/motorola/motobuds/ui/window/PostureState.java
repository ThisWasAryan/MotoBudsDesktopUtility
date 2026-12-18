package com.motorola.motobuds.ui.window;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.common.WindowStateManager;
import defpackage.e3;
import defpackage.l;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/window/PostureState;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class PostureState {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/window/PostureState$Companion;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
        /* JADX WARN: Code duplicated, block: B:66:0x00a5  */
        public static PostureState a(Context context, WindowStateManager.WindowState windowState) {
            boolean z;
            boolean z2;
            Set set = Utils.a;
            boolean zA = false;
            boolean z3 = Utils.v(context) || (Utils.m(context) && !DisplayUtil.a(context));
            boolean zA2 = DisplayUtil.a(context);
            boolean zO = Utils.o(context);
            boolean z4 = Utils.m(context) || z3 || zA2 || zO;
            Activity activity = null;
            Activity activity2 = context instanceof Activity ? (Activity) context : null;
            if (activity2 == null) {
                Context baseContext = context;
                while (baseContext instanceof ContextWrapper) {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                    baseContext.getClass();
                }
                activity2 = activity;
            }
            boolean z5 = (activity2 != null && activity2.isInMultiWindowMode()) || (windowState != null && windowState.b);
            boolean z6 = (zO || z5 || (context.getResources().getConfiguration().orientation != 2 && ((windowState == null || !windowState.m) && (windowState == null || windowState.f <= windowState.g)))) ? false : true;
            if (windowState == null || !windowState.o) {
                if (zA2) {
                    Set set2 = Utils.a;
                    if (DisplayUtil.b(context)) {
                        z = true;
                    }
                }
                z = false;
            } else {
                z = true;
            }
            if (zO || (z3 && z5)) {
                z2 = true;
            } else {
                if (z4 && !z6) {
                    if (zA2) {
                        Set set3 = Utils.a;
                        if (!DisplayUtil.b(context)) {
                            z2 = true;
                        }
                    } else if (windowState == null || !windowState.i) {
                        MutableStateFlow mutableStateFlow = ParkerPostureRepository.a;
                        if (ParkerPostureRepository.a() != null) {
                            zA = Intrinsics.a(ParkerPostureRepository.a(), Boolean.TRUE);
                        } else if (z3 && !z6 && context.getResources().getConfiguration().screenHeightDp <= 600) {
                            z2 = true;
                        }
                    } else if (!z) {
                        z2 = true;
                    }
                }
                z2 = zA;
            }
            return new PostureState(z3, z2, z6, z, zA2, zO, z5);
        }
    }

    public PostureState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
    }

    public static PostureState a(PostureState postureState, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5 = postureState.a;
        if ((i & 2) != 0) {
            z = postureState.b;
        }
        boolean z6 = z;
        if ((i & 4) != 0) {
            z2 = postureState.c;
        }
        boolean z7 = z2;
        if ((i & 8) != 0) {
            z3 = postureState.d;
        }
        boolean z8 = z3;
        boolean z9 = postureState.e;
        boolean z10 = postureState.f;
        if ((i & 64) != 0) {
            z4 = postureState.g;
        }
        postureState.getClass();
        return new PostureState(z5, z6, z7, z8, z9, z10, z4);
    }

    public final boolean b() {
        return (this.b || this.g) ? false : true;
    }

    public final boolean c() {
        return d() || e();
    }

    public final boolean d() {
        if (this.a) {
            return this.b || this.g;
        }
        return false;
    }

    public final boolean e() {
        return this.a && this.c && !this.b && !this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PostureState)) {
            return false;
        }
        PostureState postureState = (PostureState) obj;
        return this.a == postureState.a && this.b == postureState.b && this.c == postureState.c && this.d == postureState.d && this.e == postureState.e && this.f == postureState.f && this.g == postureState.g;
    }

    public final boolean f() {
        return (!this.a || this.c || this.b || this.g) ? false : true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + l.c(l.c(l.c(l.c(l.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PostureState(isParker=");
        sb.append(this.a);
        sb.append(", isFolded=");
        sb.append(this.b);
        sb.append(", isLandscape=");
        e3.C(sb, this.c, ", isLargeScreenAndOpen=", this.d, ", isBigScreenFoldable=");
        e3.C(sb, this.e, ", isGenericFlip=", this.f, ", isSplitBetweenApps=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ PostureState() {
        this(false, false, false, false, false, false, false);
    }
}
