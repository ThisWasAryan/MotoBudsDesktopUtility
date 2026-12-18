package androidx.window.embedding;

import android.app.Activity;
import android.os.IBinder;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.SafeWindowExtensionsProvider;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.core.ConsumerAdapter;
import androidx.window.extensions.WindowExtensions;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.core.util.function.Function;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import androidx.window.reflection.ReflectionUtils;
import defpackage.wa;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/SafeActivityEmbeddingComponentProvider;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
public final class SafeActivityEmbeddingComponentProvider {
    public final ClassLoader a;
    public final ConsumerAdapter b;
    public final WindowExtensions c;
    public final SafeWindowExtensionsProvider d;

    public SafeActivityEmbeddingComponentProvider(ClassLoader classLoader, ConsumerAdapter consumerAdapter, WindowExtensions windowExtensions) {
        this.a = classLoader;
        this.b = consumerAdapter;
        this.c = windowExtensions;
        this.d = new SafeWindowExtensionsProvider(classLoader);
    }

    public static final Class a(SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider) throws ClassNotFoundException {
        Class<?> clsLoadClass = safeActivityEmbeddingComponentProvider.a.loadClass("androidx.window.extensions.embedding.ActivityEmbeddingComponent");
        clsLoadClass.getClass();
        return clsLoadClass;
    }

