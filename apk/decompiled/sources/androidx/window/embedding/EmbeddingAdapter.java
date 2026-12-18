package androidx.window.embedding;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensions$Companion$getInstance$1;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.core.PredicateAdapter;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.EmbeddingAdapter;
import androidx.window.embedding.SplitPairFilter;
import androidx.window.embedding.SplitPairRule;
import androidx.window.extensions.embedding.AnimationBackground;
import androidx.window.extensions.embedding.WindowAttributes;
import androidx.window.reflection.Predicate2;
import defpackage.j;
import defpackage.o5;
import defpackage.wa;
import defpackage.y5;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005¨\u0006\u0006"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter;", "", "Companion", "VendorApiLevel1Impl", "VendorApiLevel2Impl", "VendorApiLevel3Impl", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class EmbeddingAdapter {
    public static final String e = Reflection.a(EmbeddingAdapter.class).j();
    public final PredicateAdapter a;
    public final VendorApiLevel1Impl b;
    public final VendorApiLevel2Impl c = new VendorApiLevel2Impl();
    public final VendorApiLevel3Impl d = new VendorApiLevel3Impl();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$Companion;", "", "", "TAG", "Ljava/lang/String;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$VendorApiLevel1Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class VendorApiLevel1Impl {
        public final PredicateAdapter a;

        public VendorApiLevel1Impl(EmbeddingAdapter embeddingAdapter, PredicateAdapter predicateAdapter) {
            this.a = predicateAdapter;
        }

        public static SplitAttributes a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            splitInfo.getClass();
            SplitAttributes.Builder builder = new SplitAttributes.Builder();
            SplitAttributes.SplitType splitType = SplitAttributes.SplitType.c;
            float splitRatio = splitInfo.getSplitRatio();
            SplitAttributes.SplitType splitTypeA = SplitAttributes.SplitType.c;
            if (splitRatio != splitTypeA.b) {
                splitTypeA = SplitAttributes.SplitType.Companion.a(splitRatio);
            }
            builder.a = splitTypeA;
            builder.b = SplitAttributes.LayoutDirection.b;
            return builder.a();
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0059  */
        public static void b(androidx.window.extensions.embedding.SplitPairRule.Builder builder, SplitAttributes splitAttributes) {
            Pair pair;
            SplitAttributes.SplitType splitType = splitAttributes.a;
            SplitAttributes.LayoutDirection layoutDirection = splitAttributes.b;
            float f = splitType.b;
            double d = f;
            int i = 3;
            if (0.0d > d || d > 1.0d || f == 1.0f) {
                pair = new Pair(Float.valueOf(0.0f), 3);
            } else {
                SplitAttributes.LayoutDirection layoutDirection2 = SplitAttributes.LayoutDirection.c;
                SplitAttributes.LayoutDirection layoutDirection3 = SplitAttributes.LayoutDirection.d;
                SplitAttributes.LayoutDirection layoutDirection4 = SplitAttributes.LayoutDirection.b;
                if (ArraysKt.h(new SplitAttributes.LayoutDirection[]{layoutDirection2, layoutDirection3, layoutDirection4}, layoutDirection)) {
                    Float fValueOf = Float.valueOf(splitAttributes.a.b);
                    if (!Intrinsics.a(layoutDirection, layoutDirection4)) {
                        if (Intrinsics.a(layoutDirection, layoutDirection2)) {
                            i = 0;
                        } else {
                            if (!Intrinsics.a(layoutDirection, layoutDirection3)) {
                                j.m("Unsupported layout direction must be covered in @isSplitAttributesSupported!");
                                return;
                            }
                            i = 1;
                        }
                    }
                    pair = new Pair(fValueOf, Integer.valueOf(i));
                } else {
                    pair = new Pair(Float.valueOf(0.0f), 3);
                }
            }
            float fFloatValue = ((Number) pair.f).floatValue();
            int iIntValue = ((Number) pair.g).intValue();
            builder.setSplitRatio(fFloatValue);
            builder.setLayoutDirection(iIntValue);
        }

        public static ActivityStack d(androidx.window.extensions.embedding.ActivityStack activityStack) {
            activityStack.getClass();
            List activities = activityStack.getActivities();
            activities.getClass();
            return new ActivityStack(activities, activityStack.isEmpty(), null);
        }

        public static SplitInfo e(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            splitInfo.getClass();
            androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            primaryActivityStack.getClass();
            ActivityStack activityStackD = d(primaryActivityStack);
            androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            secondaryActivityStack.getClass();
            return new SplitInfo(activityStackD, d(secondaryActivityStack), a(splitInfo), null, null);
        }

        public final androidx.window.extensions.embedding.ActivityRule c(ActivityRule activityRule, Class cls) throws NoSuchMethodException {
            Constructor constructor = androidx.window.extensions.embedding.ActivityRule.Builder.class.getConstructor(cls, cls);
            Set set = activityRule.a;
            ClassReference classReferenceA = Reflection.a(Activity.class);
            EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1 embeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1 = new EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1(set);
            PredicateAdapter predicateAdapter = this.a;
            androidx.window.extensions.embedding.ActivityRule activityRuleBuild = ((androidx.window.extensions.embedding.ActivityRule.Builder) constructor.newInstance(predicateAdapter.b(classReferenceA, embeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1), predicateAdapter.b(Reflection.a(Intent.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateIntentPredicates$1(set)))).setShouldAlwaysExpand(true).build();
            activityRuleBuild.getClass();
            return activityRuleBuild;
        }

        public final androidx.window.extensions.embedding.SplitPairRule f(Context context, SplitPairRule splitPairRule, Class cls) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
            Constructor constructor = androidx.window.extensions.embedding.SplitPairRule.Builder.class.getConstructor(cls, cls, cls);
            final Set set = splitPairRule.filters;
            ClassReference classReferenceA = Reflection.a(Activity.class);
            ClassReference classReferenceA2 = Reflection.a(Activity.class);
            Function2<Activity, Activity, Boolean> function2 = new Function2<Activity, Activity, Boolean>() { // from class: androidx.window.embedding.EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPairPredicates$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Activity activity = (Activity) obj;
                    Activity activity2 = (Activity) obj2;
                    activity.getClass();
                    activity2.getClass();
                    Set set2 = set;
                    boolean z = false;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (((SplitPairFilter) it.next()).b(activity, activity2)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            };
            PredicateAdapter predicateAdapter = this.a;
            Object objNewInstance = constructor.newInstance(predicateAdapter.a(classReferenceA, classReferenceA2, function2), predicateAdapter.a(Reflection.a(Activity.class), Reflection.a(Intent.class), new Function2<Activity, Intent, Boolean>() { // from class: androidx.window.embedding.EmbeddingAdapter$VendorApiLevel1Impl$translateActivityIntentPredicates$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Activity activity = (Activity) obj;
                    Intent intent = (Intent) obj2;
                    activity.getClass();
                    intent.getClass();
                    Set set2 = set;
                    boolean z = false;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        Iterator it = set2.iterator();
                        while (it.hasNext()) {
                            if (((SplitPairFilter) it.next()).a(activity, intent)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    return Boolean.valueOf(z);
                }
            }), predicateAdapter.b(Reflection.a(WindowMetrics.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1(splitPairRule, context)));
            objNewInstance.getClass();
            androidx.window.extensions.embedding.SplitPairRule.Builder builder = (androidx.window.extensions.embedding.SplitPairRule.Builder) objNewInstance;
            b(builder, splitPairRule.d);
            androidx.window.extensions.embedding.SplitPairRule splitPairRuleBuild = builder.setShouldClearTop(splitPairRule.clearTop).setFinishPrimaryWithSecondary(EmbeddingAdapter.l(splitPairRule.finishPrimaryWithSecondary)).setFinishSecondaryWithPrimary(EmbeddingAdapter.l(splitPairRule.finishSecondaryWithPrimary)).build();
            splitPairRuleBuild.getClass();
            return splitPairRuleBuild;
        }

        public final void g(Context context, SplitPlaceholderRule splitPlaceholderRule, Class cls) throws NoSuchMethodException {
            Constructor constructor = androidx.window.extensions.embedding.SplitPlaceholderRule.Builder.class.getConstructor(Intent.class, cls, cls, cls);
            ClassReference classReferenceA = Reflection.a(Activity.class);
            EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1 embeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1 = new EmbeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1(null);
            PredicateAdapter predicateAdapter = this.a;
            ((androidx.window.extensions.embedding.SplitPlaceholderRule.Builder) constructor.newInstance(null, predicateAdapter.b(classReferenceA, embeddingAdapter$VendorApiLevel1Impl$translateActivityPredicates$1), predicateAdapter.b(Reflection.a(Intent.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateIntentPredicates$1(null)), predicateAdapter.b(Reflection.a(WindowMetrics.class), new EmbeddingAdapter$VendorApiLevel1Impl$translateParentMetricsPredicate$1(splitPlaceholderRule, context)))).setSticky(false);
            EmbeddingAdapter.l(null);
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$VendorApiLevel2Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class VendorApiLevel2Impl {
        public VendorApiLevel2Impl() {
        }

        public final SplitInfo a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            splitInfo.getClass();
            VendorApiLevel1Impl vendorApiLevel1Impl = EmbeddingAdapter.this.b;
            androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            primaryActivityStack.getClass();
            vendorApiLevel1Impl.getClass();
            ActivityStack activityStackD = VendorApiLevel1Impl.d(primaryActivityStack);
            androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            secondaryActivityStack.getClass();
            vendorApiLevel1Impl.getClass();
            ActivityStack activityStackD2 = VendorApiLevel1Impl.d(secondaryActivityStack);
            androidx.window.extensions.embedding.SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            splitAttributes.getClass();
            return new SplitInfo(activityStackD, activityStackD2, EmbeddingAdapter.f(splitAttributes), null, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/EmbeddingAdapter$VendorApiLevel3Impl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public final class VendorApiLevel3Impl {
        public VendorApiLevel3Impl() {
        }

        public final SplitInfo a(androidx.window.extensions.embedding.SplitInfo splitInfo) {
            splitInfo.getClass();
            VendorApiLevel1Impl vendorApiLevel1Impl = EmbeddingAdapter.this.b;
            androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
            primaryActivityStack.getClass();
            vendorApiLevel1Impl.getClass();
            ActivityStack activityStackD = VendorApiLevel1Impl.d(primaryActivityStack);
            androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
            secondaryActivityStack.getClass();
            vendorApiLevel1Impl.getClass();
            ActivityStack activityStackD2 = VendorApiLevel1Impl.d(secondaryActivityStack);
            androidx.window.extensions.embedding.SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
            splitAttributes.getClass();
            SplitAttributes splitAttributesF = EmbeddingAdapter.f(splitAttributes);
            IBinder token = splitInfo.getToken();
            token.getClass();
            SplitInfo splitInfo2 = new SplitInfo(activityStackD, activityStackD2, splitAttributesF, token, null);
            WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
            WindowSdkExtensions$Companion$getInstance$1 windowSdkExtensions$Companion$getInstance$1A = WindowSdkExtensions.Companion.a();
            IntRange intRange = new IntRange(3, 4, 1);
            int i = windowSdkExtensions$Companion$getInstance$1A.a;
            if (3 <= i && i <= intRange.g) {
                return splitInfo2;
            }
            throw new UnsupportedOperationException("This API requires extension version " + intRange + ", but the device is on " + i);
        }
    }

    static {
        new Binder();
    }

    public EmbeddingAdapter(PredicateAdapter predicateAdapter) {
        this.a = predicateAdapter;
        this.b = new VendorApiLevel1Impl(this, predicateAdapter);
    }

    public static int a() {
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        return WindowSdkExtensions.Companion.a().a;
    }

    public static SplitAttributes f(androidx.window.extensions.embedding.SplitAttributes splitAttributes) {
        SplitAttributes.SplitType splitTypeA;
        SplitAttributes.LayoutDirection layoutDirection;
        SplitAttributes.Builder builder = new SplitAttributes.Builder();
        androidx.window.extensions.embedding.SplitAttributes.SplitType.RatioSplitType splitType = splitAttributes.getSplitType();
        splitType.getClass();
        if (splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.HingeSplitType) {
            splitTypeA = SplitAttributes.SplitType.e;
        } else if (splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.ExpandContainersSplitType) {
            splitTypeA = SplitAttributes.SplitType.c;
        } else {
            if (!(splitType instanceof androidx.window.extensions.embedding.SplitAttributes.SplitType.RatioSplitType)) {
                y5.p(splitType, "Unknown split type: ");
                return null;
            }
            SplitAttributes.SplitType splitType2 = SplitAttributes.SplitType.c;
            splitTypeA = SplitAttributes.SplitType.Companion.a(splitType.getRatio());
        }
        splitTypeA.getClass();
        builder.a = splitTypeA;
        int layoutDirection2 = splitAttributes.getLayoutDirection();
        if (layoutDirection2 == 0) {
            layoutDirection = SplitAttributes.LayoutDirection.c;
        } else if (layoutDirection2 == 1) {
            layoutDirection = SplitAttributes.LayoutDirection.d;
        } else if (layoutDirection2 == 3) {
            layoutDirection = SplitAttributes.LayoutDirection.b;
        } else if (layoutDirection2 == 4) {
            layoutDirection = SplitAttributes.LayoutDirection.e;
        } else {
            if (layoutDirection2 != 5) {
                j.x(wa.e(layoutDirection2, "Unknown layout direction: "));
                return null;
            }
            layoutDirection = SplitAttributes.LayoutDirection.f;
        }
        builder.b = layoutDirection;
        if (a() >= 5) {
            AnimationBackground.ColorBackground animationBackground = splitAttributes.getAnimationBackground();
            animationBackground.getClass();
            builder.c = animationBackground instanceof AnimationBackground.ColorBackground ? new EmbeddingAnimationParams(new EmbeddingAnimationBackground.ColorBackground(animationBackground.getColor())) : new EmbeddingAnimationParams(EmbeddingAnimationBackground.a);
        }
        if (a() >= 6) {
            builder.d = j(splitAttributes.getDividerAttributes());
        }
        return builder.a();
    }

    public static AnimationBackground i(EmbeddingAnimationBackground embeddingAnimationBackground) {
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(5);
        if (embeddingAnimationBackground instanceof EmbeddingAnimationBackground.ColorBackground) {
            AnimationBackground animationBackgroundCreateColorBackground = AnimationBackground.createColorBackground(((EmbeddingAnimationBackground.ColorBackground) embeddingAnimationBackground).b);
            animationBackgroundCreateColorBackground.getClass();
            return animationBackgroundCreateColorBackground;
        }
        AnimationBackground animationBackground = AnimationBackground.ANIMATION_BACKGROUND_DEFAULT;
        animationBackground.getClass();
        return animationBackground;
    }

    public static DividerAttributes j(androidx.window.extensions.embedding.DividerAttributes dividerAttributes) {
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(6);
        if (dividerAttributes == null) {
            return DividerAttributes.c;
        }
        int dividerType = dividerAttributes.getDividerType();
        if (dividerType == 1) {
            DividerAttributes.FixedDividerAttributes.Builder builder = new DividerAttributes.FixedDividerAttributes.Builder();
            int widthDp = dividerAttributes.getWidthDp();
            DividerAttributes.Companion.b(widthDp);
            builder.a = widthDp;
            int dividerColor = dividerAttributes.getDividerColor();
            DividerAttributes.Companion.a(dividerColor);
            return new DividerAttributes.FixedDividerAttributes(builder.a, dividerColor);
        }
        if (dividerType == 2) {
            DividerAttributes.DraggableDividerAttributes.Builder builder2 = new DividerAttributes.DraggableDividerAttributes.Builder();
            builder2.a = -1;
            builder2.b = -16777216;
            int widthDp2 = dividerAttributes.getWidthDp();
            DividerAttributes.Companion.b(widthDp2);
            builder2.a = widthDp2;
            int dividerColor2 = dividerAttributes.getDividerColor();
            DividerAttributes.Companion.a(dividerColor2);
            builder2.b = dividerColor2;
            return new DividerAttributes.DraggableDividerAttributes(builder2.a, builder2.b, (dividerAttributes.getPrimaryMinRatio() == -1.0f && dividerAttributes.getPrimaryMaxRatio() == -1.0f) ? DividerAttributes.DragRange.a : new DividerAttributes.DragRange.SplitRatioDragRange(dividerAttributes.getPrimaryMinRatio(), dividerAttributes.getPrimaryMaxRatio()));
        }
        Log.w(e, "Unknown divider type " + dividerAttributes + ".dividerType, default to fixed divider type");
        DividerAttributes.FixedDividerAttributes.Builder builder3 = new DividerAttributes.FixedDividerAttributes.Builder();
        int widthDp3 = dividerAttributes.getWidthDp();
        DividerAttributes.Companion.b(widthDp3);
        builder3.a = widthDp3;
        int dividerColor3 = dividerAttributes.getDividerColor();
        DividerAttributes.Companion.a(dividerColor3);
        return new DividerAttributes.FixedDividerAttributes(builder3.a, dividerColor3);
    }

    public static androidx.window.extensions.embedding.DividerAttributes k(DividerAttributes dividerAttributes) {
        int i;
        dividerAttributes.getClass();
        int i2 = dividerAttributes.a;
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(6);
        if (dividerAttributes == DividerAttributes.c) {
            return null;
        }
        if (dividerAttributes instanceof DividerAttributes.FixedDividerAttributes) {
            i = 1;
        } else {
            if (!(dividerAttributes instanceof DividerAttributes.DraggableDividerAttributes)) {
                y5.p(dividerAttributes, "Unknown divider attributes ");
                return null;
            }
            i = 2;
        }
        androidx.window.extensions.embedding.DividerAttributes.Builder widthDp = new androidx.window.extensions.embedding.DividerAttributes.Builder(i).setDividerColor(dividerAttributes.b).setWidthDp(i2);
        widthDp.getClass();
        if (dividerAttributes instanceof DividerAttributes.DraggableDividerAttributes) {
            DividerAttributes.DragRange dragRange = ((DividerAttributes.DraggableDividerAttributes) dividerAttributes).d;
            if (dragRange instanceof DividerAttributes.DragRange.SplitRatioDragRange) {
                DividerAttributes.DragRange.SplitRatioDragRange splitRatioDragRange = (DividerAttributes.DragRange.SplitRatioDragRange) dragRange;
                widthDp.setPrimaryMinRatio(splitRatioDragRange.b).setPrimaryMaxRatio(splitRatioDragRange.c);
            }
        }
        if (a() == 7 && i2 == 0) {
            widthDp.setWidthDp(1);
        }
        return widthDp.build();
    }

    public static int l(SplitRule.FinishBehavior finishBehavior) {
        finishBehavior.getClass();
        if (finishBehavior == SplitRule.FinishBehavior.b) {
            return 0;
        }
        if (finishBehavior == SplitRule.FinishBehavior.c) {
            return 1;
        }
        if (finishBehavior == SplitRule.FinishBehavior.d) {
            return 2;
        }
        y5.p(finishBehavior, "Unknown finish behavior:");
        return 0;
    }

    public static androidx.window.extensions.embedding.SplitAttributes m(SplitAttributes splitAttributes) {
        int i;
        splitAttributes.getClass();
        if (a() < 2) {
            j.x("Failed requirement.");
            return null;
        }
        androidx.window.extensions.embedding.SplitAttributes.Builder splitType = new androidx.window.extensions.embedding.SplitAttributes.Builder().setSplitType(p(splitAttributes.a));
        SplitAttributes.LayoutDirection layoutDirection = splitAttributes.b;
        if (Intrinsics.a(layoutDirection, SplitAttributes.LayoutDirection.b)) {
            i = 3;
        } else if (Intrinsics.a(layoutDirection, SplitAttributes.LayoutDirection.c)) {
            i = 0;
        } else if (Intrinsics.a(layoutDirection, SplitAttributes.LayoutDirection.d)) {
            i = 1;
        } else if (Intrinsics.a(layoutDirection, SplitAttributes.LayoutDirection.e)) {
            i = 4;
        } else {
            if (!Intrinsics.a(layoutDirection, SplitAttributes.LayoutDirection.f)) {
                y5.o(splitAttributes, ".layoutDirection", "Unsupported layoutDirection:");
                return null;
            }
            i = 5;
        }
        androidx.window.extensions.embedding.SplitAttributes.Builder layoutDirection2 = splitType.setLayoutDirection(i);
        layoutDirection2.getClass();
        if (a() >= 5) {
            layoutDirection2.setWindowAttributes(q()).setAnimationBackground(i(splitAttributes.c.a));
        }
        if (a() >= 6) {
            layoutDirection2.setDividerAttributes(k(splitAttributes.d));
        }
        androidx.window.extensions.embedding.SplitAttributes splitAttributesBuild = layoutDirection2.build();
        splitAttributesBuild.getClass();
        return splitAttributesBuild;
    }

    public static androidx.window.extensions.embedding.SplitAttributes.SplitType p(SplitAttributes.SplitType splitType) {
        if (a() < 2) {
            j.x("Failed requirement.");
            return null;
        }
        if (Intrinsics.a(splitType, SplitAttributes.SplitType.e)) {
            return new androidx.window.extensions.embedding.SplitAttributes.SplitType.HingeSplitType(p(SplitAttributes.SplitType.d));
        }
        if (Intrinsics.a(splitType, SplitAttributes.SplitType.c)) {
            return new androidx.window.extensions.embedding.SplitAttributes.SplitType.ExpandContainersSplitType();
        }
        float f = splitType.b;
        double d = f;
        if (d > 0.0d && d < 1.0d) {
            return new androidx.window.extensions.embedding.SplitAttributes.SplitType.RatioSplitType(f);
        }
        StringBuilder sb = new StringBuilder("Unsupported SplitType: ");
        sb.append(splitType);
        float f2 = splitType.b;
        sb.append(" with value: ");
        sb.append(f2);
        throw new IllegalArgumentException(sb.toString());
    }

    public static WindowAttributes q() {
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(5);
        return new WindowAttributes(2);
    }

    public final SplitInfo b(androidx.window.extensions.embedding.SplitInfo splitInfo) {
        int iA = a();
        if (iA == 1) {
            this.b.getClass();
            return VendorApiLevel1Impl.e(splitInfo);
        }
        if (iA == 2) {
            return this.c.a(splitInfo);
        }
        if (3 <= iA && iA < 5) {
            return this.d.a(splitInfo);
        }
        androidx.window.extensions.embedding.ActivityStack primaryActivityStack = splitInfo.getPrimaryActivityStack();
        primaryActivityStack.getClass();
        ActivityStack activityStackE = e(primaryActivityStack);
        androidx.window.extensions.embedding.ActivityStack secondaryActivityStack = splitInfo.getSecondaryActivityStack();
        secondaryActivityStack.getClass();
        ActivityStack activityStackE2 = e(secondaryActivityStack);
        androidx.window.extensions.embedding.SplitAttributes splitAttributes = splitInfo.getSplitAttributes();
        splitAttributes.getClass();
        SplitAttributes splitAttributesF = f(splitAttributes);
        androidx.window.extensions.embedding.SplitInfo.Token splitInfoToken = splitInfo.getSplitInfoToken();
        splitInfoToken.getClass();
        return new SplitInfo(activityStackE, activityStackE2, splitAttributesF, null, splitInfoToken);
    }

    public final ArrayList c(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b((androidx.window.extensions.embedding.SplitInfo) it.next()));
        }
        return arrayList;
    }

    public final Set d(Context context, Set set) {
        Class<?> clsLoadClass;
        androidx.window.extensions.embedding.SplitPairRule splitPairRuleH;
        try {
            clsLoadClass = this.a.a.loadClass("java.util.function.Predicate");
            clsLoadClass.getClass();
        } catch (ClassNotFoundException unused) {
            clsLoadClass = null;
        }
        if (clsLoadClass == null) {
            return EmptySet.f;
        }
        Set<EmbeddingRule> set2 = set;
        ArrayList arrayList = new ArrayList(CollectionsKt.o(set2, 10));
        for (EmbeddingRule embeddingRule : set2) {
            if (embeddingRule instanceof SplitPairRule) {
                splitPairRuleH = n(context, (SplitPairRule) embeddingRule, clsLoadClass);
            } else {
                if (embeddingRule instanceof SplitPlaceholderRule) {
                    o(context, (SplitPlaceholderRule) embeddingRule, clsLoadClass);
                    throw null;
                }
                if (!(embeddingRule instanceof ActivityRule)) {
                    j.x("Unsupported rule type");
                    return null;
                }
                splitPairRuleH = h((ActivityRule) embeddingRule, clsLoadClass);
            }
            arrayList.add((androidx.window.extensions.embedding.EmbeddingRule) splitPairRuleH);
        }
        return CollectionsKt.o0(arrayList);
    }

    public final ActivityStack e(androidx.window.extensions.embedding.ActivityStack activityStack) {
        activityStack.getClass();
        int iA = a();
        if (1 <= iA && iA < 5) {
            this.b.getClass();
            return VendorApiLevel1Impl.d(activityStack);
        }
        List activities = activityStack.getActivities();
        activities.getClass();
        return new ActivityStack(activities, activityStack.isEmpty(), activityStack.getActivityStackToken());
    }

    public final ArrayList g(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(e((androidx.window.extensions.embedding.ActivityStack) it.next()));
        }
        return arrayList;
    }

    public final androidx.window.extensions.embedding.ActivityRule h(final ActivityRule activityRule, Class cls) {
        if (a() < 2) {
            return this.b.c(activityRule, cls);
        }
        final int i = 0;
        final int i2 = 1;
        androidx.window.extensions.embedding.ActivityRule.Builder shouldAlwaysExpand = new androidx.window.extensions.embedding.ActivityRule.Builder(new Predicate2() { // from class: q5
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                int i3 = i;
                ActivityRule activityRule2 = activityRule;
                switch (i3) {
                    case 0:
                        Activity activity = (Activity) obj;
                        String str = EmbeddingAdapter.e;
                        activity.getClass();
                        Set set = activityRule2.a;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                if (((ActivityFilter) it.next()).a(activity)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    default:
                        Intent intent = (Intent) obj;
                        String str2 = EmbeddingAdapter.e;
                        intent.getClass();
                        Set set2 = activityRule2.a;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                if (((ActivityFilter) it2.next()).b(intent)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                }
            }
        }, new Predicate2() { // from class: q5
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                int i3 = i2;
                ActivityRule activityRule2 = activityRule;
                switch (i3) {
                    case 0:
                        Activity activity = (Activity) obj;
                        String str = EmbeddingAdapter.e;
                        activity.getClass();
                        Set set = activityRule2.a;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                if (((ActivityFilter) it.next()).a(activity)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    default:
                        Intent intent = (Intent) obj;
                        String str2 = EmbeddingAdapter.e;
                        intent.getClass();
                        Set set2 = activityRule2.a;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                if (((ActivityFilter) it2.next()).b(intent)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                }
            }
        }).setShouldAlwaysExpand(true);
        shouldAlwaysExpand.getClass();
        String strA = activityRule.a();
        if (strA != null) {
            shouldAlwaysExpand.setTag(strA);
        }
        androidx.window.extensions.embedding.ActivityRule activityRuleBuild = shouldAlwaysExpand.build();
        activityRuleBuild.getClass();
        return activityRuleBuild;
    }

    public final androidx.window.extensions.embedding.SplitPairRule n(Context context, final SplitPairRule splitPairRule, Class cls) {
        if (a() < 2) {
            return this.b.f(context, splitPairRule, cls);
        }
        final int i = 0;
        Predicate2 predicate2 = new Predicate2() { // from class: p5
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                int i2 = i;
                SplitPairRule splitPairRule2 = splitPairRule;
                android.util.Pair pair = (android.util.Pair) obj;
                switch (i2) {
                    case 0:
                        String str = EmbeddingAdapter.e;
                        pair.getClass();
                        Set<SplitPairFilter> set = splitPairRule2.filters;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            for (SplitPairFilter splitPairFilter : set) {
                                Object obj2 = pair.first;
                                obj2.getClass();
                                Object obj3 = pair.second;
                                obj3.getClass();
                                if (splitPairFilter.b((Activity) obj2, (Activity) obj3)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    default:
                        String str2 = EmbeddingAdapter.e;
                        pair.getClass();
                        Set<SplitPairFilter> set2 = splitPairRule2.filters;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (SplitPairFilter splitPairFilter2 : set2) {
                                Object obj4 = pair.first;
                                obj4.getClass();
                                Object obj5 = pair.second;
                                obj5.getClass();
                                if (splitPairFilter2.a((Activity) obj4, (Intent) obj5)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                }
            }
        };
        final int i2 = 1;
        Predicate2 predicate3 = new Predicate2() { // from class: p5
            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                int i3 = i2;
                SplitPairRule splitPairRule2 = splitPairRule;
                android.util.Pair pair = (android.util.Pair) obj;
                switch (i3) {
                    case 0:
                        String str = EmbeddingAdapter.e;
                        pair.getClass();
                        Set<SplitPairFilter> set = splitPairRule2.filters;
                        if (!(set instanceof Collection) || !set.isEmpty()) {
                            for (SplitPairFilter splitPairFilter : set) {
                                Object obj2 = pair.first;
                                obj2.getClass();
                                Object obj3 = pair.second;
                                obj3.getClass();
                                if (splitPairFilter.b((Activity) obj2, (Activity) obj3)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                    default:
                        String str2 = EmbeddingAdapter.e;
                        pair.getClass();
                        Set<SplitPairFilter> set2 = splitPairRule2.filters;
                        if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                            for (SplitPairFilter splitPairFilter2 : set2) {
                                Object obj4 = pair.first;
                                obj4.getClass();
                                Object obj5 = pair.second;
                                obj5.getClass();
                                if (splitPairFilter2.a((Activity) obj4, (Intent) obj5)) {
                                    return true;
                                }
                            }
                        }
                        return false;
                }
            }
        };
        o5 o5Var = new o5(splitPairRule, context, 1);
        String strA = splitPairRule.a();
        androidx.window.extensions.embedding.SplitPairRule.Builder shouldClearTop = new androidx.window.extensions.embedding.SplitPairRule.Builder(predicate2, predicate3, o5Var).setDefaultSplitAttributes(m(splitPairRule.d)).setFinishPrimaryWithSecondary(l(splitPairRule.finishPrimaryWithSecondary)).setFinishSecondaryWithPrimary(l(splitPairRule.finishSecondaryWithPrimary)).setShouldClearTop(splitPairRule.clearTop);
        shouldClearTop.getClass();
        if (strA != null) {
            shouldClearTop.setTag(strA);
        }
        androidx.window.extensions.embedding.SplitPairRule splitPairRuleBuild = shouldClearTop.build();
        splitPairRuleBuild.getClass();
        return splitPairRuleBuild;
    }

    public final void o(Context context, final SplitPlaceholderRule splitPlaceholderRule, Class cls) throws NoSuchMethodException {
        if (a() < 2) {
            this.b.g(context, splitPlaceholderRule, cls);
            throw null;
        }
        final int i = 0;
        Predicate2 predicate2 = new Predicate2(splitPlaceholderRule, i) { // from class: n5
            public final /* synthetic */ int a;

            {
                this.a = i;
            }

            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                switch (this.a) {
                    case 0:
                        String str = EmbeddingAdapter.e;
                        ((Activity) obj).getClass();
                        throw null;
                    default:
                        String str2 = EmbeddingAdapter.e;
                        ((Intent) obj).getClass();
                        throw null;
                }
            }
        };
        final int i2 = 1;
        Predicate2 predicate3 = new Predicate2(splitPlaceholderRule, i2) { // from class: n5
            public final /* synthetic */ int a;

            {
                this.a = i2;
            }

            @Override // androidx.window.reflection.Predicate2
            public final boolean test(Object obj) {
                switch (this.a) {
                    case 0:
                        String str = EmbeddingAdapter.e;
                        ((Activity) obj).getClass();
                        throw null;
                    default:
                        String str2 = EmbeddingAdapter.e;
                        ((Intent) obj).getClass();
                        throw null;
                }
            }
        };
        o5 o5Var = new o5(splitPlaceholderRule, context, 0);
        splitPlaceholderRule.a();
        new androidx.window.extensions.embedding.SplitPlaceholderRule.Builder((Intent) null, predicate2, predicate3, o5Var).setSticky(false).setDefaultSplitAttributes(m(splitPlaceholderRule.d));
        l(null);
        throw null;
    }
}
