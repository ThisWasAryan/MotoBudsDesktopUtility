package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.startup.AppInitializer;
import androidx.startup.Initializer;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Landroidx/startup/Initializer;", "Landroidx/lifecycle/LifecycleOwner;", "<init>", "()V", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class ProcessLifecycleInitializer implements Initializer<LifecycleOwner> {
    @Override // androidx.startup.Initializer
    public final List a() {
        return EmptyList.f;
    }

    @Override // androidx.startup.Initializer
    public final Object b(Context context) {
        context.getClass();
        AppInitializer appInitializerC = AppInitializer.c(context);
        appInitializerC.getClass();
        if (!appInitializerC.b.contains(ProcessLifecycleInitializer.class)) {
            j.m("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!LifecycleDispatcher.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new LifecycleDispatcher.DispatcherActivityCallback());
        }
        final ProcessLifecycleOwner processLifecycleOwner = ProcessLifecycleOwner.m;
        processLifecycleOwner.getClass();
        processLifecycleOwner.j = new Handler();
        processLifecycleOwner.k.f(Lifecycle.Event.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new EmptyActivityLifecycleCallbacks() { // from class: androidx.lifecycle.ProcessLifecycleOwner$attach$1
            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                activity.getClass();
            }

            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                activity.getClass();
                ProcessLifecycleOwner processLifecycleOwner2 = processLifecycleOwner;
                int i = processLifecycleOwner2.g - 1;
                processLifecycleOwner2.g = i;
                if (i == 0) {
                    Handler handler = processLifecycleOwner2.j;
                    handler.getClass();
                    handler.postDelayed(processLifecycleOwner2.l, 700L);
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            @RequiresApi
            public void onActivityPreCreated(Activity activity, Bundle savedInstanceState) {
                activity.getClass();
                final ProcessLifecycleOwner processLifecycleOwner2 = processLifecycleOwner;
                activity.registerActivityLifecycleCallbacks(new EmptyActivityLifecycleCallbacks() { // from class: androidx.lifecycle.ProcessLifecycleOwner$attach$1$onActivityPreCreated$1
                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPostResumed(Activity activity2) {
                        activity2.getClass();
                        ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                        int i = processLifecycleOwner3.g + 1;
                        processLifecycleOwner3.g = i;
                        if (i == 1) {
                            if (processLifecycleOwner3.h) {
                                processLifecycleOwner3.k.f(Lifecycle.Event.ON_RESUME);
                                processLifecycleOwner3.h = false;
                            } else {
                                Handler handler = processLifecycleOwner3.j;
                                handler.getClass();
                                handler.removeCallbacks(processLifecycleOwner3.l);
                            }
                        }
                    }

                    @Override // android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityPostStarted(Activity activity2) {
                        activity2.getClass();
                        ProcessLifecycleOwner processLifecycleOwner3 = processLifecycleOwner2;
                        int i = processLifecycleOwner3.f + 1;
                        processLifecycleOwner3.f = i;
                        if (i == 1 && processLifecycleOwner3.i) {
                            processLifecycleOwner3.k.f(Lifecycle.Event.ON_START);
                            processLifecycleOwner3.i = false;
                        }
                    }
                });
            }

            @Override // androidx.lifecycle.EmptyActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStopped(Activity activity) {
                activity.getClass();
                ProcessLifecycleOwner processLifecycleOwner2 = processLifecycleOwner;
                int i = processLifecycleOwner2.f - 1;
                processLifecycleOwner2.f = i;
                if (i == 0 && processLifecycleOwner2.h) {
                    processLifecycleOwner2.k.f(Lifecycle.Event.ON_STOP);
                    processLifecycleOwner2.i = true;
                }
            }
        });
        return processLifecycleOwner;
    }
}