    public final ActivityEmbeddingComponent b() {
        boolean zF = false;
        if (this.d.a() && ReflectionUtils.a("WindowExtensions#getActivityEmbeddingComponent is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isActivityEmbeddingComponentValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException, ClassNotFoundException {
                SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider = this.g;
                Class<?> clsLoadClass = safeActivityEmbeddingComponentProvider.d.a.loadClass("androidx.window.extensions.WindowExtensions");
                clsLoadClass.getClass();
                Method method = clsLoadClass.getMethod("getActivityEmbeddingComponent", null);
                return Boolean.valueOf(wa.q(method) && method.getReturnType().equals(SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider)));
            }
        })) {
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
            int i = WindowSdkExtensions.Companion.a().a;
            if (i == 1) {
                zF = c();
            } else if (i == 2) {
                zF = d();
            } else if (3 <= i && i < 5) {
                zF = e();
            } else if (i == 5) {
                zF = f();
            } else if (6 <= i && i <= Integer.MAX_VALUE && f() && ReflectionUtils.a("ActivityEmbeddingComponent#getEmbeddedActivityWindowInfo is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodGetEmbeddedActivityWindowInfoValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() throws NoSuchMethodException {
                    Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("getEmbeddedActivityWindowInfo", Activity.class);
                    return Boolean.valueOf(wa.q(method) && method.getReturnType().equals(androidx.window.extensions.embedding.EmbeddedActivityWindowInfo.class));
                }
            }) && ReflectionUtils.a("ActivityEmbeddingComponent#setEmbeddedActivityWindowInfoCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddedActivityWindowInfoCallbackValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() throws NoSuchMethodException {
                    Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("setEmbeddedActivityWindowInfoCallback", Executor.class, Consumer.class);
                    method.getClass();
                    return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
                }
            }) && ReflectionUtils.a("ActivityEmbeddingComponent#clearEmbeddedActivityWindowInfoCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodClearEmbeddedActivityWindowInfoCallbackValid$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() throws NoSuchMethodException {
                    Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("clearEmbeddedActivityWindowInfoCallback", null);
                    method.getClass();
                    return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
                }
            }) && ReflectionUtils.a("SplitAttributes#getDividerAttributes is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetDividerAttributesValid$1.g) && ReflectionUtils.a("SplitAttributes#setDividerAttributes is not valid", SafeActivityEmbeddingComponentProvider$isMethodSetDividerAttributesValid$1.g) && ReflectionUtils.a("Class EmbeddedActivityWindowInfo is not valid", SafeActivityEmbeddingComponentProvider$isClassEmbeddedActivityWindowInfoValid$1.g) && ReflectionUtils.a("Class DividerAttributes is not valid", SafeActivityEmbeddingComponentProvider$isClassDividerAttributesValid$1.g) && ReflectionUtils.a("Class DividerAttributes.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassDividerAttributesBuilderValid$1.g)) {
                zF = true;
            }
        }
        if (!zF) {
            return null;
        }
        try {
            return this.c.getActivityEmbeddingComponent();
        } catch (UnsupportedOperationException unused) {
            return null;
        }
    }

    public final boolean c() {
        return ReflectionUtils.a("ActivityEmbeddingComponent#setEmbeddingRules is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetEmbeddingRulesValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("setEmbeddingRules", Set.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("ActivityEmbeddingComponent#isActivityEmbedded is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodIsActivityEmbeddedValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0022  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException {
                boolean z;
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("isActivityEmbedded", Activity.class);
                if (wa.q(method)) {
                    Class cls = Boolean.TYPE;
                    if (wa.p(cls, method, cls)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && ReflectionUtils.a("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackJavaConsumerValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException {
                Class clsC;
                SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider = this.g;
                try {
                    clsC = safeActivityEmbeddingComponentProvider.b.c();
                } catch (ClassNotFoundException unused) {
                    clsC = null;
                }
                if (clsC == null) {
                    return Boolean.FALSE;
                }
                Method method = SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider).getMethod("setSplitInfoCallback", clsC);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("SplitRule#getSplitRatio is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetSplitRatioValid$1.g) && ReflectionUtils.a("SplitRule#getLayoutDirection is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetLayoutDirectionValid$1.g) && ReflectionUtils.a("Class ActivityRule is not valid", SafeActivityEmbeddingComponentProvider$isClassActivityRuleValid$1.g) && ReflectionUtils.a("Class ActivityRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassActivityRuleBuilderLevel1Valid$1.g) && ReflectionUtils.a("Class SplitInfo is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitInfoValid$1.g) && ReflectionUtils.a("Class SplitPairRule is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleValid$1.g) && ReflectionUtils.a("Class SplitPairRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleBuilderLevel1Valid$1.g) && ReflectionUtils.a("Class SplitPlaceholderRule is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleValid$1.g) && ReflectionUtils.a("Class SplitPlaceholderRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleBuilderLevel1Valid$1.g);
    }

    public final boolean d() {
        return c() && ReflectionUtils.a("ActivityEmbeddingComponent#setSplitInfoCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSetSplitInfoCallbackWindowConsumerValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("setSplitInfoCallback", Consumer.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("ActivityEmbeddingComponent#clearSplitInfoCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodClearSplitInfoCallbackValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("clearSplitInfoCallback", null);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("ActivityEmbeddingComponent#setSplitAttributesCalculator is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodSplitAttributesCalculatorValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider = this.g;
                Method method = SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider).getMethod("setSplitAttributesCalculator", Function.class);
                Method method2 = SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider).getMethod("clearSplitAttributesCalculator", null);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()) && wa.q(method2));
            }
        }) && ReflectionUtils.a("SplitInfo#getSplitAttributes is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetSplitAttributesValid$1.g) && ReflectionUtils.a("SplitPlaceholderRule#getFinishPrimaryWithPlaceholder is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetFinishPrimaryWithPlaceholderValid$1.g) && ReflectionUtils.a("SplitRule#getDefaultSplitAttributes is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetDefaultSplitAttributesValid$1.g) && ReflectionUtils.a("Class ActivityRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassActivityRuleBuilderLevel2Valid$1.g) && ReflectionUtils.a("Class EmbeddingRule is not valid", SafeActivityEmbeddingComponentProvider$isClassEmbeddingRuleValid$1.g) && ReflectionUtils.a("Class SplitAttributes is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitAttributesValid$1.g) && ReflectionUtils.a("Class SplitAttributesCalculatorParams is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitAttributesCalculatorParamsValid$1.g) && ReflectionUtils.a("Class SplitAttributes.SplitType is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitTypeValid$1.g) && ReflectionUtils.a("Class SplitPairRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPairRuleBuilderLevel2Valid$1.g) && ReflectionUtils.a("Class SplitPlaceholderRule.Builder is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitPlaceholderRuleBuilderLevel2Valid$1.g);
    }

    public final boolean e() {
        return d() && ReflectionUtils.a("#invalidateTopVisibleSplitAttributes is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodInvalidateTopVisibleSplitAttributesValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("invalidateTopVisibleSplitAttributes", null);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("#updateSplitAttributes is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodUpdateSplitAttributesValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("updateSplitAttributes", IBinder.class, androidx.window.extensions.embedding.SplitAttributes.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("SplitInfo#getToken is not valid", SafeActivityEmbeddingComponentProvider$isMethodSplitInfoGetTokenValid$1.g);
    }

    public final boolean f() {
        return e() && ReflectionUtils.a("ActivityStack#getActivityToken is not valid", SafeActivityEmbeddingComponentProvider$isActivityStackGetActivityStackTokenValid$1.g) && ReflectionUtils.a("registerActivityStackCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodRegisterActivityStackCallbackValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("registerActivityStackCallback", Executor.class, Consumer.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("unregisterActivityStackCallback is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodUnregisterActivityStackCallbackValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("unregisterActivityStackCallback", Consumer.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("#pin(unPin)TopActivityStack is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodPinUnpinTopActivityStackValid$1
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:13:0x0051  */
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException, ClassNotFoundException {
                boolean z;
                Method method = androidx.window.extensions.embedding.SplitPinRule.class.getMethod("isSticky", null);
                SafeActivityEmbeddingComponentProvider safeActivityEmbeddingComponentProvider = this.g;
                Class clsA = SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider);
                Class cls = Integer.TYPE;
                Method method2 = clsA.getMethod("pinTopActivityStack", cls, androidx.window.extensions.embedding.SplitPinRule.class);
                Method method3 = SafeActivityEmbeddingComponentProvider.a(safeActivityEmbeddingComponentProvider).getMethod("unpinTopActivityStack", cls);
                if (wa.q(method)) {
                    Class cls2 = Boolean.TYPE;
                    if (wa.p(cls2, method, cls2) && wa.q(method2) && method2.getReturnType().equals(cls2) && wa.q(method3)) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }) && ReflectionUtils.a("updateSplitAttributes is not valid", new Function0<Boolean>() { // from class: androidx.window.embedding.SafeActivityEmbeddingComponentProvider$isMethodUpdateSplitAttributesWithTokenValid$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() throws NoSuchMethodException {
                Method method = SafeActivityEmbeddingComponentProvider.a(this.g).getMethod("updateSplitAttributes", androidx.window.extensions.embedding.SplitInfo.Token.class, androidx.window.extensions.embedding.SplitAttributes.class);
                method.getClass();
                return Boolean.valueOf(Modifier.isPublic(method.getModifiers()));
            }
        }) && ReflectionUtils.a("SplitInfo#getSplitInfoToken is not valid", SafeActivityEmbeddingComponentProvider$isMethodGetSplitInfoTokenValid$1.g) && ReflectionUtils.a("Class AnimationBackground is not valid", SafeActivityEmbeddingComponentProvider$isClassAnimationBackgroundValid$1.g) && ReflectionUtils.a("Class ActivityStack.Token is not valid", SafeActivityEmbeddingComponentProvider$isClassActivityStackTokenValid$1.g) && ReflectionUtils.a("Class WindowAttributes is not valid", SafeActivityEmbeddingComponentProvider$isClassWindowAttributesValid$1.g) && ReflectionUtils.a("SplitInfo.Token is not valid", SafeActivityEmbeddingComponentProvider$isClassSplitInfoTokenValid$1.g);
    }
}
