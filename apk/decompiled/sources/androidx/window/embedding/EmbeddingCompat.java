package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensions$Companion$getInstance$1;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.core.BuildConfig;
import androidx.window.core.ConsumerAdapter;
import androidx.window.core.VerificationMode;
import androidx.window.embedding.EmbeddingCompat;
import androidx.window.embedding.ExtensionEmbeddingBackend;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.WindowExtensionsProvider;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.reflection.Consumer2;
import defpackage.e1;
import defpackage.s5;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/window/embedding/EmbeddingCompat;", "Landroidx/window/embedding/EmbeddingInterfaceCompat;", "Companion", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EmbeddingCompat implements EmbeddingInterfaceCompat {
    public final ActivityEmbeddingComponent a;
    public final EmbeddingAdapter b;
    public final ConsumerAdapter c;
    public final Context d;
    public final WindowSdkExtensions$Companion$getInstance$1 e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/window/embedding/EmbeddingCompat$Companion;", "", "", "DEBUG", "Z", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static ActivityEmbeddingComponent a() {
            if (!c()) {
                return b();
            }
            ClassLoader classLoader = EmbeddingCompat.class.getClassLoader();
            if (classLoader != null) {
                ConsumerAdapter consumerAdapter = new ConsumerAdapter(classLoader);
                WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                windowExtensions.getClass();
                ActivityEmbeddingComponent activityEmbeddingComponentB = new SafeActivityEmbeddingComponentProvider(classLoader, consumerAdapter, windowExtensions).b();
                if (activityEmbeddingComponentB != null) {
                    return activityEmbeddingComponentB;
                }
            }
            return b();
        }

        public static ActivityEmbeddingComponent b() {
            Object objNewProxyInstance = Proxy.newProxyInstance(EmbeddingCompat.class.getClassLoader(), new Class[]{ActivityEmbeddingComponent.class}, new s5());
            objNewProxyInstance.getClass();
            return (ActivityEmbeddingComponent) objNewProxyInstance;
        }

        public static boolean c() {
            try {
                ClassLoader classLoader = EmbeddingCompat.class.getClassLoader();
                if (classLoader == null) {
                    return false;
                }
                ConsumerAdapter consumerAdapter = new ConsumerAdapter(classLoader);
                WindowExtensions windowExtensions = WindowExtensionsProvider.getWindowExtensions();
                windowExtensions.getClass();
                return new SafeActivityEmbeddingComponentProvider(classLoader, consumerAdapter, windowExtensions).b() != null;
            } catch (NoClassDefFoundError unused) {
                Log.d("EmbeddingCompat", "Embedding extension version not found");
                return false;
            } catch (UnsupportedOperationException unused2) {
                Log.d("EmbeddingCompat", "Stub Extension");
                return false;
            }
        }
    }

    public EmbeddingCompat(ActivityEmbeddingComponent activityEmbeddingComponent, EmbeddingAdapter embeddingAdapter, ConsumerAdapter consumerAdapter, Context context, OverlayControllerImpl overlayControllerImpl, ActivityWindowInfoCallbackController activityWindowInfoCallbackController) {
        this.a = activityEmbeddingComponent;
        this.b = embeddingAdapter;
        this.c = consumerAdapter;
        this.d = context;
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        this.e = WindowSdkExtensions.Companion.a();
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    public final void a(Set set) {
        Context context;
        Iterator it = set.iterator();
        do {
            boolean zHasNext = it.hasNext();
            context = this.d;
            if (zHasNext) {
            }
            this.a.setEmbeddingRules(this.b.d(context, set));
        } while (!(((EmbeddingRule) it.next()) instanceof SplitRule));
        EmbeddingBackend.a.getClass();
        if (!Intrinsics.a((SplitController.SplitSupportStatus) EmbeddingBackend.Companion.a(context).g.getValue(), SplitController.SplitSupportStatus.b)) {
            if (BuildConfig.a == VerificationMode.g) {
                Log.w("EmbeddingCompat", "Cannot set SplitRule because ActivityEmbedding Split is not supported or PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED is not set.");
                return;
            }
            return;
        }
        this.a.setEmbeddingRules(this.b.d(context, set));
    }

    @Override // androidx.window.embedding.EmbeddingInterfaceCompat
    public final boolean b(Activity activity) {
        activity.getClass();
        return this.a.isActivityEmbedded(activity);
    }

    public final void c(final ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl) {
        this.a.setSplitInfoCallback(new Consumer2() { // from class: r5
            @Override // androidx.window.reflection.Consumer2
            public final void accept(Object obj) {
                ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl2 = embeddingCallbackImpl;
                EmbeddingCompat embeddingCompat = this;
                List list = (List) obj;
                list.getClass();
                embeddingCallbackImpl2.a(embeddingCompat.b.c(list));
            }
        });
    }

    public final void d(final ExtensionEmbeddingBackend.EmbeddingCallbackImpl embeddingCallbackImpl) throws IllegalAccessException, InvocationTargetException {
        int i = this.e.a;
        if (i == 1) {
            ActivityEmbeddingComponent activityEmbeddingComponent = this.a;
            ClassReference classReferenceA = Reflection.a(List.class);
            Function1<List<?>, Unit> function1 = new Function1<List<?>, Unit>() { // from class: androidx.window.embedding.EmbeddingCompat$setEmbeddingCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void b(List list) {
                    list.getClass();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (obj instanceof androidx.window.extensions.embedding.SplitInfo) {
                            arrayList.add(obj);
                        }
                    }
                    embeddingCallbackImpl.a(this.b.c(arrayList));
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Object i(Object obj) {
                    b((List) obj);
                    return Unit.a;
                }
            };
            Class<?> cls = activityEmbeddingComponent.getClass();
            ConsumerAdapter consumerAdapter = this.c;
            cls.getMethod("setSplitInfoCallback", consumerAdapter.c()).invoke(activityEmbeddingComponent, consumerAdapter.a(classReferenceA, function1));
            return;
        }
        if (2 <= i && i < 5) {
            c(embeddingCallbackImpl);
        } else {
            if (5 > i || i > Integer.MAX_VALUE) {
                return;
            }
            c(embeddingCallbackImpl);
            this.a.registerActivityStackCallback(new e1(0), new ActivityStackConsumer(embeddingCallbackImpl, this.b));
        }
    }
}
