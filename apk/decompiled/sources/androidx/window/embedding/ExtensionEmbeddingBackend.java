package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.collection.ArraySet;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.core.BuildConfig;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.PredicateAdapter;
import androidx.window.core.VerificationMode;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import defpackage.e1;
import defpackage.rc;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006¨\u0006\u0007"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend;", "Landroidx/window/embedding/EmbeddingBackend;", "Api31Impl", "Companion", "EmbeddingCallbackImpl", "RuleTracker", "SplitListenerWrapper", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ExtensionEmbeddingBackend implements EmbeddingBackend {
    public static volatile ExtensionEmbeddingBackend h;
    public static final ReentrantLock i = new ReentrantLock();
    public final Context b;
    public final EmbeddingInterfaceCompat c;
    public final CopyOnWriteArrayList d;
    public final EmbeddingCallbackImpl e;
    public final RuleTracker f;
    public final Lazy g;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$Api31Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Api31Impl {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$Companion;", "", "", "TAG", "Ljava/lang/String;", "Landroidx/window/embedding/ExtensionEmbeddingBackend;", "globalInstance", "Landroidx/window/embedding/ExtensionEmbeddingBackend;", "Ljava/util/concurrent/locks/ReentrantLock;", "globalLock", "Ljava/util/concurrent/locks/ReentrantLock;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static EmbeddingCompat a(Context context) {
            ClassLoader classLoader;
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
            int i = WindowSdkExtensions.Companion.a().a;
            EmbeddingCompat embeddingCompat = null;
            if (i >= 1) {
                try {
                    if (EmbeddingCompat.Companion.c() && (classLoader = EmbeddingBackend.class.getClassLoader()) != null) {
                        ActivityEmbeddingComponent activityEmbeddingComponentA = EmbeddingCompat.Companion.a();
                        EmbeddingAdapter embeddingAdapter = new EmbeddingAdapter(new PredicateAdapter(classLoader));
                        embeddingCompat = new EmbeddingCompat(activityEmbeddingComponentA, embeddingAdapter, new ConsumerAdapter(classLoader), context, i >= 8 ? new OverlayControllerImpl(activityEmbeddingComponentA, embeddingAdapter) : null, i >= 6 ? new ActivityWindowInfoCallbackController(activityEmbeddingComponentA) : null);
                    }
                } catch (Throwable th) {
                    Log.d("EmbeddingBackend", "Failed to load embedding extension: " + th);
                }
            }
            if (embeddingCompat == null) {
                Log.d("EmbeddingBackend", "No supported embedding extension found");
            }
            return embeddingCompat;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$EmbeddingCallbackImpl;", "Landroidx/window/embedding/EmbeddingInterfaceCompat$EmbeddingCallbackInterface;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class EmbeddingCallbackImpl implements EmbeddingInterfaceCompat.EmbeddingCallbackInterface {
        public List a = EmptyList.f;

        public EmbeddingCallbackImpl() {
        }

        public final void a(ArrayList arrayList) {
            this.a = arrayList;
            Iterator it = ExtensionEmbeddingBackend.this.d.iterator();
            while (it.hasNext()) {
                ((SplitListenerWrapper) it.next()).a(arrayList);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$RuleTracker;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class RuleTracker {
        public final ArraySet a = new ArraySet(0);
        public final HashMap b = new HashMap();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class SplitListenerWrapper {
        public final Activity a;
        public final rc b;
        public ArrayList c;

        public SplitListenerWrapper(Activity activity, e1 e1Var, rc rcVar) {
            this.a = activity;
            this.b = rcVar;
        }

        public final void a(List list) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                SplitInfo splitInfo = (SplitInfo) obj;
                splitInfo.getClass();
                ActivityStack activityStack = splitInfo.a;
                activityStack.getClass();
                List list2 = activityStack.a;
                Activity activity = this.a;
                if (!list2.contains(activity)) {
                    ActivityStack activityStack2 = splitInfo.b;
                    activityStack2.getClass();
                    if (activityStack2.a.contains(activity)) {
                    }
                }
                arrayList.add(obj);
            }
            if (arrayList.equals(this.c)) {
                return;
            }
            this.c = arrayList;
            this.b.accept(arrayList);
        }
    }

    public ExtensionEmbeddingBackend(Context context, EmbeddingCompat embeddingCompat) throws IllegalAccessException, InvocationTargetException {
        this.b = context;
        this.c = embeddingCompat;
        EmbeddingCallbackImpl embeddingCallbackImpl = new EmbeddingCallbackImpl();
        this.e = embeddingCallbackImpl;
        this.d = new CopyOnWriteArrayList();
        if (embeddingCompat != null) {
            embeddingCompat.d(embeddingCallbackImpl);
        }
        this.f = new RuleTracker();
        this.g = LazyKt.b(new Function0<SplitController.SplitSupportStatus>() { // from class: androidx.window.embedding.ExtensionEmbeddingBackend$splitSupportStatus$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                ExtensionEmbeddingBackend extensionEmbeddingBackend = this.g;
                if (extensionEmbeddingBackend.c != null) {
                    Context context2 = extensionEmbeddingBackend.b;
                    SplitController.SplitSupportStatus splitSupportStatus = SplitController.SplitSupportStatus.d;
                    try {
                        PackageManager.Property property = context2.getPackageManager().getProperty("android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED", context2.getPackageName());
                        property.getClass();
                        if (!property.isBoolean()) {
                            if (BuildConfig.a == VerificationMode.g) {
                                Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must have a boolean value");
                                return splitSupportStatus;
                            }
                            return splitSupportStatus;
                        }
                        if (property.getBoolean()) {
                            return SplitController.SplitSupportStatus.b;
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        if (BuildConfig.a == VerificationMode.g) {
                            Log.w("EmbeddingBackend", "android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED must be set and enabled in AndroidManifest.xml to use splits APIs.");
                        }
                    } catch (Exception e) {
                        if (BuildConfig.a == VerificationMode.g) {
                            Log.e("EmbeddingBackend", "PackageManager.getProperty is not supported", e);
                        }
                    }
                }
                return SplitController.SplitSupportStatus.c;
            }
        });
    }

    public final void a(EmbeddingRule embeddingRule) {
        RuleTracker ruleTracker = this.f;
        ReentrantLock reentrantLock = i;
        reentrantLock.lock();
        try {
            ruleTracker.getClass();
            ArraySet arraySet = ruleTracker.a;
            if (!arraySet.contains(embeddingRule)) {
                HashMap map = ruleTracker.b;
                if (!arraySet.contains(embeddingRule)) {
                    String strA = embeddingRule.a();
                    if (strA == null) {
                        arraySet.add(embeddingRule);
                    } else if (map.containsKey(strA)) {
                        TypeIntrinsics.a(arraySet).remove((EmbeddingRule) map.get(strA));
                        map.put(strA, embeddingRule);
                        arraySet.add(embeddingRule);
                    } else {
                        map.put(strA, embeddingRule);
                        arraySet.add(embeddingRule);
                    }
                }
                EmbeddingInterfaceCompat embeddingInterfaceCompat = this.c;
                if (embeddingInterfaceCompat != null) {
                    reentrantLock.lock();
                    try {
                        Set setO0 = CollectionsKt.o0(arraySet);
                        reentrantLock.unlock();
                        embeddingInterfaceCompat.a(setO0);
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean b(Activity activity) {
        activity.getClass();
        EmbeddingInterfaceCompat embeddingInterfaceCompat = this.c;
        if (embeddingInterfaceCompat != null) {
            return embeddingInterfaceCompat.b(activity);
        }
        return false;
    }
}
