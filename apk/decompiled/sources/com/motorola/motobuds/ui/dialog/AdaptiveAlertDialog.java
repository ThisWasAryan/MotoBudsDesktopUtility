package com.motorola.motobuds.ui.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.ui.activity.TransparentActivity;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/ui/dialog/AdaptiveAlertDialog;", "", "Builder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AdaptiveAlertDialog {
    public final String a;
    public final String b;
    public final boolean c;
    public final Integer d;
    public Function1 e;
    public final String f;
    public final String g;
    public final boolean h;
    public final boolean i;
    public Function0 j;
    public Function0 k;
    public Function0 l;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/dialog/AdaptiveAlertDialog$Builder;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Builder {
        public final Context a;
        public String b;
        public String c;
        public boolean d;
        public Integer e;
        public Function1 f;
        public String g;
        public String h;
        public boolean i;
        public boolean j;
        public Function0 k;
        public Function0 l;
        public Function0 m;

        public Builder(Context context) {
            context.getClass();
            this.a = context;
            this.i = true;
            this.j = true;
        }

        public final AdaptiveAlertDialog a() {
            AdaptiveAlertDialog adaptiveAlertDialog = new AdaptiveAlertDialog(this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
            Context context = this.a;
            context.getClass();
            AdaptiveDialogManager.a = new WeakReference(adaptiveAlertDialog);
            Intent intent = new Intent(context, (Class<?>) TransparentActivity.class);
            if (!(context instanceof Activity)) {
                intent.addFlags(268435456);
            }
            context.startActivity(intent);
            return adaptiveAlertDialog;
        }
    }

    public AdaptiveAlertDialog(String str, String str2, boolean z, Integer num, Function1 function1, String str3, String str4, boolean z2, boolean z3, Function0 function0, Function0 function2, Function0 function3) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = num;
        this.e = function1;
        this.f = str3;
        this.g = str4;
        this.h = z2;
        this.i = z3;
        this.j = function0;
        this.k = function2;
        this.l = function3;
    }

    public final void a() {
        this.e = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }

    public final void b() {
        Activity activity;
        Function0 function0 = this.l;
        this.l = null;
        a();
        WeakReference weakReference = AdaptiveDialogManager.b;
        if (weakReference != null && (activity = (Activity) weakReference.get()) != null) {
            activity.finish();
        }
        AdaptiveDialogManager.b = null;
        AdaptiveDialogManager.a = null;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
