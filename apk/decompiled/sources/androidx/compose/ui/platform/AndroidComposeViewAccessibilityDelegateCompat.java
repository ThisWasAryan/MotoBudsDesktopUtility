package androidx.compose.ui.platform;

import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayCompatKt;
import androidx.collection.internal.ContainerHelpersKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.platform.accessibility.CollectionInfo_androidKt;
import androidx.compose.ui.platform.coreshims.AutofillIdCompat;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims;
import androidx.compose.ui.platform.coreshims.ViewStructureCompat;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesAndroid;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.platform.AndroidAccessibilitySpannableString_androidKt;
import androidx.compose.ui.text.platform.URLSpanCache;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import com.motorola.motobuds.R;
import com.motorola.uxcore.sdk.model.JsonConstants;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import defpackage.q0;
import defpackage.r0;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Consumer;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptyMap;
import kotlin.collections.LongIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u000b\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/core/view/AccessibilityDelegateCompat;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Api24Impl", "Api29Impl", "Companion", "ComposeAccessibilityNodeProvider", "LtrBoundsComparator", "PendingTextTraversedEvent", "RtlBoundsComparator", "SemanticsNodeCopy", "TopBottomBoundsComparator", "TranslateStatus", "ViewTranslationHelperMethodsS", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat implements DefaultLifecycleObserver {
    public static final int[] V = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
    public Integer A;
    public final ArraySet B;
    public final BufferedChannel C;
    public boolean D;
    public ContentCaptureSessionCompat E;
    public final ArrayMap F;
    public final ArraySet G;
    public PendingTextTraversedEvent H;
    public Map I;
    public final ArraySet J;
    public final HashMap K;
    public final HashMap L;
    public final String M;
    public final String N;
    public final URLSpanCache O;
    public final LinkedHashMap P;
    public SemanticsNodeCopy Q;
    public boolean R;
    public final b S;
    public final ArrayList T;
    public final Function1 U;
    public final AndroidComposeView i;
    public int j = Integer.MIN_VALUE;
    public final Function1 k = new AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1(this);
    public final android.view.accessibility.AccessibilityManager l;
    public final q0 m;
    public final r0 n;
    public List o;
    public TranslateStatus p;
    public final Handler q;
    public final AccessibilityNodeProviderCompat r;
    public int s;
    public AccessibilityNodeInfo t;
    public boolean u;
    public final HashMap v;
    public final HashMap w;
    public final SparseArrayCompat x;
    public final SparseArrayCompat y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api24Impl;", "", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Api24Impl {
        @JvmStatic
        @DoNotInline
        public static final void a(@NotNull AccessibilityNodeInfoCompat info, @NotNull SemanticsNode semanticsNode) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
                Object obj = semanticsConfiguration.f.get(SemanticsActions.f);
                if (obj == null) {
                    obj = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                if (accessibilityAction != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionSetProgress, accessibilityAction.a));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api29Impl;", "", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Landroidx/compose/ui/semantics/SemanticsNode;", "semanticsNode", "", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Api29Impl {
        @JvmStatic
        @DoNotInline
        public static final void a(@NotNull AccessibilityNodeInfoCompat info, @NotNull SemanticsNode semanticsNode) {
            boolean zA = AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode);
            LinkedHashMap linkedHashMap = semanticsNode.d.f;
            if (zA) {
                Object obj = linkedHashMap.get(SemanticsActions.v);
                if (obj == null) {
                    obj = null;
                }
                AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                if (accessibilityAction != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageUp, accessibilityAction.a));
                }
                Object obj2 = linkedHashMap.get(SemanticsActions.x);
                if (obj2 == null) {
                    obj2 = null;
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj2;
                if (accessibilityAction2 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageDown, accessibilityAction2.a));
                }
                Object obj3 = linkedHashMap.get(SemanticsActions.w);
                if (obj3 == null) {
                    obj3 = null;
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) obj3;
                if (accessibilityAction3 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageLeft, accessibilityAction3.a));
                }
                Object obj4 = linkedHashMap.get(SemanticsActions.y);
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) (obj4 != null ? obj4 : null);
                if (accessibilityAction4 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageRight, accessibilityAction4.a));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0007R\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Companion;", "", "", "AccessibilityActionsResourceIds", "[I", "", "AccessibilityCursorPositionUndefined", "I", "AccessibilitySliderStepsCount", "", "ClassName", "Ljava/lang/String;", "ExtraDataIdKey", "ExtraDataTestTagKey", "InvalidId", "LogTag", "ParcelSafeTextLength", "", "SendRecurringAccessibilityEventsIntervalMillis", "J", "TextClassName", "TextFieldClassName", "TextTraversedEventTimeoutMillis", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "Landroid/view/accessibility/AccessibilityNodeProvider;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public final class ComposeAccessibilityNodeProvider extends AccessibilityNodeProvider {
        public ComposeAccessibilityNodeProvider() {
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.V;
            AndroidComposeViewAccessibilityDelegateCompat.this.l(i, accessibilityNodeInfo, str, bundle);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0038  */
        /* JADX WARN: Code duplicated, block: B:150:0x02e7  */
        /* JADX WARN: Code duplicated, block: B:161:0x0302  */
        /* JADX WARN: Code duplicated, block: B:260:0x048c  */
        /* JADX WARN: Code duplicated, block: B:262:0x0494  */
        /* JADX WARN: Code duplicated, block: B:264:0x049a  */
        /* JADX WARN: Code duplicated, block: B:266:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:268:0x04ab  */
        /* JADX WARN: Code duplicated, block: B:270:0x04ae  */
        /* JADX WARN: Code duplicated, block: B:363:0x0663  */
        /* JADX WARN: Code duplicated, block: B:407:0x06f6  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfo accessibilityNodeInfo;
            int[] iArr;
            AccessibilityNodeInfo accessibilityNodeInfo2;
            int i2;
            boolean z;
            boolean z2;
            AndroidViewHolder androidViewHolderG;
            boolean z3;
            boolean z4;
            LayoutNode layoutNodeC;
            SemanticsConfiguration semanticsConfigurationV;
            boolean zA;
            Object obj;
            boolean z5;
            boolean zBooleanValue;
            LifecycleRegistry f;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            AndroidComposeView androidComposeView = androidComposeViewAccessibilityDelegateCompat.i;
            AndroidComposeView.ViewTreeOwners viewTreeOwners = androidComposeView.getViewTreeOwners();
            if (((viewTreeOwners == null || (f = viewTreeOwners.a.getK()) == null) ? null : f.d) == Lifecycle.State.f) {
                accessibilityNodeInfo = null;
            } else {
                AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = new AccessibilityNodeInfoCompat(accessibilityNodeInfoObtain);
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.v().get(Integer.valueOf(i));
                if (semanticsNodeWithAdjustedBounds == null) {
                    accessibilityNodeInfo = null;
                } else {
                    SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds.a;
                    if (i == -1) {
                        WeakHashMap weakHashMap = ViewCompat.a;
                        Object parentForAccessibility = androidComposeView.getParentForAccessibility();
                        View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                        accessibilityNodeInfoCompat.b = -1;
                        accessibilityNodeInfoObtain.setParent(view);
                    } else {
                        SemanticsNode semanticsNodeI = semanticsNode.i();
                        Integer numValueOf = semanticsNodeI != null ? Integer.valueOf(semanticsNodeI.g) : null;
                        if (numValueOf == null) {
                            h9.g(e3.j("semanticsNode ", i, " has null parent"));
                            return null;
                        }
                        int iIntValue = numValueOf.intValue();
                        int i3 = iIntValue != androidComposeView.getSemanticsOwner().a().g ? iIntValue : -1;
                        accessibilityNodeInfoCompat.b = i3;
                        accessibilityNodeInfoObtain.setParent(androidComposeView, i3);
                    }
                    accessibilityNodeInfoCompat.c = i;
                    accessibilityNodeInfoObtain.setSource(androidComposeView, i);
                    accessibilityNodeInfoObtain.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat.m(semanticsNodeWithAdjustedBounds));
                    int[] iArr2 = AndroidComposeViewAccessibilityDelegateCompat.V;
                    SparseArrayCompat sparseArrayCompat = androidComposeViewAccessibilityDelegateCompat.y;
                    accessibilityNodeInfoCompat.i("android.view.View");
                    SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
                    SemanticsConfiguration semanticsConfiguration2 = semanticsNode.d;
                    LinkedHashMap linkedHashMap = semanticsConfiguration.f;
                    LayoutNode layoutNode = semanticsNode.c;
                    Object obj2 = linkedHashMap.get(SemanticsProperties.s);
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    Role role = (Role) obj2;
                    if (role != null) {
                        int i4 = role.a;
                        iArr = iArr2;
                        if (semanticsNode.e || semanticsNode.g(false, true).isEmpty()) {
                            if (i4 == 4) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView.getContext().getResources().getString(R.string.tab));
                            } else if (i4 == 2) {
                                accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", androidComposeView.getContext().getResources().getString(R.string.switch_role));
                            } else {
                                String strB = AndroidComposeViewAccessibilityDelegateCompat_androidKt.b(i4);
                                if (i4 != 5 || semanticsNode.k() || semanticsConfiguration.g) {
                                    accessibilityNodeInfoCompat.i(strB);
                                }
                            }
                        }
                    } else {
                        iArr = iArr2;
                    }
                    if (linkedHashMap.containsKey(SemanticsActions.h)) {
                        accessibilityNodeInfoCompat.i("android.widget.EditText");
                    }
                    if (semanticsNode.h().f.containsKey(SemanticsProperties.u)) {
                        accessibilityNodeInfoCompat.i("android.widget.TextView");
                    }
                    accessibilityNodeInfoObtain.setPackageName(androidComposeView.getContext().getPackageName());
                    accessibilityNodeInfoObtain.setImportantForAccessibility(AndroidComposeViewAccessibilityDelegateCompat_androidKt.f(semanticsNode));
                    List listG = semanticsNode.g(false, true);
                    int size = listG.size();
                    int i5 = 0;
                    while (true) {
                        accessibilityNodeInfo2 = accessibilityNodeInfoCompat.a;
                        if (i5 >= size) {
                            break;
                        }
                        int i6 = size;
                        SemanticsNode semanticsNode2 = (SemanticsNode) listG.get(i5);
                        List list = listG;
                        int i7 = i5;
                        if (androidComposeViewAccessibilityDelegateCompat.v().containsKey(Integer.valueOf(semanticsNode2.g))) {
                            AndroidViewHolder androidViewHolder = androidComposeView.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(semanticsNode2.c);
                            if (androidViewHolder != null) {
                                accessibilityNodeInfo2.addChild(androidViewHolder);
                            } else {
                                accessibilityNodeInfo2.addChild(androidComposeView, semanticsNode2.g);
                            }
                        }
                        i5 = i7 + 1;
                        listG = list;
                        size = i6;
                    }
                    if (i == androidComposeViewAccessibilityDelegateCompat.s) {
                        accessibilityNodeInfo2.setAccessibilityFocused(true);
                        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.i);
                    } else {
                        accessibilityNodeInfo2.setAccessibilityFocused(false);
                        accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.h);
                    }
                    accessibilityNodeInfoCompat.p(androidComposeViewAccessibilityDelegateCompat.y(semanticsNode));
                    SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.D;
                    if (linkedHashMap.containsKey(semanticsPropertyKey)) {
                        accessibilityNodeInfoObtain.setContentInvalid(true);
                        Object obj3 = linkedHashMap.get(semanticsPropertyKey);
                        if (obj3 == null) {
                            obj3 = null;
                        }
                        accessibilityNodeInfo2.setError((CharSequence) obj3);
                    }
                    accessibilityNodeInfoCompat.o(androidComposeViewAccessibilityDelegateCompat.x(semanticsNode));
                    accessibilityNodeInfo2.setCheckable(AndroidComposeViewAccessibilityDelegateCompat.w(semanticsNode));
                    Object obj4 = linkedHashMap.get(SemanticsProperties.B);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    ToggleableState toggleableState = (ToggleableState) obj4;
                    if (toggleableState != null) {
                        if (toggleableState == ToggleableState.f) {
                            accessibilityNodeInfo2.setChecked(true);
                        } else if (toggleableState == ToggleableState.g) {
                            accessibilityNodeInfo2.setChecked(false);
                        }
                    }
                    Object obj5 = linkedHashMap.get(SemanticsProperties.A);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    Boolean bool = (Boolean) obj5;
                    if (bool != null) {
                        boolean zBooleanValue2 = bool.booleanValue();
                        if (role != null && role.a == 4) {
                            accessibilityNodeInfo2.setSelected(zBooleanValue2);
                        } else {
                            accessibilityNodeInfo2.setChecked(zBooleanValue2);
                        }
                    }
                    if (!semanticsConfiguration.g || semanticsNode.g(false, true).isEmpty()) {
                        Object obj6 = semanticsConfiguration2.f.get(SemanticsProperties.a);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        List list2 = (List) obj6;
                        accessibilityNodeInfoCompat.m(list2 != null ? (String) CollectionsKt.y(list2) : null);
                    }
                    Object obj7 = linkedHashMap.get(SemanticsProperties.t);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    String str = (String) obj7;
                    if (str != null) {
                        SemanticsNode semanticsNodeI2 = semanticsNode;
                        while (true) {
                            if (semanticsNodeI2 == null) {
                                zBooleanValue = false;
                                break;
                            }
                            SemanticsConfiguration semanticsConfiguration3 = semanticsNodeI2.d;
                            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsPropertiesAndroid.a;
                            SemanticsNode semanticsNode3 = semanticsNodeI2;
                            if (semanticsConfiguration3.f.containsKey(semanticsPropertyKey2)) {
                                zBooleanValue = ((Boolean) semanticsConfiguration3.c(semanticsPropertyKey2)).booleanValue();
                                break;
                            }
                            semanticsNodeI2 = semanticsNode3.i();
                        }
                        if (zBooleanValue) {
                            accessibilityNodeInfoObtain.setViewIdResourceName(str);
                        }
                    }
                    Object obj8 = linkedHashMap.get(SemanticsProperties.h);
                    if (obj8 == null) {
                        obj8 = null;
                    }
                    if (((Unit) obj8) != null) {
                        accessibilityNodeInfo2.setHeading(true);
                    }
                    accessibilityNodeInfoObtain.setPassword(semanticsNode.h().f.containsKey(SemanticsProperties.C));
                    SemanticsPropertyKey semanticsPropertyKey3 = SemanticsActions.h;
                    accessibilityNodeInfoObtain.setEditable(linkedHashMap.containsKey(semanticsPropertyKey3));
                    accessibilityNodeInfo2.setEnabled(AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode));
                    SemanticsPropertyKey semanticsPropertyKey4 = SemanticsProperties.k;
                    accessibilityNodeInfo2.setFocusable(linkedHashMap.containsKey(semanticsPropertyKey4));
                    if (accessibilityNodeInfoObtain.isFocusable()) {
                        accessibilityNodeInfo2.setFocused(((Boolean) semanticsConfiguration.c(semanticsPropertyKey4)).booleanValue());
                        if (accessibilityNodeInfoObtain.isFocused()) {
                            i2 = 2;
                            accessibilityNodeInfoCompat.a(2);
                        } else {
                            i2 = 2;
                            accessibilityNodeInfoCompat.a(1);
                        }
                    } else {
                        i2 = 2;
                    }
                    NodeCoordinator nodeCoordinatorC = semanticsNode.c();
                    if (nodeCoordinatorC != null ? nodeCoordinatorC.s1() : false) {
                        z = false;
                    } else if (semanticsConfiguration2.f.containsKey(SemanticsProperties.m)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    accessibilityNodeInfo2.setVisibleToUser(z);
                    Object obj9 = linkedHashMap.get(SemanticsProperties.j);
                    if (obj9 == null) {
                        obj9 = null;
                    }
                    LiveRegionMode liveRegionMode = (LiveRegionMode) obj9;
                    if (liveRegionMode != null) {
                        int i8 = liveRegionMode.a;
                        if (i8 == 0) {
                            i2 = 1;
                        } else if (!(i8 == 1)) {
                            i2 = 1;
                        }
                        accessibilityNodeInfoObtain.setLiveRegion(i2);
                    }
                    accessibilityNodeInfoCompat.j(false);
                    Object obj10 = linkedHashMap.get(SemanticsActions.b);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    AccessibilityAction accessibilityAction = (AccessibilityAction) obj10;
                    if (accessibilityAction != null) {
                        Object obj11 = linkedHashMap.get(SemanticsProperties.A);
                        if (obj11 == null) {
                            obj11 = null;
                        }
                        boolean zA2 = Intrinsics.a(obj11, Boolean.TRUE);
                        accessibilityNodeInfoCompat.j(!zA2);
                        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode) && !zA2) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, accessibilityAction.a));
                        }
                    }
                    accessibilityNodeInfo2.setLongClickable(false);
                    Object obj12 = linkedHashMap.get(SemanticsActions.c);
                    if (obj12 == null) {
                        obj12 = null;
                    }
                    AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj12;
                    if (accessibilityAction2 != null) {
                        accessibilityNodeInfo2.setLongClickable(true);
                        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(32, accessibilityAction2.a));
                        }
                    }
                    Object obj13 = linkedHashMap.get(SemanticsActions.n);
                    if (obj13 == null) {
                        obj13 = null;
                    }
                    AccessibilityAction accessibilityAction3 = (AccessibilityAction) obj13;
                    if (accessibilityAction3 != null) {
                        accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16384, accessibilityAction3.a));
                    }
                    if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                        Object obj14 = linkedHashMap.get(semanticsPropertyKey3);
                        if (obj14 == null) {
                            obj14 = null;
                        }
                        AccessibilityAction accessibilityAction4 = (AccessibilityAction) obj14;
                        if (accessibilityAction4 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(2097152, accessibilityAction4.a));
                        }
                        Object obj15 = linkedHashMap.get(SemanticsActions.m);
                        if (obj15 == null) {
                            obj15 = null;
                        }
                        AccessibilityAction accessibilityAction5 = (AccessibilityAction) obj15;
                        if (accessibilityAction5 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionImeEnter, accessibilityAction5.a));
                        }
                        Object obj16 = linkedHashMap.get(SemanticsActions.o);
                        if (obj16 == null) {
                            obj16 = null;
                        }
                        AccessibilityAction accessibilityAction6 = (AccessibilityAction) obj16;
                        if (accessibilityAction6 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(65536, accessibilityAction6.a));
                        }
                        Object obj17 = linkedHashMap.get(SemanticsActions.p);
                        if (obj17 == null) {
                            obj17 = null;
                        }
                        AccessibilityAction accessibilityAction7 = (AccessibilityAction) obj17;
                        if (accessibilityAction7 != null && accessibilityNodeInfoObtain.isFocused() && androidComposeView.getClipboardManager().a()) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE, accessibilityAction7.a));
                        }
                    }
                    String strZ = AndroidComposeViewAccessibilityDelegateCompat.z(semanticsNode);
                    if (!(strZ == null || strZ.length() == 0)) {
                        accessibilityNodeInfoObtain.setTextSelection(androidComposeViewAccessibilityDelegateCompat.u(semanticsNode), androidComposeViewAccessibilityDelegateCompat.t(semanticsNode));
                        Object obj18 = linkedHashMap.get(SemanticsActions.g);
                        if (obj18 == null) {
                            obj18 = null;
                        }
                        AccessibilityAction accessibilityAction8 = (AccessibilityAction) obj18;
                        accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(131072, accessibilityAction8 != null ? accessibilityAction8.a : null));
                        accessibilityNodeInfoCompat.a(256);
                        accessibilityNodeInfoCompat.a(512);
                        accessibilityNodeInfo2.setMovementGranularities(11);
                        Object obj19 = linkedHashMap.get(SemanticsProperties.a);
                        if (obj19 == null) {
                            obj19 = null;
                        }
                        List list3 = (List) obj19;
                        if ((list3 == null || list3.isEmpty()) && linkedHashMap.containsKey(SemanticsActions.a)) {
                            if (linkedHashMap.containsKey(semanticsPropertyKey3)) {
                                Object obj20 = linkedHashMap.get(semanticsPropertyKey4);
                                if (obj20 == null) {
                                    obj20 = null;
                                }
                                if (Intrinsics.a(obj20, Boolean.TRUE)) {
                                    layoutNodeC = AndroidComposeViewAccessibilityDelegateCompat_androidKt.c(layoutNode, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.g);
                                    if (layoutNodeC != null) {
                                        semanticsConfigurationV = layoutNodeC.v();
                                        if (semanticsConfigurationV != null) {
                                            obj = semanticsConfigurationV.f.get(semanticsPropertyKey4);
                                            if (obj == null) {
                                                obj = null;
                                            }
                                            zA = Intrinsics.a(obj, Boolean.TRUE);
                                        } else {
                                            zA = false;
                                        }
                                        if (zA) {
                                        }
                                    }
                                }
                            } else {
                                layoutNodeC = AndroidComposeViewAccessibilityDelegateCompat_androidKt.c(layoutNode, AndroidComposeViewAccessibilityDelegateCompat_androidKt$excludeLineAndPageGranularities$ancestor$1.g);
                                if (layoutNodeC != null) {
                                    semanticsConfigurationV = layoutNodeC.v();
                                    if (semanticsConfigurationV != null) {
                                        obj = semanticsConfigurationV.f.get(semanticsPropertyKey4);
                                        if (obj == null) {
                                            obj = null;
                                        }
                                        zA = Intrinsics.a(obj, Boolean.TRUE);
                                    } else {
                                        zA = false;
                                    }
                                    z5 = zA ? false : true;
                                }
                            }
                            if (!z5) {
                                accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            }
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    CharSequence charSequenceG = accessibilityNodeInfoCompat.g();
                    if (!(charSequenceG == null || charSequenceG.length() == 0) && linkedHashMap.containsKey(SemanticsActions.a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (linkedHashMap.containsKey(SemanticsProperties.t)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    AccessibilityNodeInfoVerificationHelperMethods.a.a(accessibilityNodeInfoObtain, arrayList);
                    Object obj21 = linkedHashMap.get(SemanticsProperties.c);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) obj21;
                    if (progressBarRangeInfo != null) {
                        float f2 = progressBarRangeInfo.a;
                        ClosedFloatingPointRange closedFloatingPointRange = progressBarRangeInfo.b;
                        SemanticsPropertyKey semanticsPropertyKey5 = SemanticsActions.f;
                        if (linkedHashMap.containsKey(semanticsPropertyKey5)) {
                            accessibilityNodeInfoCompat.i("android.widget.SeekBar");
                        } else {
                            accessibilityNodeInfoCompat.i("android.widget.ProgressBar");
                        }
                        if (progressBarRangeInfo != ProgressBarRangeInfo.d) {
                            accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, ((Number) closedFloatingPointRange.b()).floatValue(), ((Number) closedFloatingPointRange.c()).floatValue(), f2));
                        }
                        if (linkedHashMap.containsKey(semanticsPropertyKey5) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                            float fFloatValue = ((Number) closedFloatingPointRange.c()).floatValue();
                            float fFloatValue2 = ((Number) closedFloatingPointRange.b()).floatValue();
                            if (fFloatValue < fFloatValue2) {
                                fFloatValue = fFloatValue2;
                            }
                            if (f2 < fFloatValue) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.j);
                            }
                            float fFloatValue3 = ((Number) closedFloatingPointRange.b()).floatValue();
                            float fFloatValue4 = ((Number) closedFloatingPointRange.c()).floatValue();
                            if (fFloatValue3 > fFloatValue4) {
                                fFloatValue3 = fFloatValue4;
                            }
                            if (f2 > fFloatValue3) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.k);
                            }
                        }
                    }
                    Api24Impl.a(accessibilityNodeInfoCompat, semanticsNode);
                    Object obj22 = semanticsNode.h().f.get(SemanticsProperties.f);
                    if (obj22 == null) {
                        obj22 = null;
                    }
                    CollectionInfo collectionInfo = (CollectionInfo) obj22;
                    if (collectionInfo != null) {
                        accessibilityNodeInfoCompat.k(AccessibilityNodeInfoCompat.CollectionInfoCompat.a(collectionInfo.a, collectionInfo.b, 0));
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        Object obj23 = semanticsNode.h().f.get(SemanticsProperties.e);
                        if (obj23 == null) {
                            obj23 = null;
                        }
                        if (obj23 != null) {
                            List listG2 = semanticsNode.g(false, true);
                            int size2 = listG2.size();
                            int i9 = 0;
                            while (i9 < size2) {
                                SemanticsNode semanticsNode4 = (SemanticsNode) listG2.get(i9);
                                int i10 = size2;
                                int i11 = i9;
                                if (semanticsNode4.h().f.containsKey(SemanticsProperties.A)) {
                                    arrayList2.add(semanticsNode4);
                                }
                                i9 = i11 + 1;
                                size2 = i10;
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            boolean zA3 = CollectionInfo_androidKt.a(arrayList2);
                            accessibilityNodeInfoCompat.k(AccessibilityNodeInfoCompat.CollectionInfoCompat.a(zA3 ? 1 : arrayList2.size(), zA3 ? arrayList2.size() : 1, 0));
                        }
                    }
                    CollectionInfo_androidKt.b(accessibilityNodeInfoCompat, semanticsNode);
                    Object obj24 = linkedHashMap.get(SemanticsProperties.o);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj24;
                    Object obj25 = linkedHashMap.get(SemanticsActions.d);
                    if (obj25 == null) {
                        obj25 = null;
                    }
                    AccessibilityAction accessibilityAction9 = (AccessibilityAction) obj25;
                    if (scrollAxisRange != null && accessibilityAction9 != null) {
                        Object obj26 = semanticsNode.h().f.get(SemanticsProperties.f);
                        if (obj26 == null) {
                            obj26 = null;
                        }
                        if (obj26 == null) {
                            Object obj27 = semanticsNode.h().f.get(SemanticsProperties.e);
                            if (obj27 == null) {
                                obj27 = null;
                            }
                            if (obj27 != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = true;
                        }
                        if (!z4) {
                            accessibilityNodeInfoCompat.i("android.widget.HorizontalScrollView");
                        }
                        if (((Number) scrollAxisRange.b.invoke()).floatValue() > 0.0f) {
                            accessibilityNodeInfoCompat.n(true);
                        }
                        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                            boolean zJ = AndroidComposeViewAccessibilityDelegateCompat.J(scrollAxisRange);
                            LayoutDirection layoutDirection = LayoutDirection.g;
                            if (zJ) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.j);
                                accessibilityNodeInfoCompat.b(!(layoutNode.z == layoutDirection) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.r : AccessibilityNodeInfoCompat.AccessibilityActionCompat.p);
                            }
                            if (AndroidComposeViewAccessibilityDelegateCompat.I(scrollAxisRange)) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.k);
                                accessibilityNodeInfoCompat.b(!(layoutNode.z == layoutDirection) ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.p : AccessibilityNodeInfoCompat.AccessibilityActionCompat.r);
                            }
                        }
                    }
                    Object obj28 = linkedHashMap.get(SemanticsProperties.p);
                    if (obj28 == null) {
                        obj28 = null;
                    }
                    ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) obj28;
                    if (scrollAxisRange2 == null || accessibilityAction9 == null) {
                        z2 = true;
                    } else {
                        Object obj29 = semanticsNode.h().f.get(SemanticsProperties.f);
                        if (obj29 == null) {
                            obj29 = null;
                        }
                        if (obj29 == null) {
                            Object obj30 = semanticsNode.h().f.get(SemanticsProperties.e);
                            if (obj30 == null) {
                                obj30 = null;
                            }
                            if (obj30 != null) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = true;
                        }
                        if (!z3) {
                            accessibilityNodeInfoCompat.i("android.widget.ScrollView");
                        }
                        if (((Number) scrollAxisRange2.b.invoke()).floatValue() > 0.0f) {
                            z2 = true;
                            accessibilityNodeInfoCompat.n(true);
                        } else {
                            z2 = true;
                        }
                        if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                            if (AndroidComposeViewAccessibilityDelegateCompat.J(scrollAxisRange2)) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.j);
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.q);
                            }
                            if (AndroidComposeViewAccessibilityDelegateCompat.I(scrollAxisRange2)) {
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.k);
                                accessibilityNodeInfoCompat.b(AccessibilityNodeInfoCompat.AccessibilityActionCompat.o);
                            }
                        }
                    }
                    Api29Impl.a(accessibilityNodeInfoCompat, semanticsNode);
                    Object obj31 = linkedHashMap.get(SemanticsProperties.d);
                    if (obj31 == null) {
                        obj31 = null;
                    }
                    accessibilityNodeInfo2.setPaneTitle((CharSequence) obj31);
                    if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
                        Object obj32 = linkedHashMap.get(SemanticsActions.q);
                        if (obj32 == null) {
                            obj32 = null;
                        }
                        AccessibilityAction accessibilityAction10 = (AccessibilityAction) obj32;
                        if (accessibilityAction10 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(262144, accessibilityAction10.a));
                        }
                        Object obj33 = linkedHashMap.get(SemanticsActions.r);
                        if (obj33 == null) {
                            obj33 = null;
                        }
                        AccessibilityAction accessibilityAction11 = (AccessibilityAction) obj33;
                        if (accessibilityAction11 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(524288, accessibilityAction11.a));
                        }
                        Object obj34 = linkedHashMap.get(SemanticsActions.s);
                        if (obj34 == null) {
                            obj34 = null;
                        }
                        AccessibilityAction accessibilityAction12 = (AccessibilityAction) obj34;
                        if (accessibilityAction12 != null) {
                            accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(1048576, accessibilityAction12.a));
                        }
                        SemanticsPropertyKey semanticsPropertyKey6 = SemanticsActions.u;
                        if (linkedHashMap.containsKey(semanticsPropertyKey6)) {
                            List list4 = (List) semanticsConfiguration.c(semanticsPropertyKey6);
                            if (list4.size() >= 32) {
                                j.m("Can't have more than 32 custom actions for one widget");
                                return null;
                            }
                            int i12 = 0;
                            SparseArrayCompat sparseArrayCompat2 = new SparseArrayCompat(0);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            if (sparseArrayCompat.f) {
                                SparseArrayCompatKt.a(sparseArrayCompat);
                            }
                            if (ContainerHelpersKt.a(sparseArrayCompat.i, i, sparseArrayCompat.g) >= 0 ? z2 : false) {
                                Map map = (Map) sparseArrayCompat.b(i);
                                ArrayList arrayListX = ArraysKt.X(iArr);
                                ArrayList arrayList3 = new ArrayList();
                                int size3 = list4.size();
                                while (i12 < size3) {
                                    int i13 = i12;
                                    CustomAccessibilityAction customAccessibilityAction = (CustomAccessibilityAction) list4.get(i12);
                                    map.getClass();
                                    int i14 = size3;
                                    String str2 = customAccessibilityAction.a;
                                    if (map.containsKey(str2)) {
                                        Integer num = (Integer) map.get(str2);
                                        num.getClass();
                                        sparseArrayCompat2.d(num.intValue(), str2);
                                        linkedHashMap2.put(str2, num);
                                        arrayListX.remove(num);
                                        accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(num.intValue(), str2));
                                    } else {
                                        arrayList3.add(customAccessibilityAction);
                                    }
                                    i12 = i13 + 1;
                                    size3 = i14;
                                    map = map;
                                }
                                int i15 = 0;
                                for (int size4 = arrayList3.size(); i15 < size4; size4 = size4) {
                                    CustomAccessibilityAction customAccessibilityAction2 = (CustomAccessibilityAction) arrayList3.get(i15);
                                    int iIntValue2 = ((Number) arrayListX.get(i15)).intValue();
                                    String str3 = customAccessibilityAction2.a;
                                    sparseArrayCompat2.d(iIntValue2, str3);
                                    linkedHashMap2.put(str3, Integer.valueOf(iIntValue2));
                                    accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(iIntValue2, str3));
                                    i15++;
                                }
                            } else {
                                int size5 = list4.size();
                                for (int i16 = 0; i16 < size5; i16++) {
                                    CustomAccessibilityAction customAccessibilityAction3 = (CustomAccessibilityAction) list4.get(i16);
                                    int i17 = iArr[i16];
                                    String str4 = customAccessibilityAction3.a;
                                    sparseArrayCompat2.d(i17, str4);
                                    linkedHashMap2.put(str4, Integer.valueOf(i17));
                                    accessibilityNodeInfoCompat.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(i17, str4));
                                }
                            }
                            androidComposeViewAccessibilityDelegateCompat.x.d(i, sparseArrayCompat2);
                            sparseArrayCompat.d(i, linkedHashMap2);
                        }
                    }
                    accessibilityNodeInfo2.setScreenReaderFocusable(androidComposeViewAccessibilityDelegateCompat.C(semanticsNode));
                    Integer num2 = (Integer) androidComposeViewAccessibilityDelegateCompat.K.get(Integer.valueOf(i));
                    if (num2 != null) {
                        AndroidViewHolder androidViewHolderG2 = AndroidComposeViewAccessibilityDelegateCompat_androidKt.g(androidComposeView.getAndroidViewsHandler$ui_release(), num2.intValue());
                        if (androidViewHolderG2 != null) {
                            accessibilityNodeInfo2.setTraversalBefore(androidViewHolderG2);
                        } else {
                            accessibilityNodeInfo2.setTraversalBefore(androidComposeView, num2.intValue());
                        }
                        androidComposeViewAccessibilityDelegateCompat.l(i, accessibilityNodeInfoObtain, androidComposeViewAccessibilityDelegateCompat.M, null);
                    }
                    Integer num3 = (Integer) androidComposeViewAccessibilityDelegateCompat.L.get(Integer.valueOf(i));
                    if (num3 != null && (androidViewHolderG = AndroidComposeViewAccessibilityDelegateCompat_androidKt.g(androidComposeView.getAndroidViewsHandler$ui_release(), num3.intValue())) != null) {
                        accessibilityNodeInfo2.setTraversalAfter(androidViewHolderG);
                        androidComposeViewAccessibilityDelegateCompat.l(i, accessibilityNodeInfoObtain, androidComposeViewAccessibilityDelegateCompat.N, null);
                    }
                    accessibilityNodeInfo = accessibilityNodeInfoObtain;
                }
            }
            if (androidComposeViewAccessibilityDelegateCompat.u && i == androidComposeViewAccessibilityDelegateCompat.s) {
                androidComposeViewAccessibilityDelegateCompat.t = accessibilityNodeInfo;
            }
            return accessibilityNodeInfo;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int i) {
            return createAccessibilityNodeInfo(AndroidComposeViewAccessibilityDelegateCompat.this.s);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:140:0x01f2  */
        /* JADX WARN: Code duplicated, block: B:246:0x036b  */
        /* JADX WARN: Code duplicated, block: B:248:0x036f  */
        /* JADX WARN: Code duplicated, block: B:249:0x0371  */
        /* JADX WARN: Code duplicated, block: B:252:0x0376  */
        /* JADX WARN: Code duplicated, block: B:253:0x0378  */
        /* JADX WARN: Code duplicated, block: B:256:0x037e  */
        /* JADX WARN: Code duplicated, block: B:257:0x0380  */
        /* JADX WARN: Code duplicated, block: B:260:0x0386  */
        /* JADX WARN: Code duplicated, block: B:261:0x0388  */
        /* JADX WARN: Code duplicated, block: B:264:0x038e  */
        /* JADX WARN: Code duplicated, block: B:265:0x0390  */
        /* JADX WARN: Code duplicated, block: B:268:0x0396  */
        /* JADX WARN: Code duplicated, block: B:269:0x0398  */
        /* JADX WARN: Code duplicated, block: B:276:0x03a4  */
        /* JADX WARN: Code duplicated, block: B:283:0x03b0  */
        /* JADX WARN: Code duplicated, block: B:286:0x03b5  */
        /* JADX WARN: Code duplicated, block: B:288:0x03bd  */
        /* JADX WARN: Code duplicated, block: B:291:0x03c8  */
        /* JADX WARN: Code duplicated, block: B:294:0x03cd  */
        /* JADX WARN: Code duplicated, block: B:296:0x03d1  */
        /* JADX WARN: Code duplicated, block: B:298:0x03e9  */
        /* JADX WARN: Code duplicated, block: B:301:0x0402  */
        /* JADX WARN: Code duplicated, block: B:304:0x0407  */
        /* JADX WARN: Code duplicated, block: B:306:0x040c  */
        /* JADX WARN: Code duplicated, block: B:308:0x0412  */
        /* JADX WARN: Code duplicated, block: B:311:0x0419  */
        /* JADX WARN: Code duplicated, block: B:313:0x042b  */
        /* JADX WARN: Code duplicated, block: B:315:0x043f  */
        /* JADX WARN: Code duplicated, block: B:319:0x0446  */
        /* JADX WARN: Code duplicated, block: B:321:0x0450  */
        /* JADX WARN: Code duplicated, block: B:324:0x0455 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:343:0x0487  */
        /* JADX WARN: Code duplicated, block: B:345:0x048f  */
        /* JADX WARN: Code duplicated, block: B:348:0x0494 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:351:0x049c A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:352:0x049e  */
        /* JADX WARN: Code duplicated, block: B:355:0x04a3  */
        /* JADX WARN: Code duplicated, block: B:358:0x04aa  */
        /* JADX WARN: Code duplicated, block: B:453:0x05db  */
        /* JADX WARN: Code duplicated, block: B:458:0x05f2  */
        /* JADX WARN: Code duplicated, block: B:465:0x0604  */
        /* JADX WARN: Code duplicated, block: B:467:0x0608  */
        /* JADX WARN: Code duplicated, block: B:469:0x061a  */
        /* JADX WARN: Code duplicated, block: B:471:0x061e  */
        /* JADX WARN: Code restructure failed: missing block: B:546:0x0197, code lost:
        
            r1 = null;
         */
        @Override // android.view.accessibility.AccessibilityNodeProvider
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean performAction(int r20, int r21, android.os.Bundle r22) {
            /*
                Method dump skipped, instruction units count: 1952
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.ComposeAccessibilityNodeProvider.performAction(int, int, android.os.Bundle):boolean");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class LtrBoundsComparator implements Comparator<SemanticsNode> {
        public static final LtrBoundsComparator f = new LtrBoundsComparator();

        @Override // java.util.Comparator
        public final int compare(SemanticsNode semanticsNode, SemanticsNode semanticsNode2) {
            Rect rectF = semanticsNode.f();
            Rect rectF2 = semanticsNode2.f();
            int iCompare = Float.compare(rectF.a, rectF2.a);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectF.b, rectF2.b);
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectF.d, rectF2.d);
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectF.c, rectF2.c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class PendingTextTraversedEvent {
        public final SemanticsNode a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final long f;

        public PendingTextTraversedEvent(SemanticsNode semanticsNode, int i, int i2, int i3, int i4, long j) {
            this.a = semanticsNode;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = i4;
            this.f = j;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class RtlBoundsComparator implements Comparator<SemanticsNode> {
        public static final RtlBoundsComparator f = new RtlBoundsComparator();

        @Override // java.util.Comparator
        public final int compare(SemanticsNode semanticsNode, SemanticsNode semanticsNode2) {
            Rect rectF = semanticsNode.f();
            Rect rectF2 = semanticsNode2.f();
            int iCompare = Float.compare(rectF2.c, rectF.c);
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectF.b, rectF2.b);
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectF.d, rectF2.d);
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectF2.a, rectF.a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$SemanticsNodeCopy;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class SemanticsNodeCopy {
        public final SemanticsNode a;
        public final SemanticsConfiguration b;
        public final LinkedHashSet c = new LinkedHashSet();

        public SemanticsNodeCopy(SemanticsNode semanticsNode, Map map) {
            this.a = semanticsNode;
            this.b = semanticsNode.d;
            List listG = semanticsNode.g(false, true);
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                SemanticsNode semanticsNode2 = (SemanticsNode) listG.get(i);
                if (map.containsKey(Integer.valueOf(semanticsNode2.g))) {
                    this.c.add(Integer.valueOf(semanticsNode2.g));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u000026\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002`\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator;", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Landroidx/compose/ui/geometry/Rect;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/Comparator;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class TopBottomBoundsComparator implements Comparator<Pair<? extends Rect, ? extends List<SemanticsNode>>> {
        public static final TopBottomBoundsComparator f = new TopBottomBoundsComparator();

        @Override // java.util.Comparator
        public final int compare(Pair<? extends Rect, ? extends List<SemanticsNode>> pair, Pair<? extends Rect, ? extends List<SemanticsNode>> pair2) {
            Pair<? extends Rect, ? extends List<SemanticsNode>> pair3 = pair;
            Pair<? extends Rect, ? extends List<SemanticsNode>> pair4 = pair2;
            int iCompare = Float.compare(((Rect) pair3.f).b, ((Rect) pair4.f).b);
            return iCompare != 0 ? iCompare : Float.compare(((Rect) pair3.f).d, ((Rect) pair4.f).d);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class TranslateStatus {
        public static final TranslateStatus f;
        public static final TranslateStatus g;
        public static final /* synthetic */ TranslateStatus[] h;

        static {
            TranslateStatus translateStatus = new TranslateStatus("SHOW_ORIGINAL", 0);
            f = translateStatus;
            TranslateStatus translateStatus2 = new TranslateStatus("SHOW_TRANSLATED", 1);
            g = translateStatus2;
            h = new TranslateStatus[]{translateStatus, translateStatus2};
        }

        public static TranslateStatus valueOf(String str) {
            return (TranslateStatus) Enum.valueOf(TranslateStatus.class, str);
        }

        public static TranslateStatus[] values() {
            return (TranslateStatus[]) h.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001J7\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0007¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ViewTranslationHelperMethodsS;", "", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "accessibilityDelegateCompat", "", "virtualIds", "", "supportedFormats", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "requestsCollector", "", "b", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;[J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", JsonConstants.KEY_RESPONSE, "c", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;Landroid/util/LongSparseArray;)V", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @RequiresApi
    @SourceDebugExtension
    public static final class ViewTranslationHelperMethodsS {
        public static final ViewTranslationHelperMethodsS a = new ViewTranslationHelperMethodsS();

        public static void a(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, final LongSparseArray longSparseArray) {
            TranslationResponseValue value;
            CharSequence text;
            SemanticsNode semanticsNode;
            Function1 function1;
            LongIterator longIterator = new LongIterator() { // from class: androidx.core.util.LongSparseArrayKt$keyIterator$1
                public int f;

                @Override // java.util.Iterator
                public final boolean hasNext() {
                    return this.f < longSparseArray.size();
                }

                @Override // kotlin.collections.LongIterator
                public final long nextLong() {
                    int i = this.f;
                    this.f = i + 1;
                    return longSparseArray.keyAt(i);
                }
            };
            while (longIterator.hasNext()) {
                long jNextLong = longIterator.nextLong();
                ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jNextLong);
                if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null) {
                    int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.V;
                    SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.v().get(Integer.valueOf((int) jNextLong));
                    if (semanticsNodeWithAdjustedBounds != null && (semanticsNode = semanticsNodeWithAdjustedBounds.a) != null) {
                        Object obj = semanticsNode.d.f.get(SemanticsActions.i);
                        if (obj == null) {
                            obj = null;
                        }
                        AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
                        if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.b) != null) {
                        }
                    }
                }
            }
        }

        @DoNotInline
        @RequiresApi
        public final void b(@NotNull AndroidComposeViewAccessibilityDelegateCompat accessibilityDelegateCompat, @NotNull long[] virtualIds, @NotNull int[] supportedFormats, @NotNull Consumer<ViewTranslationRequest> requestsCollector) {
            SemanticsNode semanticsNode;
            for (long j : virtualIds) {
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.V;
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) accessibilityDelegateCompat.v().get(Integer.valueOf((int) j));
                if (semanticsNodeWithAdjustedBounds != null && (semanticsNode = semanticsNodeWithAdjustedBounds.a) != null) {
                    ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(accessibilityDelegateCompat.i.getAutofillId(), semanticsNode.g);
                    Object obj = semanticsNode.d.f.get(SemanticsProperties.u);
                    if (obj == null) {
                        obj = null;
                    }
                    List list = (List) obj;
                    String strA = list != null ? ListUtilsKt.a(list, "\n", null, 62) : null;
                    if (strA != null) {
                        builder.setValue("android:text", TranslationRequestValue.forText(new AnnotatedString(6, strA, null)));
                        requestsCollector.accept(builder.build());
                    }
                }
            }
        }

        @DoNotInline
        @RequiresApi
        public final void c(@NotNull final AndroidComposeViewAccessibilityDelegateCompat accessibilityDelegateCompat, @NotNull final LongSparseArray<ViewTranslationResponse> response) {
            if (Intrinsics.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
                a(accessibilityDelegateCompat, response);
            } else {
                accessibilityDelegateCompat.i.post(new Runnable() { // from class: androidx.compose.ui.platform.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidComposeViewAccessibilityDelegateCompat.ViewTranslationHelperMethodsS.a(accessibilityDelegateCompat, response);
                    }
                });
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [q0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [r0] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.platform.b] */
    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.i = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        systemService.getClass();
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) systemService;
        this.l = accessibilityManager;
        this.m = new android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener() { // from class: q0
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f;
                androidComposeViewAccessibilityDelegateCompat.o = z ? androidComposeViewAccessibilityDelegateCompat.l.getEnabledAccessibilityServiceList(-1) : EmptyList.f;
            }
        };
        this.n = new android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener() { // from class: r0
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f;
                androidComposeViewAccessibilityDelegateCompat.o = androidComposeViewAccessibilityDelegateCompat.l.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.o = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.p = TranslateStatus.f;
        this.q = new Handler(Looper.getMainLooper());
        this.r = new AccessibilityNodeProviderCompat(new ComposeAccessibilityNodeProvider());
        this.s = Integer.MIN_VALUE;
        this.v = new HashMap();
        this.w = new HashMap();
        this.x = new SparseArrayCompat(0);
        this.y = new SparseArrayCompat(0);
        this.z = -1;
        this.B = new ArraySet(0);
        this.C = ChannelKt.a(1, 6, null);
        this.D = true;
        this.F = new ArrayMap(0);
        this.G = new ArraySet(0);
        this.I = EmptyMap.f;
        this.J = new ArraySet(0);
        this.K = new HashMap();
        this.L = new HashMap();
        this.M = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.N = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.O = new URLSpanCache();
        this.P = new LinkedHashMap();
        this.Q = new SemanticsNodeCopy(androidComposeView.getSemanticsOwner().a(), EmptyMap.f);
        androidComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                android.view.accessibility.AccessibilityManager accessibilityManager2 = androidComposeViewAccessibilityDelegateCompat.l;
                accessibilityManager2.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.m);
                accessibilityManager2.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.n);
                ViewCompatShims.c(view);
                androidComposeViewAccessibilityDelegateCompat.E = ViewCompatShims.b(view);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                androidComposeViewAccessibilityDelegateCompat.q.removeCallbacks(androidComposeViewAccessibilityDelegateCompat.S);
                android.view.accessibility.AccessibilityManager accessibilityManager2 = androidComposeViewAccessibilityDelegateCompat.l;
                accessibilityManager2.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat.m);
                accessibilityManager2.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.n);
                androidComposeViewAccessibilityDelegateCompat.E = null;
            }
        });
        this.S = new Runnable() { // from class: androidx.compose.ui.platform.b
            /* JADX WARN: Code duplicated, block: B:101:0x01e9  */
            /* JADX WARN: Code duplicated, block: B:103:0x01f8  */
            /* JADX WARN: Code duplicated, block: B:104:0x01fe  */
            /* JADX WARN: Code duplicated, block: B:106:0x0206  */
            /* JADX WARN: Code duplicated, block: B:107:0x0208  */
            /* JADX WARN: Code duplicated, block: B:109:0x0210 A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:110:0x0223  */
            /* JADX WARN: Code duplicated, block: B:115:0x0249  */
            /* JADX WARN: Code duplicated, block: B:117:0x0257  */
            /* JADX WARN: Code duplicated, block: B:120:0x025c  */
            /* JADX WARN: Code duplicated, block: B:121:0x025e  */
            /* JADX WARN: Code duplicated, block: B:125:0x0265  */
            /* JADX WARN: Code duplicated, block: B:127:0x0271  */
            /* JADX WARN: Code duplicated, block: B:130:0x027a  */
            /* JADX WARN: Code duplicated, block: B:132:0x0298  */
            /* JADX WARN: Code duplicated, block: B:135:0x02a4  */
            /* JADX WARN: Code duplicated, block: B:136:0x02a9  */
            /* JADX WARN: Code duplicated, block: B:139:0x02b6  */
            /* JADX WARN: Code duplicated, block: B:142:0x02bb  */
            /* JADX WARN: Code duplicated, block: B:143:0x02c0  */
            /* JADX WARN: Code duplicated, block: B:145:0x02c3  */
            /* JADX WARN: Code duplicated, block: B:147:0x02c8  */
            /* JADX WARN: Code duplicated, block: B:151:0x02e1  */
            /* JADX WARN: Code duplicated, block: B:152:0x02f0  */
            /* JADX WARN: Code duplicated, block: B:153:0x0306  */
            /* JADX WARN: Code duplicated, block: B:155:0x0313  */
            /* JADX WARN: Code duplicated, block: B:156:0x0328  */
            /* JADX WARN: Code duplicated, block: B:158:0x0332  */
            /* JADX WARN: Code duplicated, block: B:160:0x033a  */
            /* JADX WARN: Code duplicated, block: B:162:0x0340  */
            /* JADX WARN: Code duplicated, block: B:166:0x0346  */
            /* JADX WARN: Code duplicated, block: B:169:0x034e  */
            /* JADX WARN: Code duplicated, block: B:173:0x0354  */
            /* JADX WARN: Code duplicated, block: B:176:0x0364  */
            /* JADX WARN: Code duplicated, block: B:178:0x036b  */
            /* JADX WARN: Code duplicated, block: B:182:0x0372  */
            /* JADX WARN: Code duplicated, block: B:185:0x037f A[LOOP:2: B:180:0x036e->B:185:0x037f, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:190:0x038d  */
            /* JADX WARN: Code duplicated, block: B:193:0x03a1 A[LOOP:3: B:188:0x0389->B:193:0x03a1, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:197:0x03b8  */
            /* JADX WARN: Code duplicated, block: B:199:0x03c6  */
            /* JADX WARN: Code duplicated, block: B:202:0x03d4  */
            /* JADX WARN: Code duplicated, block: B:205:0x03df  */
            /* JADX WARN: Code duplicated, block: B:207:0x03ed  */
            /* JADX WARN: Code duplicated, block: B:210:0x03fc  */
            /* JADX WARN: Code duplicated, block: B:212:0x0400 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:215:0x042c A[ADDED_TO_REGION, REMOVE] */
            /* JADX WARN: Code duplicated, block: B:219:0x0454 A[ADDED_TO_REGION] */
            /* JADX WARN: Code duplicated, block: B:226:0x047d  */
            /* JADX WARN: Code duplicated, block: B:227:0x0499  */
            /* JADX WARN: Code duplicated, block: B:229:0x04b1  */
            /* JADX WARN: Code duplicated, block: B:231:0x04b7  */
            /* JADX WARN: Code duplicated, block: B:234:0x04bc  */
            /* JADX WARN: Code duplicated, block: B:239:0x04f9  */
            /* JADX WARN: Code duplicated, block: B:241:0x0501  */
            /* JADX WARN: Code duplicated, block: B:242:0x0503  */
            /* JADX WARN: Code duplicated, block: B:244:0x050b  */
            /* JADX WARN: Code duplicated, block: B:246:0x0517  */
            /* JADX WARN: Code duplicated, block: B:249:0x052a A[LOOP:4: B:245:0x0515->B:249:0x052a, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:253:0x053b  */
            /* JADX WARN: Code duplicated, block: B:256:0x0548  */
            /* JADX WARN: Code duplicated, block: B:260:0x0557  */
            /* JADX WARN: Code duplicated, block: B:261:0x0567  */
            /* JADX WARN: Code duplicated, block: B:263:0x0573  */
            /* JADX WARN: Code duplicated, block: B:265:0x0582  */
            /* JADX WARN: Code duplicated, block: B:266:0x0590  */
            /* JADX WARN: Code duplicated, block: B:268:0x059c  */
            /* JADX WARN: Code duplicated, block: B:270:0x05a4  */
            /* JADX WARN: Code duplicated, block: B:272:0x05b0  */
            /* JADX WARN: Code duplicated, block: B:275:0x05b5  */
            /* JADX WARN: Code duplicated, block: B:277:0x05c1 A[LOOP:5: B:276:0x05bf->B:277:0x05c1, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:280:0x05df A[LOOP:6: B:279:0x05dd->B:280:0x05df, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:283:0x05f3  */
            /* JADX WARN: Code duplicated, block: B:286:0x05fa  */
            /* JADX WARN: Code duplicated, block: B:290:0x0613  */
            /* JADX WARN: Code duplicated, block: B:292:0x0619  */
            /* JADX WARN: Code duplicated, block: B:293:0x0627  */
            /* JADX WARN: Code duplicated, block: B:295:0x062f  */
            /* JADX WARN: Code duplicated, block: B:297:0x0644  */
            /* JADX WARN: Code duplicated, block: B:300:0x0648  */
            /* JADX WARN: Code duplicated, block: B:303:0x064d  */
            /* JADX WARN: Code duplicated, block: B:306:0x065c  */
            /* JADX WARN: Code duplicated, block: B:313:0x0669  */
            /* JADX WARN: Code duplicated, block: B:370:0x01d0 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:377:0x0386 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:378:0x0388 A[EDGE_INSN: B:378:0x0388->B:187:0x0388 BREAK  A[LOOP:2: B:180:0x036e->B:185:0x037f], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:379:0x03a4 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:380:0x03a6 A[EDGE_INSN: B:380:0x03a6->B:195:0x03a6 BREAK  A[LOOP:3: B:188:0x0389->B:193:0x03a1], SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:381:0x052f A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:382:0x0523 A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:63:0x014b  */
            /* JADX WARN: Code duplicated, block: B:65:0x015b  */
            /* JADX WARN: Code duplicated, block: B:68:0x0162  */
            /* JADX WARN: Code duplicated, block: B:71:0x0170  */
            /* JADX WARN: Code duplicated, block: B:73:0x017e  */
            /* JADX WARN: Code duplicated, block: B:75:0x0184  */
            /* JADX WARN: Code duplicated, block: B:78:0x0189  */
            /* JADX WARN: Code duplicated, block: B:79:0x0190  */
            /* JADX WARN: Code duplicated, block: B:82:0x0197  */
            /* JADX WARN: Code duplicated, block: B:85:0x019c  */
            /* JADX WARN: Code duplicated, block: B:86:0x01a3  */
            /* JADX WARN: Code duplicated, block: B:89:0x01aa  */
            /* JADX WARN: Code duplicated, block: B:91:0x01b2  */
            /* JADX WARN: Code duplicated, block: B:92:0x01b7  */
            /* JADX WARN: Code duplicated, block: B:94:0x01c2  */
            /* JADX WARN: Code duplicated, block: B:98:0x01d4  */
            /* JADX WARN: Code duplicated, block: B:99:0x01dd  */
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                boolean z;
                LinkedHashMap linkedHashMap;
                ScrollObservationScope scrollObservationScope;
                boolean z2;
                SemanticsPropertyKey<?> key;
                SemanticsPropertyKey semanticsPropertyKey;
                ArrayList arrayList;
                SemanticsPropertyKey semanticsPropertyKey2;
                boolean zA;
                SemanticsPropertyKey semanticsPropertyKey3;
                int i;
                LayoutNode layoutNode;
                SemanticsPropertyKey semanticsPropertyKey4;
                String str2;
                SemanticsPropertyKey semanticsPropertyKey5;
                boolean zA2;
                SemanticsPropertyKey semanticsPropertyKey6;
                AccessibilityAction accessibilityAction;
                Object obj;
                boolean z3;
                Function function;
                List list;
                Object obj2;
                List list2;
                LinkedHashSet linkedHashSet;
                int size;
                int i2;
                LinkedHashSet linkedHashSet2;
                int size2;
                int i3;
                Object value;
                int i4;
                int size3;
                int i5;
                ScrollObservationScope scrollObservationScope2;
                Object obj3;
                Object obj4;
                Object obj5;
                AnnotatedString annotatedString;
                String str3;
                Object obj6;
                CharSequence charSequence;
                Object obj7;
                CharSequence charSequence2;
                CharSequence charSequenceW;
                int length;
                int length2;
                int i6;
                int i7;
                Integer num;
                int i8;
                int i9;
                SemanticsConfiguration semanticsConfiguration;
                SemanticsPropertyKey semanticsPropertyKey7;
                boolean z4;
                boolean z5;
                char c;
                char c2;
                AccessibilityEvent accessibilityEventQ;
                SemanticsConfiguration semanticsConfigurationH;
                SemanticsPropertyKey semanticsPropertyKey8;
                SemanticsConfiguration semanticsConfigurationH2;
                SemanticsPropertyKey semanticsPropertyKey9;
                Object obj8;
                Role role;
                boolean z6;
                Object obj9;
                AccessibilityEvent accessibilityEventP;
                Object obj10;
                List list3;
                String strA;
                Object obj11;
                List list4;
                String strA2;
                String str4;
                Object obj12;
                List list5;
                AnnotatedString annotatedString2;
                Object obj13;
                List list6;
                AnnotatedString annotatedString3;
                String strValueOf;
                ContentCaptureSessionCompat contentCaptureSessionCompat;
                AutofillId autofillIdA;
                Object value2;
                Object obj14;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.f;
                AndroidComposeView androidComposeView2 = androidComposeViewAccessibilityDelegateCompat.i;
                androidComposeView2.a(true);
                LinkedHashMap linkedHashMap2 = androidComposeViewAccessibilityDelegateCompat.P;
                if (androidComposeViewAccessibilityDelegateCompat.B()) {
                    androidComposeViewAccessibilityDelegateCompat.L(androidComposeView2.getSemanticsOwner().a(), androidComposeViewAccessibilityDelegateCompat.Q);
                }
                if (androidComposeViewAccessibilityDelegateCompat.E != null) {
                    androidComposeViewAccessibilityDelegateCompat.M(androidComposeView2.getSemanticsOwner().a(), androidComposeViewAccessibilityDelegateCompat.Q);
                }
                Map mapV = androidComposeViewAccessibilityDelegateCompat.v();
                Integer num2 = 64;
                Integer num3 = 0;
                ArrayList arrayList2 = androidComposeViewAccessibilityDelegateCompat.T;
                ArrayList arrayList3 = new ArrayList(arrayList2);
                arrayList2.clear();
                Iterator it = mapV.keySet().iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy semanticsNodeCopy = (AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy) linkedHashMap2.get(Integer.valueOf(iIntValue));
                    SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) mapV.get(Integer.valueOf(iIntValue));
                    SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.a : null;
                    if (semanticsNode == null) {
                        j.m("no value for specified key");
                        return;
                    }
                    LayoutNode layoutNode2 = semanticsNode.c;
                    int i10 = semanticsNode.g;
                    SemanticsConfiguration semanticsConfiguration2 = semanticsNode.d;
                    LinkedHashMap linkedHashMap3 = semanticsConfiguration2.f;
                    if (semanticsNodeCopy != null) {
                        Iterator it2 = it;
                        SemanticsNode semanticsNode2 = semanticsNodeCopy.a;
                        SemanticsConfiguration semanticsConfiguration3 = semanticsNodeCopy.b;
                        AndroidComposeView androidComposeView3 = androidComposeView2;
                        LinkedHashMap linkedHashMap4 = semanticsConfiguration3.f;
                        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it3 = semanticsConfiguration2.iterator();
                        boolean z7 = false;
                        while (true) {
                            semanticsConfiguration3 = semanticsConfiguration3;
                            if (!it3.hasNext()) {
                                SemanticsNode semanticsNode3 = semanticsNode;
                                LinkedHashMap linkedHashMap5 = linkedHashMap2;
                                Map map = mapV;
                                Integer num4 = num2;
                                ArrayList arrayList4 = arrayList3;
                                ArrayList arrayList5 = arrayList2;
                                int i11 = iIntValue;
                                Integer num5 = num3;
                                if (!z7) {
                                    Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it4 = semanticsConfiguration3.iterator();
                                    while (true) {
                                        if (it4.hasNext()) {
                                            if (!semanticsNode3.h().f.containsKey(it4.next().getKey())) {
                                                z = true;
                                                break;
                                            }
                                        } else {
                                            z = false;
                                            break;
                                        }
                                    }
                                    z7 = z;
                                }
                                if (z7) {
                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(i11), 2048, num5, 8);
                                }
                                num2 = num4;
                                num3 = num5;
                                it = it2;
                                androidComposeView2 = androidComposeView3;
                                mapV = map;
                                linkedHashMap2 = linkedHashMap5;
                                arrayList3 = arrayList4;
                                arrayList2 = arrayList5;
                                break;
                            }
                            Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object> next = it3.next();
                            SemanticsPropertyKey<?> key2 = next.getKey();
                            mapV = mapV;
                            SemanticsPropertyKey semanticsPropertyKey10 = SemanticsProperties.o;
                            if (Intrinsics.a(key2, semanticsPropertyKey10)) {
                                linkedHashMap = linkedHashMap2;
                            } else {
                                linkedHashMap = linkedHashMap2;
                                if (!Intrinsics.a(next.getKey(), SemanticsProperties.p)) {
                                    z2 = false;
                                }
                                if (z2) {
                                    key = next.getKey();
                                    semanticsPropertyKey = SemanticsProperties.u;
                                    if (Intrinsics.a(key, semanticsPropertyKey)) {
                                        obj12 = linkedHashMap4.get(semanticsPropertyKey);
                                        if (obj12 == null) {
                                            obj12 = null;
                                        }
                                        list5 = (List) obj12;
                                        if (list5 != null) {
                                            annotatedString2 = (AnnotatedString) CollectionsKt.y(list5);
                                        } else {
                                            annotatedString2 = null;
                                        }
                                        obj13 = linkedHashMap3.get(semanticsPropertyKey);
                                        if (obj13 == null) {
                                            obj13 = null;
                                        }
                                        list6 = (List) obj13;
                                        if (list6 != null) {
                                            annotatedString3 = (AnnotatedString) CollectionsKt.y(list6);
                                        } else {
                                            annotatedString3 = null;
                                        }
                                        if (Intrinsics.a(annotatedString2, annotatedString3)) {
                                            arrayList = arrayList2;
                                            i = i10;
                                            num2 = num2;
                                            i10 = i;
                                            semanticsNode2 = semanticsNode2;
                                            num3 = num3;
                                            arrayList3 = arrayList3;
                                        } else {
                                            strValueOf = String.valueOf(annotatedString3);
                                            contentCaptureSessionCompat = androidComposeViewAccessibilityDelegateCompat.E;
                                            if (contentCaptureSessionCompat == null) {
                                                arrayList3 = arrayList3;
                                                arrayList = arrayList2;
                                            } else {
                                                arrayList3 = arrayList3;
                                                arrayList = arrayList2;
                                                autofillIdA = contentCaptureSessionCompat.a(i10);
                                                if (autofillIdA != null) {
                                                    j.m("Invalid content capture ID");
                                                    return;
                                                }
                                                contentCaptureSessionCompat.c(autofillIdA, strValueOf);
                                            }
                                        }
                                    } else {
                                        arrayList3 = arrayList3;
                                        arrayList = arrayList2;
                                        semanticsPropertyKey2 = SemanticsProperties.d;
                                        if (Intrinsics.a(key, semanticsPropertyKey2)) {
                                            Object value3 = next.getValue();
                                            value3.getClass();
                                            str4 = (String) value3;
                                            if (linkedHashMap4.containsKey(semanticsPropertyKey2)) {
                                                androidComposeViewAccessibilityDelegateCompat.Q(str4, iIntValue, 8);
                                            }
                                        } else {
                                            if (Intrinsics.a(key, SemanticsProperties.b)) {
                                                zA = true;
                                            } else {
                                                zA = Intrinsics.a(key, SemanticsProperties.B);
                                            }
                                            if (zA) {
                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                            } else {
                                                semanticsPropertyKey3 = SemanticsProperties.A;
                                                i = i10;
                                                if (Intrinsics.a(key, semanticsPropertyKey3)) {
                                                    obj8 = semanticsNode.h().f.get(SemanticsProperties.s);
                                                    if (obj8 == null) {
                                                        obj8 = null;
                                                    }
                                                    role = (Role) obj8;
                                                    if (role == null) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = true;
                                                    }
                                                    if (z6) {
                                                        obj9 = semanticsNode.h().f.get(semanticsPropertyKey3);
                                                        if (obj9 == null) {
                                                            obj9 = null;
                                                        }
                                                        if (Intrinsics.a(obj9, Boolean.TRUE)) {
                                                            accessibilityEventP = androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 4);
                                                            SemanticsNode semanticsNode4 = new SemanticsNode(semanticsNode.a, true, layoutNode2, semanticsConfiguration2);
                                                            obj10 = semanticsNode4.h().f.get(SemanticsProperties.a);
                                                            if (obj10 == null) {
                                                                obj10 = null;
                                                            }
                                                            list3 = (List) obj10;
                                                            layoutNode = layoutNode2;
                                                            if (list3 != null) {
                                                                strA = ListUtilsKt.a(list3, ",", null, 62);
                                                            } else {
                                                                strA = null;
                                                            }
                                                            obj11 = semanticsNode4.h().f.get(semanticsPropertyKey);
                                                            if (obj11 == null) {
                                                                obj11 = null;
                                                            }
                                                            list4 = (List) obj11;
                                                            if (list4 != null) {
                                                                strA2 = ListUtilsKt.a(list4, ",", null, 62);
                                                            } else {
                                                                strA2 = null;
                                                            }
                                                            if (strA != null) {
                                                                accessibilityEventP.setContentDescription(strA);
                                                            }
                                                            if (strA2 != null) {
                                                                accessibilityEventP.getText().add(strA2);
                                                            }
                                                            androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventP);
                                                        } else {
                                                            layoutNode = layoutNode2;
                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                        }
                                                    } else {
                                                        layoutNode = layoutNode2;
                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                    }
                                                } else {
                                                    layoutNode = layoutNode2;
                                                    if (Intrinsics.a(key, SemanticsProperties.a)) {
                                                        int iK = androidComposeViewAccessibilityDelegateCompat.K(iIntValue);
                                                        Object value4 = next.getValue();
                                                        value4.getClass();
                                                        androidComposeViewAccessibilityDelegateCompat.O(iK, 2048, 4, (List) value4);
                                                    } else {
                                                        semanticsPropertyKey4 = SemanticsProperties.x;
                                                        str2 = "";
                                                        if (Intrinsics.a(key, semanticsPropertyKey4)) {
                                                            if (linkedHashMap3.containsKey(SemanticsActions.h)) {
                                                                obj6 = linkedHashMap4.get(semanticsPropertyKey4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (AnnotatedString) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                obj7 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                charSequence2 = (AnnotatedString) obj7;
                                                                if (charSequence2 == null) {
                                                                    charSequence2 = "";
                                                                }
                                                                charSequenceW = AndroidComposeViewAccessibilityDelegateCompat.W(charSequence2);
                                                                length = charSequence.length();
                                                                length2 = charSequence2.length();
                                                                if (length > length2) {
                                                                    i6 = length2;
                                                                } else {
                                                                    i6 = length;
                                                                }
                                                                i7 = 0;
                                                                while (true) {
                                                                    num = num3;
                                                                    if (i7 < i6) {
                                                                        semanticsNode = semanticsNode;
                                                                        break;
                                                                    }
                                                                    semanticsNode = semanticsNode;
                                                                    if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i7++;
                                                                        num3 = num;
                                                                        semanticsNode = semanticsNode;
                                                                    }
                                                                }
                                                                i8 = 0;
                                                                while (true) {
                                                                    if (i8 < i6 - i7) {
                                                                        i9 = i8;
                                                                        break;
                                                                    }
                                                                    i9 = i8;
                                                                    if (charSequence.charAt((length - 1) - i8) != charSequence2.charAt((length2 - 1) - i9)) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i8 = i9 + 1;
                                                                }
                                                                int i12 = (length - i9) - i7;
                                                                int i13 = (length2 - i9) - i7;
                                                                semanticsConfiguration = semanticsNode2.d;
                                                                semanticsPropertyKey7 = SemanticsActions.h;
                                                                if (semanticsConfiguration.f.containsKey(semanticsPropertyKey7)) {
                                                                    semanticsConfigurationH2 = semanticsNode2.h();
                                                                    semanticsPropertyKey9 = SemanticsProperties.C;
                                                                    if (semanticsConfigurationH2.f.containsKey(semanticsPropertyKey9)) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (semanticsNode2.d.f.containsKey(semanticsPropertyKey7)) {
                                                                    semanticsConfigurationH = semanticsNode2.h();
                                                                    semanticsPropertyKey8 = SemanticsProperties.C;
                                                                    if (semanticsConfigurationH.f.containsKey(semanticsPropertyKey8)) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z4) {
                                                                    c = 16;
                                                                } else {
                                                                    c = 16;
                                                                }
                                                                c2 = ' ';
                                                                num3 = num;
                                                                accessibilityEventQ = androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), num3, num, Integer.valueOf(length2), charSequenceW);
                                                                accessibilityEventQ.setClassName("android.widget.EditText");
                                                                androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                                if (z4) {
                                                                }
                                                                long j = ((TextRange) semanticsConfiguration2.c(SemanticsProperties.y)).a;
                                                                accessibilityEventQ.setFromIndex((int) (j >> c2));
                                                                accessibilityEventQ.setToIndex((int) (j & 4294967295L));
                                                                androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                            } else {
                                                                iIntValue = iIntValue;
                                                                semanticsNode = semanticsNode;
                                                                i = i;
                                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, 2, 8);
                                                            }
                                                            num3 = num3;
                                                        } else {
                                                            iIntValue = iIntValue;
                                                            semanticsNode = semanticsNode;
                                                            num2 = num2;
                                                            i = i;
                                                            semanticsPropertyKey5 = SemanticsProperties.y;
                                                            if (Intrinsics.a(key, semanticsPropertyKey5)) {
                                                                obj5 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                annotatedString = (AnnotatedString) obj5;
                                                                if (annotatedString != null) {
                                                                    str2 = str3;
                                                                }
                                                                long j2 = ((TextRange) semanticsConfiguration2.c(semanticsPropertyKey5)).a;
                                                                num3 = num3;
                                                                androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), Integer.valueOf((int) (j2 >> 32)), Integer.valueOf((int) (j2 & 4294967295L)), Integer.valueOf(str2.length()), AndroidComposeViewAccessibilityDelegateCompat.W(str2)));
                                                                androidComposeViewAccessibilityDelegateCompat.R(i);
                                                            } else {
                                                                num3 = num3;
                                                                semanticsNode2 = semanticsNode2;
                                                                if (Intrinsics.a(key, semanticsPropertyKey10)) {
                                                                    zA2 = true;
                                                                } else {
                                                                    zA2 = Intrinsics.a(key, SemanticsProperties.p);
                                                                }
                                                                if (zA2) {
                                                                    layoutNode2 = layoutNode;
                                                                    androidComposeViewAccessibilityDelegateCompat.E(layoutNode2);
                                                                    size3 = arrayList.size();
                                                                    i5 = 0;
                                                                    while (true) {
                                                                        if (i5 < size3) {
                                                                            arrayList = arrayList;
                                                                            scrollObservationScope2 = null;
                                                                            break;
                                                                        }
                                                                        arrayList = arrayList;
                                                                        if (((ScrollObservationScope) arrayList.get(i5)).f == iIntValue) {
                                                                            scrollObservationScope2 = (ScrollObservationScope) arrayList.get(i5);
                                                                            break;
                                                                        } else {
                                                                            i5++;
                                                                            arrayList = arrayList;
                                                                        }
                                                                    }
                                                                    scrollObservationScope2.getClass();
                                                                    obj3 = linkedHashMap3.get(semanticsPropertyKey10);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    scrollObservationScope2.j = (ScrollAxisRange) obj3;
                                                                    obj4 = linkedHashMap3.get(SemanticsProperties.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    scrollObservationScope2.k = (ScrollAxisRange) obj4;
                                                                    if (scrollObservationScope2.g.contains(scrollObservationScope2)) {
                                                                        androidComposeView3.getSnapshotObserver().b(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat.U, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat));
                                                                    }
                                                                } else {
                                                                    arrayList = arrayList;
                                                                    layoutNode2 = layoutNode;
                                                                    if (Intrinsics.a(key, SemanticsProperties.k)) {
                                                                        value = next.getValue();
                                                                        value.getClass();
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i4 = 8;
                                                                            androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(i), 8));
                                                                        } else {
                                                                            i4 = 8;
                                                                        }
                                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(i), 2048, num3, i4);
                                                                    } else {
                                                                        semanticsPropertyKey6 = SemanticsActions.u;
                                                                        if (Intrinsics.a(key, semanticsPropertyKey6)) {
                                                                            list = (List) semanticsConfiguration2.c(semanticsPropertyKey6);
                                                                            obj2 = linkedHashMap4.get(semanticsPropertyKey6);
                                                                            if (obj2 == null) {
                                                                                obj2 = null;
                                                                            }
                                                                            list2 = (List) obj2;
                                                                            if (list2 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                size = list.size();
                                                                                for (i2 = 0; i2 < size; i2++) {
                                                                                    linkedHashSet.add(((CustomAccessibilityAction) list.get(i2)).a);
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                size2 = list2.size();
                                                                                for (i3 = 0; i3 < size2; i3++) {
                                                                                    linkedHashSet2.add(((CustomAccessibilityAction) list2.get(i3)).a);
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z7 = true;
                                                                            } else if (!list.isEmpty()) {
                                                                                num2 = num2;
                                                                                i10 = i;
                                                                                semanticsNode2 = semanticsNode2;
                                                                                num3 = num3;
                                                                                arrayList3 = arrayList3;
                                                                                z7 = true;
                                                                            }
                                                                        } else {
                                                                            if (next.getValue() instanceof AccessibilityAction) {
                                                                                Object value5 = next.getValue();
                                                                                value5.getClass();
                                                                                accessibilityAction = (AccessibilityAction) value5;
                                                                                obj = linkedHashMap4.get(next.getKey());
                                                                                if (obj == null) {
                                                                                    obj = null;
                                                                                }
                                                                                if (accessibilityAction != obj) {
                                                                                    if (obj instanceof AccessibilityAction) {
                                                                                        String str5 = accessibilityAction.a;
                                                                                        AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj;
                                                                                        Function function2 = accessibilityAction2.b;
                                                                                        if (Intrinsics.a(str5, accessibilityAction2.a)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z3) {
                                                                                    z7 = false;
                                                                                }
                                                                            }
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                }
                                                                num2 = num2;
                                                                i10 = i;
                                                                semanticsNode2 = semanticsNode2;
                                                                num3 = num3;
                                                                arrayList3 = arrayList3;
                                                            }
                                                        }
                                                        layoutNode2 = layoutNode;
                                                        num2 = num2;
                                                        i10 = i;
                                                        semanticsNode2 = semanticsNode2;
                                                        num3 = num3;
                                                        arrayList3 = arrayList3;
                                                    }
                                                }
                                                iIntValue = iIntValue;
                                                num3 = num3;
                                                semanticsNode = semanticsNode;
                                                num2 = num2;
                                                semanticsNode2 = semanticsNode2;
                                                i = i;
                                                layoutNode2 = layoutNode;
                                                num2 = num2;
                                                i10 = i;
                                                semanticsNode2 = semanticsNode2;
                                                num3 = num3;
                                                arrayList3 = arrayList3;
                                            }
                                        }
                                    }
                                    iIntValue = iIntValue;
                                    semanticsNode = semanticsNode;
                                    num2 = num2;
                                    layoutNode2 = layoutNode2;
                                    arrayList = arrayList;
                                    i = i10;
                                    num2 = num2;
                                    i10 = i;
                                    semanticsNode2 = semanticsNode2;
                                    num3 = num3;
                                    arrayList3 = arrayList3;
                                } else {
                                    value2 = next.getValue();
                                    obj14 = linkedHashMap4.get(next.getKey());
                                    if (obj14 == null) {
                                        obj14 = null;
                                    }
                                    if (Intrinsics.a(value2, obj14)) {
                                        key = next.getKey();
                                        semanticsPropertyKey = SemanticsProperties.u;
                                        if (Intrinsics.a(key, semanticsPropertyKey)) {
                                            obj12 = linkedHashMap4.get(semanticsPropertyKey);
                                            if (obj12 == null) {
                                                obj12 = null;
                                            }
                                            list5 = (List) obj12;
                                            if (list5 != null) {
                                                annotatedString2 = (AnnotatedString) CollectionsKt.y(list5);
                                            } else {
                                                annotatedString2 = null;
                                            }
                                            obj13 = linkedHashMap3.get(semanticsPropertyKey);
                                            if (obj13 == null) {
                                                obj13 = null;
                                            }
                                            list6 = (List) obj13;
                                            if (list6 != null) {
                                                annotatedString3 = (AnnotatedString) CollectionsKt.y(list6);
                                            } else {
                                                annotatedString3 = null;
                                            }
                                            if (Intrinsics.a(annotatedString2, annotatedString3)) {
                                                strValueOf = String.valueOf(annotatedString3);
                                                contentCaptureSessionCompat = androidComposeViewAccessibilityDelegateCompat.E;
                                                if (contentCaptureSessionCompat == null) {
                                                    arrayList3 = arrayList3;
                                                    arrayList = arrayList2;
                                                } else {
                                                    arrayList3 = arrayList3;
                                                    arrayList = arrayList2;
                                                    autofillIdA = contentCaptureSessionCompat.a(i10);
                                                    if (autofillIdA != null) {
                                                        j.m("Invalid content capture ID");
                                                        return;
                                                    }
                                                    contentCaptureSessionCompat.c(autofillIdA, strValueOf);
                                                }
                                            }
                                        } else {
                                            arrayList3 = arrayList3;
                                            arrayList = arrayList2;
                                            semanticsPropertyKey2 = SemanticsProperties.d;
                                            if (Intrinsics.a(key, semanticsPropertyKey2)) {
                                                Object value6 = next.getValue();
                                                value6.getClass();
                                                str4 = (String) value6;
                                                if (linkedHashMap4.containsKey(semanticsPropertyKey2)) {
                                                    androidComposeViewAccessibilityDelegateCompat.Q(str4, iIntValue, 8);
                                                }
                                            } else {
                                                if (Intrinsics.a(key, SemanticsProperties.b)) {
                                                    zA = true;
                                                } else {
                                                    zA = Intrinsics.a(key, SemanticsProperties.B);
                                                }
                                                if (zA && !Intrinsics.a(key, SemanticsProperties.c)) {
                                                    semanticsPropertyKey3 = SemanticsProperties.A;
                                                    i = i10;
                                                    if (Intrinsics.a(key, semanticsPropertyKey3)) {
                                                        obj8 = semanticsNode.h().f.get(SemanticsProperties.s);
                                                        if (obj8 == null) {
                                                            obj8 = null;
                                                        }
                                                        role = (Role) obj8;
                                                        if (role == null && role.a == 4) {
                                                            z6 = true;
                                                        } else {
                                                            z6 = false;
                                                        }
                                                        if (z6) {
                                                            obj9 = semanticsNode.h().f.get(semanticsPropertyKey3);
                                                            if (obj9 == null) {
                                                                obj9 = null;
                                                            }
                                                            if (Intrinsics.a(obj9, Boolean.TRUE)) {
                                                                accessibilityEventP = androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 4);
                                                                SemanticsNode semanticsNode5 = new SemanticsNode(semanticsNode.a, true, layoutNode2, semanticsConfiguration2);
                                                                obj10 = semanticsNode5.h().f.get(SemanticsProperties.a);
                                                                if (obj10 == null) {
                                                                    obj10 = null;
                                                                }
                                                                list3 = (List) obj10;
                                                                layoutNode = layoutNode2;
                                                                if (list3 != null) {
                                                                    strA = ListUtilsKt.a(list3, ",", null, 62);
                                                                } else {
                                                                    strA = null;
                                                                }
                                                                obj11 = semanticsNode5.h().f.get(semanticsPropertyKey);
                                                                if (obj11 == null) {
                                                                    obj11 = null;
                                                                }
                                                                list4 = (List) obj11;
                                                                if (list4 != null) {
                                                                    strA2 = ListUtilsKt.a(list4, ",", null, 62);
                                                                } else {
                                                                    strA2 = null;
                                                                }
                                                                if (strA != null) {
                                                                    accessibilityEventP.setContentDescription(strA);
                                                                }
                                                                if (strA2 != null) {
                                                                    accessibilityEventP.getText().add(strA2);
                                                                }
                                                                androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventP);
                                                            } else {
                                                                layoutNode = layoutNode2;
                                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                            }
                                                        } else {
                                                            layoutNode = layoutNode2;
                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                        }
                                                    } else {
                                                        layoutNode = layoutNode2;
                                                        if (Intrinsics.a(key, SemanticsProperties.a)) {
                                                            int iK2 = androidComposeViewAccessibilityDelegateCompat.K(iIntValue);
                                                            Object value7 = next.getValue();
                                                            value7.getClass();
                                                            androidComposeViewAccessibilityDelegateCompat.O(iK2, 2048, 4, (List) value7);
                                                        } else {
                                                            semanticsPropertyKey4 = SemanticsProperties.x;
                                                            str2 = "";
                                                            if (Intrinsics.a(key, semanticsPropertyKey4)) {
                                                                if (linkedHashMap3.containsKey(SemanticsActions.h)) {
                                                                    obj6 = linkedHashMap4.get(semanticsPropertyKey4);
                                                                    if (obj6 == null) {
                                                                        obj6 = null;
                                                                    }
                                                                    charSequence = (AnnotatedString) obj6;
                                                                    if (charSequence == null) {
                                                                        charSequence = "";
                                                                    }
                                                                    obj7 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                    if (obj7 == null) {
                                                                        obj7 = null;
                                                                    }
                                                                    charSequence2 = (AnnotatedString) obj7;
                                                                    if (charSequence2 == null) {
                                                                        charSequence2 = "";
                                                                    }
                                                                    charSequenceW = AndroidComposeViewAccessibilityDelegateCompat.W(charSequence2);
                                                                    length = charSequence.length();
                                                                    length2 = charSequence2.length();
                                                                    if (length > length2) {
                                                                        i6 = length2;
                                                                    } else {
                                                                        i6 = length;
                                                                    }
                                                                    i7 = 0;
                                                                    while (true) {
                                                                        num = num3;
                                                                        if (i7 < i6) {
                                                                            semanticsNode = semanticsNode;
                                                                            break;
                                                                        }
                                                                        semanticsNode = semanticsNode;
                                                                        if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                                                                            break;
                                                                        }
                                                                        i7++;
                                                                        num3 = num;
                                                                        semanticsNode = semanticsNode;
                                                                    }
                                                                    i8 = 0;
                                                                    while (true) {
                                                                        if (i8 < i6 - i7) {
                                                                            i9 = i8;
                                                                            break;
                                                                        }
                                                                        i9 = i8;
                                                                        if (charSequence.charAt((length - 1) - i8) != charSequence2.charAt((length2 - 1) - i9)) {
                                                                            break;
                                                                        } else {
                                                                            i8 = i9 + 1;
                                                                        }
                                                                    }
                                                                    int i14 = (length - i9) - i7;
                                                                    int i15 = (length2 - i9) - i7;
                                                                    semanticsConfiguration = semanticsNode2.d;
                                                                    semanticsPropertyKey7 = SemanticsActions.h;
                                                                    if (semanticsConfiguration.f.containsKey(semanticsPropertyKey7)) {
                                                                        semanticsConfigurationH2 = semanticsNode2.h();
                                                                        semanticsPropertyKey9 = SemanticsProperties.C;
                                                                        if (semanticsConfigurationH2.f.containsKey(semanticsPropertyKey9) || !semanticsNode.h().f.containsKey(semanticsPropertyKey9)) {
                                                                            z4 = false;
                                                                        } else {
                                                                            z4 = true;
                                                                        }
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                    if (semanticsNode2.d.f.containsKey(semanticsPropertyKey7)) {
                                                                        semanticsConfigurationH = semanticsNode2.h();
                                                                        semanticsPropertyKey8 = SemanticsProperties.C;
                                                                        if (semanticsConfigurationH.f.containsKey(semanticsPropertyKey8) || semanticsNode.h().f.containsKey(semanticsPropertyKey8)) {
                                                                            z5 = false;
                                                                        } else {
                                                                            z5 = true;
                                                                        }
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                    if (z4 || z5) {
                                                                        c = 16;
                                                                        c2 = ' ';
                                                                        num3 = num;
                                                                        accessibilityEventQ = androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), num3, num, Integer.valueOf(length2), charSequenceW);
                                                                    } else {
                                                                        accessibilityEventQ = androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 16);
                                                                        accessibilityEventQ.setFromIndex(i7);
                                                                        accessibilityEventQ.setRemovedCount(i14);
                                                                        accessibilityEventQ.setAddedCount(i15);
                                                                        accessibilityEventQ.setBeforeText(charSequence);
                                                                        accessibilityEventQ.getText().add(charSequenceW);
                                                                        num3 = num;
                                                                        c2 = ' ';
                                                                    }
                                                                    accessibilityEventQ.setClassName("android.widget.EditText");
                                                                    androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                                    if (!z4 || z5) {
                                                                        long j3 = ((TextRange) semanticsConfiguration2.c(SemanticsProperties.y)).a;
                                                                        accessibilityEventQ.setFromIndex((int) (j3 >> c2));
                                                                        accessibilityEventQ.setToIndex((int) (j3 & 4294967295L));
                                                                        androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                                    } else {
                                                                        num3 = num3;
                                                                        num2 = num2;
                                                                    }
                                                                } else {
                                                                    iIntValue = iIntValue;
                                                                    semanticsNode = semanticsNode;
                                                                    i = i;
                                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, 2, 8);
                                                                }
                                                                num3 = num3;
                                                            } else {
                                                                iIntValue = iIntValue;
                                                                semanticsNode = semanticsNode;
                                                                num2 = num2;
                                                                i = i;
                                                                semanticsPropertyKey5 = SemanticsProperties.y;
                                                                if (Intrinsics.a(key, semanticsPropertyKey5)) {
                                                                    obj5 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                    if (obj5 == null) {
                                                                        obj5 = null;
                                                                    }
                                                                    annotatedString = (AnnotatedString) obj5;
                                                                    if (annotatedString != null && (str3 = annotatedString.f) != null) {
                                                                        str2 = str3;
                                                                    }
                                                                    long j4 = ((TextRange) semanticsConfiguration2.c(semanticsPropertyKey5)).a;
                                                                    num3 = num3;
                                                                    androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), Integer.valueOf((int) (j4 >> 32)), Integer.valueOf((int) (j4 & 4294967295L)), Integer.valueOf(str2.length()), AndroidComposeViewAccessibilityDelegateCompat.W(str2)));
                                                                    androidComposeViewAccessibilityDelegateCompat.R(i);
                                                                } else {
                                                                    num3 = num3;
                                                                    semanticsNode2 = semanticsNode2;
                                                                    if (Intrinsics.a(key, semanticsPropertyKey10)) {
                                                                        zA2 = true;
                                                                    } else {
                                                                        zA2 = Intrinsics.a(key, SemanticsProperties.p);
                                                                    }
                                                                    if (zA2) {
                                                                        layoutNode2 = layoutNode;
                                                                        androidComposeViewAccessibilityDelegateCompat.E(layoutNode2);
                                                                        size3 = arrayList.size();
                                                                        i5 = 0;
                                                                        while (true) {
                                                                            if (i5 < size3) {
                                                                                arrayList = arrayList;
                                                                                scrollObservationScope2 = null;
                                                                                break;
                                                                            }
                                                                            arrayList = arrayList;
                                                                            if (((ScrollObservationScope) arrayList.get(i5)).f == iIntValue) {
                                                                                scrollObservationScope2 = (ScrollObservationScope) arrayList.get(i5);
                                                                                break;
                                                                            } else {
                                                                                i5++;
                                                                                arrayList = arrayList;
                                                                            }
                                                                        }
                                                                        scrollObservationScope2.getClass();
                                                                        obj3 = linkedHashMap3.get(semanticsPropertyKey10);
                                                                        if (obj3 == null) {
                                                                            obj3 = null;
                                                                        }
                                                                        scrollObservationScope2.j = (ScrollAxisRange) obj3;
                                                                        obj4 = linkedHashMap3.get(SemanticsProperties.p);
                                                                        if (obj4 == null) {
                                                                            obj4 = null;
                                                                        }
                                                                        scrollObservationScope2.k = (ScrollAxisRange) obj4;
                                                                        if (scrollObservationScope2.g.contains(scrollObservationScope2)) {
                                                                            androidComposeView3.getSnapshotObserver().b(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat.U, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat));
                                                                        }
                                                                    } else {
                                                                        arrayList = arrayList;
                                                                        layoutNode2 = layoutNode;
                                                                        if (Intrinsics.a(key, SemanticsProperties.k)) {
                                                                            value = next.getValue();
                                                                            value.getClass();
                                                                            if (((Boolean) value).booleanValue()) {
                                                                                i4 = 8;
                                                                                androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(i), 8));
                                                                            } else {
                                                                                i4 = 8;
                                                                            }
                                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(i), 2048, num3, i4);
                                                                        } else {
                                                                            semanticsPropertyKey6 = SemanticsActions.u;
                                                                            if (Intrinsics.a(key, semanticsPropertyKey6)) {
                                                                                list = (List) semanticsConfiguration2.c(semanticsPropertyKey6);
                                                                                obj2 = linkedHashMap4.get(semanticsPropertyKey6);
                                                                                if (obj2 == null) {
                                                                                    obj2 = null;
                                                                                }
                                                                                list2 = (List) obj2;
                                                                                if (list2 != null) {
                                                                                    linkedHashSet = new LinkedHashSet();
                                                                                    size = list.size();
                                                                                    while (i2 < size) {
                                                                                        linkedHashSet.add(((CustomAccessibilityAction) list.get(i2)).a);
                                                                                    }
                                                                                    linkedHashSet2 = new LinkedHashSet();
                                                                                    size2 = list2.size();
                                                                                    while (i3 < size2) {
                                                                                        linkedHashSet2.add(((CustomAccessibilityAction) list2.get(i3)).a);
                                                                                    }
                                                                                    if (linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z7 = true;
                                                                                    } else {
                                                                                        z7 = false;
                                                                                    }
                                                                                } else if (!list.isEmpty()) {
                                                                                    num2 = num2;
                                                                                    i10 = i;
                                                                                    semanticsNode2 = semanticsNode2;
                                                                                    num3 = num3;
                                                                                    arrayList3 = arrayList3;
                                                                                    z7 = true;
                                                                                }
                                                                            } else {
                                                                                if (next.getValue() instanceof AccessibilityAction) {
                                                                                    Object value8 = next.getValue();
                                                                                    value8.getClass();
                                                                                    accessibilityAction = (AccessibilityAction) value8;
                                                                                    obj = linkedHashMap4.get(next.getKey());
                                                                                    if (obj == null) {
                                                                                        obj = null;
                                                                                    }
                                                                                    if (accessibilityAction != obj) {
                                                                                        if (obj instanceof AccessibilityAction) {
                                                                                            String str6 = accessibilityAction.a;
                                                                                            AccessibilityAction accessibilityAction3 = (AccessibilityAction) obj;
                                                                                            Function function3 = accessibilityAction3.b;
                                                                                            z3 = Intrinsics.a(str6, accessibilityAction3.a) && ((function = accessibilityAction.b) != null || function3 == null) && (function == null || function3 != null);
                                                                                        }
                                                                                    }
                                                                                    if (!z3) {
                                                                                        z7 = false;
                                                                                    }
                                                                                }
                                                                                z7 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                    num2 = num2;
                                                                    i10 = i;
                                                                    semanticsNode2 = semanticsNode2;
                                                                    num3 = num3;
                                                                    arrayList3 = arrayList3;
                                                                }
                                                            }
                                                            layoutNode2 = layoutNode;
                                                            num2 = num2;
                                                            i10 = i;
                                                            semanticsNode2 = semanticsNode2;
                                                            num3 = num3;
                                                            arrayList3 = arrayList3;
                                                        }
                                                    }
                                                    iIntValue = iIntValue;
                                                    num3 = num3;
                                                    semanticsNode = semanticsNode;
                                                    num2 = num2;
                                                    semanticsNode2 = semanticsNode2;
                                                    i = i;
                                                    layoutNode2 = layoutNode;
                                                    num2 = num2;
                                                    i10 = i;
                                                    semanticsNode2 = semanticsNode2;
                                                    num3 = num3;
                                                    arrayList3 = arrayList3;
                                                } else {
                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                }
                                            }
                                        }
                                        iIntValue = iIntValue;
                                        semanticsNode = semanticsNode;
                                        num2 = num2;
                                        layoutNode2 = layoutNode2;
                                        arrayList = arrayList;
                                        i = i10;
                                        num2 = num2;
                                        i10 = i;
                                        semanticsNode2 = semanticsNode2;
                                        num3 = num3;
                                        arrayList3 = arrayList3;
                                    }
                                    arrayList = arrayList2;
                                    i = i10;
                                    num2 = num2;
                                    i10 = i;
                                    semanticsNode2 = semanticsNode2;
                                    num3 = num3;
                                    arrayList3 = arrayList3;
                                }
                                layoutNode2 = layoutNode2;
                                arrayList2 = arrayList;
                                iIntValue = iIntValue;
                                linkedHashMap2 = linkedHashMap;
                                semanticsNode = semanticsNode;
                            }
                            int size4 = arrayList3.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size4) {
                                    scrollObservationScope = null;
                                    break;
                                }
                                int i17 = size4;
                                if (((ScrollObservationScope) arrayList3.get(i16)).f == iIntValue) {
                                    scrollObservationScope = (ScrollObservationScope) arrayList3.get(i16);
                                    break;
                                } else {
                                    i16++;
                                    size4 = i17;
                                }
                            }
                            if (scrollObservationScope != null) {
                                z2 = false;
                            } else {
                                scrollObservationScope = new ScrollObservationScope(arrayList2, iIntValue);
                                z2 = true;
                            }
                            arrayList2.add(scrollObservationScope);
                            if (z2) {
                                value2 = next.getValue();
                                obj14 = linkedHashMap4.get(next.getKey());
                                if (obj14 == null) {
                                    obj14 = null;
                                }
                                if (Intrinsics.a(value2, obj14)) {
                                    key = next.getKey();
                                    semanticsPropertyKey = SemanticsProperties.u;
                                    if (Intrinsics.a(key, semanticsPropertyKey)) {
                                        obj12 = linkedHashMap4.get(semanticsPropertyKey);
                                        if (obj12 == null) {
                                            obj12 = null;
                                        }
                                        list5 = (List) obj12;
                                        if (list5 != null) {
                                            annotatedString2 = (AnnotatedString) CollectionsKt.y(list5);
                                        } else {
                                            annotatedString2 = null;
                                        }
                                        obj13 = linkedHashMap3.get(semanticsPropertyKey);
                                        if (obj13 == null) {
                                            obj13 = null;
                                        }
                                        list6 = (List) obj13;
                                        if (list6 != null) {
                                            annotatedString3 = (AnnotatedString) CollectionsKt.y(list6);
                                        } else {
                                            annotatedString3 = null;
                                        }
                                        if (Intrinsics.a(annotatedString2, annotatedString3)) {
                                            strValueOf = String.valueOf(annotatedString3);
                                            contentCaptureSessionCompat = androidComposeViewAccessibilityDelegateCompat.E;
                                            if (contentCaptureSessionCompat == null) {
                                                arrayList3 = arrayList3;
                                                arrayList = arrayList2;
                                            } else {
                                                arrayList3 = arrayList3;
                                                arrayList = arrayList2;
                                                autofillIdA = contentCaptureSessionCompat.a(i10);
                                                if (autofillIdA != null) {
                                                    j.m("Invalid content capture ID");
                                                    return;
                                                }
                                                contentCaptureSessionCompat.c(autofillIdA, strValueOf);
                                            }
                                        }
                                    } else {
                                        arrayList3 = arrayList3;
                                        arrayList = arrayList2;
                                        semanticsPropertyKey2 = SemanticsProperties.d;
                                        if (Intrinsics.a(key, semanticsPropertyKey2)) {
                                            Object value9 = next.getValue();
                                            value9.getClass();
                                            str4 = (String) value9;
                                            if (linkedHashMap4.containsKey(semanticsPropertyKey2)) {
                                                androidComposeViewAccessibilityDelegateCompat.Q(str4, iIntValue, 8);
                                            }
                                        } else {
                                            if (Intrinsics.a(key, SemanticsProperties.b)) {
                                                zA = true;
                                            } else {
                                                zA = Intrinsics.a(key, SemanticsProperties.B);
                                            }
                                            if (zA) {
                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                            } else {
                                                semanticsPropertyKey3 = SemanticsProperties.A;
                                                i = i10;
                                                if (Intrinsics.a(key, semanticsPropertyKey3)) {
                                                    obj8 = semanticsNode.h().f.get(SemanticsProperties.s);
                                                    if (obj8 == null) {
                                                        obj8 = null;
                                                    }
                                                    role = (Role) obj8;
                                                    if (role == null) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = true;
                                                    }
                                                    if (z6) {
                                                        obj9 = semanticsNode.h().f.get(semanticsPropertyKey3);
                                                        if (obj9 == null) {
                                                            obj9 = null;
                                                        }
                                                        if (Intrinsics.a(obj9, Boolean.TRUE)) {
                                                            accessibilityEventP = androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 4);
                                                            SemanticsNode semanticsNode6 = new SemanticsNode(semanticsNode.a, true, layoutNode2, semanticsConfiguration2);
                                                            obj10 = semanticsNode6.h().f.get(SemanticsProperties.a);
                                                            if (obj10 == null) {
                                                                obj10 = null;
                                                            }
                                                            list3 = (List) obj10;
                                                            layoutNode = layoutNode2;
                                                            if (list3 != null) {
                                                                strA = ListUtilsKt.a(list3, ",", null, 62);
                                                            } else {
                                                                strA = null;
                                                            }
                                                            obj11 = semanticsNode6.h().f.get(semanticsPropertyKey);
                                                            if (obj11 == null) {
                                                                obj11 = null;
                                                            }
                                                            list4 = (List) obj11;
                                                            if (list4 != null) {
                                                                strA2 = ListUtilsKt.a(list4, ",", null, 62);
                                                            } else {
                                                                strA2 = null;
                                                            }
                                                            if (strA != null) {
                                                                accessibilityEventP.setContentDescription(strA);
                                                            }
                                                            if (strA2 != null) {
                                                                accessibilityEventP.getText().add(strA2);
                                                            }
                                                            androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventP);
                                                        } else {
                                                            layoutNode = layoutNode2;
                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                        }
                                                    } else {
                                                        layoutNode = layoutNode2;
                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                    }
                                                } else {
                                                    layoutNode = layoutNode2;
                                                    if (Intrinsics.a(key, SemanticsProperties.a)) {
                                                        int iK3 = androidComposeViewAccessibilityDelegateCompat.K(iIntValue);
                                                        Object value10 = next.getValue();
                                                        value10.getClass();
                                                        androidComposeViewAccessibilityDelegateCompat.O(iK3, 2048, 4, (List) value10);
                                                    } else {
                                                        semanticsPropertyKey4 = SemanticsProperties.x;
                                                        str2 = "";
                                                        if (Intrinsics.a(key, semanticsPropertyKey4)) {
                                                            if (linkedHashMap3.containsKey(SemanticsActions.h)) {
                                                                obj6 = linkedHashMap4.get(semanticsPropertyKey4);
                                                                if (obj6 == null) {
                                                                    obj6 = null;
                                                                }
                                                                charSequence = (AnnotatedString) obj6;
                                                                if (charSequence == null) {
                                                                    charSequence = "";
                                                                }
                                                                obj7 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                if (obj7 == null) {
                                                                    obj7 = null;
                                                                }
                                                                charSequence2 = (AnnotatedString) obj7;
                                                                if (charSequence2 == null) {
                                                                    charSequence2 = "";
                                                                }
                                                                charSequenceW = AndroidComposeViewAccessibilityDelegateCompat.W(charSequence2);
                                                                length = charSequence.length();
                                                                length2 = charSequence2.length();
                                                                if (length > length2) {
                                                                    i6 = length2;
                                                                } else {
                                                                    i6 = length;
                                                                }
                                                                i7 = 0;
                                                                while (true) {
                                                                    num = num3;
                                                                    if (i7 < i6) {
                                                                        semanticsNode = semanticsNode;
                                                                        break;
                                                                    }
                                                                    semanticsNode = semanticsNode;
                                                                    if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                                                                        break;
                                                                        break;
                                                                    } else {
                                                                        i7++;
                                                                        num3 = num;
                                                                        semanticsNode = semanticsNode;
                                                                    }
                                                                }
                                                                i8 = 0;
                                                                while (true) {
                                                                    if (i8 < i6 - i7) {
                                                                        i9 = i8;
                                                                        break;
                                                                    }
                                                                    i9 = i8;
                                                                    if (charSequence.charAt((length - 1) - i8) != charSequence2.charAt((length2 - 1) - i9)) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    i8 = i9 + 1;
                                                                }
                                                                int i18 = (length - i9) - i7;
                                                                int i19 = (length2 - i9) - i7;
                                                                semanticsConfiguration = semanticsNode2.d;
                                                                semanticsPropertyKey7 = SemanticsActions.h;
                                                                if (semanticsConfiguration.f.containsKey(semanticsPropertyKey7)) {
                                                                    semanticsConfigurationH2 = semanticsNode2.h();
                                                                    semanticsPropertyKey9 = SemanticsProperties.C;
                                                                    if (semanticsConfigurationH2.f.containsKey(semanticsPropertyKey9)) {
                                                                        z4 = false;
                                                                    } else {
                                                                        z4 = false;
                                                                    }
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                                if (semanticsNode2.d.f.containsKey(semanticsPropertyKey7)) {
                                                                    semanticsConfigurationH = semanticsNode2.h();
                                                                    semanticsPropertyKey8 = SemanticsProperties.C;
                                                                    if (semanticsConfigurationH.f.containsKey(semanticsPropertyKey8)) {
                                                                        z5 = false;
                                                                    } else {
                                                                        z5 = false;
                                                                    }
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                                if (z4) {
                                                                    c = 16;
                                                                } else {
                                                                    c = 16;
                                                                }
                                                                c2 = ' ';
                                                                num3 = num;
                                                                accessibilityEventQ = androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), num3, num, Integer.valueOf(length2), charSequenceW);
                                                                accessibilityEventQ.setClassName("android.widget.EditText");
                                                                androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                                if (z4) {
                                                                }
                                                                long j5 = ((TextRange) semanticsConfiguration2.c(SemanticsProperties.y)).a;
                                                                accessibilityEventQ.setFromIndex((int) (j5 >> c2));
                                                                accessibilityEventQ.setToIndex((int) (j5 & 4294967295L));
                                                                androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                            } else {
                                                                iIntValue = iIntValue;
                                                                semanticsNode = semanticsNode;
                                                                i = i;
                                                                AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, 2, 8);
                                                            }
                                                            num3 = num3;
                                                        } else {
                                                            iIntValue = iIntValue;
                                                            semanticsNode = semanticsNode;
                                                            num2 = num2;
                                                            i = i;
                                                            semanticsPropertyKey5 = SemanticsProperties.y;
                                                            if (Intrinsics.a(key, semanticsPropertyKey5)) {
                                                                obj5 = linkedHashMap3.get(semanticsPropertyKey4);
                                                                if (obj5 == null) {
                                                                    obj5 = null;
                                                                }
                                                                annotatedString = (AnnotatedString) obj5;
                                                                if (annotatedString != null) {
                                                                    str2 = str3;
                                                                }
                                                                long j6 = ((TextRange) semanticsConfiguration2.c(semanticsPropertyKey5)).a;
                                                                num3 = num3;
                                                                androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str2.length()), AndroidComposeViewAccessibilityDelegateCompat.W(str2)));
                                                                androidComposeViewAccessibilityDelegateCompat.R(i);
                                                            } else {
                                                                num3 = num3;
                                                                semanticsNode2 = semanticsNode2;
                                                                if (Intrinsics.a(key, semanticsPropertyKey10)) {
                                                                    zA2 = true;
                                                                } else {
                                                                    zA2 = Intrinsics.a(key, SemanticsProperties.p);
                                                                }
                                                                if (zA2) {
                                                                    layoutNode2 = layoutNode;
                                                                    androidComposeViewAccessibilityDelegateCompat.E(layoutNode2);
                                                                    size3 = arrayList.size();
                                                                    i5 = 0;
                                                                    while (true) {
                                                                        if (i5 < size3) {
                                                                            arrayList = arrayList;
                                                                            scrollObservationScope2 = null;
                                                                            break;
                                                                        }
                                                                        arrayList = arrayList;
                                                                        if (((ScrollObservationScope) arrayList.get(i5)).f == iIntValue) {
                                                                            scrollObservationScope2 = (ScrollObservationScope) arrayList.get(i5);
                                                                            break;
                                                                        } else {
                                                                            i5++;
                                                                            arrayList = arrayList;
                                                                        }
                                                                    }
                                                                    scrollObservationScope2.getClass();
                                                                    obj3 = linkedHashMap3.get(semanticsPropertyKey10);
                                                                    if (obj3 == null) {
                                                                        obj3 = null;
                                                                    }
                                                                    scrollObservationScope2.j = (ScrollAxisRange) obj3;
                                                                    obj4 = linkedHashMap3.get(SemanticsProperties.p);
                                                                    if (obj4 == null) {
                                                                        obj4 = null;
                                                                    }
                                                                    scrollObservationScope2.k = (ScrollAxisRange) obj4;
                                                                    if (scrollObservationScope2.g.contains(scrollObservationScope2)) {
                                                                        androidComposeView3.getSnapshotObserver().b(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat.U, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat));
                                                                    }
                                                                } else {
                                                                    arrayList = arrayList;
                                                                    layoutNode2 = layoutNode;
                                                                    if (Intrinsics.a(key, SemanticsProperties.k)) {
                                                                        value = next.getValue();
                                                                        value.getClass();
                                                                        if (((Boolean) value).booleanValue()) {
                                                                            i4 = 8;
                                                                            androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(i), 8));
                                                                        } else {
                                                                            i4 = 8;
                                                                        }
                                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(i), 2048, num3, i4);
                                                                    } else {
                                                                        semanticsPropertyKey6 = SemanticsActions.u;
                                                                        if (Intrinsics.a(key, semanticsPropertyKey6)) {
                                                                            list = (List) semanticsConfiguration2.c(semanticsPropertyKey6);
                                                                            obj2 = linkedHashMap4.get(semanticsPropertyKey6);
                                                                            if (obj2 == null) {
                                                                                obj2 = null;
                                                                            }
                                                                            list2 = (List) obj2;
                                                                            if (list2 != null) {
                                                                                linkedHashSet = new LinkedHashSet();
                                                                                size = list.size();
                                                                                while (i2 < size) {
                                                                                    linkedHashSet.add(((CustomAccessibilityAction) list.get(i2)).a);
                                                                                }
                                                                                linkedHashSet2 = new LinkedHashSet();
                                                                                size2 = list2.size();
                                                                                while (i3 < size2) {
                                                                                    linkedHashSet2.add(((CustomAccessibilityAction) list2.get(i3)).a);
                                                                                }
                                                                                if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                                }
                                                                                z7 = true;
                                                                            } else if (!list.isEmpty()) {
                                                                                num2 = num2;
                                                                                i10 = i;
                                                                                semanticsNode2 = semanticsNode2;
                                                                                num3 = num3;
                                                                                arrayList3 = arrayList3;
                                                                                z7 = true;
                                                                            }
                                                                        } else {
                                                                            if (next.getValue() instanceof AccessibilityAction) {
                                                                                Object value11 = next.getValue();
                                                                                value11.getClass();
                                                                                accessibilityAction = (AccessibilityAction) value11;
                                                                                obj = linkedHashMap4.get(next.getKey());
                                                                                if (obj == null) {
                                                                                    obj = null;
                                                                                }
                                                                                if (accessibilityAction != obj) {
                                                                                    if (obj instanceof AccessibilityAction) {
                                                                                        String str7 = accessibilityAction.a;
                                                                                        AccessibilityAction accessibilityAction4 = (AccessibilityAction) obj;
                                                                                        Function function4 = accessibilityAction4.b;
                                                                                        if (Intrinsics.a(str7, accessibilityAction4.a)) {
                                                                                        }
                                                                                    }
                                                                                }
                                                                                if (!z3) {
                                                                                    z7 = false;
                                                                                }
                                                                            }
                                                                            z7 = true;
                                                                        }
                                                                    }
                                                                }
                                                                num2 = num2;
                                                                i10 = i;
                                                                semanticsNode2 = semanticsNode2;
                                                                num3 = num3;
                                                                arrayList3 = arrayList3;
                                                            }
                                                        }
                                                        layoutNode2 = layoutNode;
                                                        num2 = num2;
                                                        i10 = i;
                                                        semanticsNode2 = semanticsNode2;
                                                        num3 = num3;
                                                        arrayList3 = arrayList3;
                                                    }
                                                }
                                                iIntValue = iIntValue;
                                                num3 = num3;
                                                semanticsNode = semanticsNode;
                                                num2 = num2;
                                                semanticsNode2 = semanticsNode2;
                                                i = i;
                                                layoutNode2 = layoutNode;
                                                num2 = num2;
                                                i10 = i;
                                                semanticsNode2 = semanticsNode2;
                                                num3 = num3;
                                                arrayList3 = arrayList3;
                                            }
                                        }
                                    }
                                    iIntValue = iIntValue;
                                    semanticsNode = semanticsNode;
                                    num2 = num2;
                                    layoutNode2 = layoutNode2;
                                    arrayList = arrayList;
                                    i = i10;
                                    num2 = num2;
                                    i10 = i;
                                    semanticsNode2 = semanticsNode2;
                                    num3 = num3;
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList2;
                                i = i10;
                                num2 = num2;
                                i10 = i;
                                semanticsNode2 = semanticsNode2;
                                num3 = num3;
                                arrayList3 = arrayList3;
                            } else {
                                key = next.getKey();
                                semanticsPropertyKey = SemanticsProperties.u;
                                if (Intrinsics.a(key, semanticsPropertyKey)) {
                                    obj12 = linkedHashMap4.get(semanticsPropertyKey);
                                    if (obj12 == null) {
                                        obj12 = null;
                                    }
                                    list5 = (List) obj12;
                                    if (list5 != null) {
                                        annotatedString2 = (AnnotatedString) CollectionsKt.y(list5);
                                    } else {
                                        annotatedString2 = null;
                                    }
                                    obj13 = linkedHashMap3.get(semanticsPropertyKey);
                                    if (obj13 == null) {
                                        obj13 = null;
                                    }
                                    list6 = (List) obj13;
                                    if (list6 != null) {
                                        annotatedString3 = (AnnotatedString) CollectionsKt.y(list6);
                                    } else {
                                        annotatedString3 = null;
                                    }
                                    if (Intrinsics.a(annotatedString2, annotatedString3)) {
                                        strValueOf = String.valueOf(annotatedString3);
                                        contentCaptureSessionCompat = androidComposeViewAccessibilityDelegateCompat.E;
                                        if (contentCaptureSessionCompat == null) {
                                            arrayList3 = arrayList3;
                                            arrayList = arrayList2;
                                        } else {
                                            arrayList3 = arrayList3;
                                            arrayList = arrayList2;
                                            autofillIdA = contentCaptureSessionCompat.a(i10);
                                            if (autofillIdA != null) {
                                                j.m("Invalid content capture ID");
                                                return;
                                            }
                                            contentCaptureSessionCompat.c(autofillIdA, strValueOf);
                                        }
                                    } else {
                                        arrayList = arrayList2;
                                        i = i10;
                                        num2 = num2;
                                        i10 = i;
                                        semanticsNode2 = semanticsNode2;
                                        num3 = num3;
                                        arrayList3 = arrayList3;
                                    }
                                } else {
                                    arrayList3 = arrayList3;
                                    arrayList = arrayList2;
                                    semanticsPropertyKey2 = SemanticsProperties.d;
                                    if (Intrinsics.a(key, semanticsPropertyKey2)) {
                                        Object value12 = next.getValue();
                                        value12.getClass();
                                        str4 = (String) value12;
                                        if (linkedHashMap4.containsKey(semanticsPropertyKey2)) {
                                            androidComposeViewAccessibilityDelegateCompat.Q(str4, iIntValue, 8);
                                        }
                                    } else {
                                        if (Intrinsics.a(key, SemanticsProperties.b)) {
                                            zA = true;
                                        } else {
                                            zA = Intrinsics.a(key, SemanticsProperties.B);
                                        }
                                        if (zA) {
                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                        } else {
                                            semanticsPropertyKey3 = SemanticsProperties.A;
                                            i = i10;
                                            if (Intrinsics.a(key, semanticsPropertyKey3)) {
                                                obj8 = semanticsNode.h().f.get(SemanticsProperties.s);
                                                if (obj8 == null) {
                                                    obj8 = null;
                                                }
                                                role = (Role) obj8;
                                                if (role == null) {
                                                    z6 = false;
                                                } else {
                                                    z6 = true;
                                                }
                                                if (z6) {
                                                    obj9 = semanticsNode.h().f.get(semanticsPropertyKey3);
                                                    if (obj9 == null) {
                                                        obj9 = null;
                                                    }
                                                    if (Intrinsics.a(obj9, Boolean.TRUE)) {
                                                        accessibilityEventP = androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 4);
                                                        SemanticsNode semanticsNode7 = new SemanticsNode(semanticsNode.a, true, layoutNode2, semanticsConfiguration2);
                                                        obj10 = semanticsNode7.h().f.get(SemanticsProperties.a);
                                                        if (obj10 == null) {
                                                            obj10 = null;
                                                        }
                                                        list3 = (List) obj10;
                                                        layoutNode = layoutNode2;
                                                        if (list3 != null) {
                                                            strA = ListUtilsKt.a(list3, ",", null, 62);
                                                        } else {
                                                            strA = null;
                                                        }
                                                        obj11 = semanticsNode7.h().f.get(semanticsPropertyKey);
                                                        if (obj11 == null) {
                                                            obj11 = null;
                                                        }
                                                        list4 = (List) obj11;
                                                        if (list4 != null) {
                                                            strA2 = ListUtilsKt.a(list4, ",", null, 62);
                                                        } else {
                                                            strA2 = null;
                                                        }
                                                        if (strA != null) {
                                                            accessibilityEventP.setContentDescription(strA);
                                                        }
                                                        if (strA2 != null) {
                                                            accessibilityEventP.getText().add(strA2);
                                                        }
                                                        androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventP);
                                                    } else {
                                                        layoutNode = layoutNode2;
                                                        AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                    }
                                                } else {
                                                    layoutNode = layoutNode2;
                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num2, 8);
                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, num3, 8);
                                                }
                                            } else {
                                                layoutNode = layoutNode2;
                                                if (Intrinsics.a(key, SemanticsProperties.a)) {
                                                    int iK4 = androidComposeViewAccessibilityDelegateCompat.K(iIntValue);
                                                    Object value13 = next.getValue();
                                                    value13.getClass();
                                                    androidComposeViewAccessibilityDelegateCompat.O(iK4, 2048, 4, (List) value13);
                                                } else {
                                                    semanticsPropertyKey4 = SemanticsProperties.x;
                                                    str2 = "";
                                                    if (Intrinsics.a(key, semanticsPropertyKey4)) {
                                                        if (linkedHashMap3.containsKey(SemanticsActions.h)) {
                                                            obj6 = linkedHashMap4.get(semanticsPropertyKey4);
                                                            if (obj6 == null) {
                                                                obj6 = null;
                                                            }
                                                            charSequence = (AnnotatedString) obj6;
                                                            if (charSequence == null) {
                                                                charSequence = "";
                                                            }
                                                            obj7 = linkedHashMap3.get(semanticsPropertyKey4);
                                                            if (obj7 == null) {
                                                                obj7 = null;
                                                            }
                                                            charSequence2 = (AnnotatedString) obj7;
                                                            if (charSequence2 == null) {
                                                                charSequence2 = "";
                                                            }
                                                            charSequenceW = AndroidComposeViewAccessibilityDelegateCompat.W(charSequence2);
                                                            length = charSequence.length();
                                                            length2 = charSequence2.length();
                                                            if (length > length2) {
                                                                i6 = length2;
                                                            } else {
                                                                i6 = length;
                                                            }
                                                            i7 = 0;
                                                            while (true) {
                                                                num = num3;
                                                                if (i7 < i6) {
                                                                    semanticsNode = semanticsNode;
                                                                    break;
                                                                }
                                                                semanticsNode = semanticsNode;
                                                                if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                                                                    break;
                                                                    break;
                                                                } else {
                                                                    i7++;
                                                                    num3 = num;
                                                                    semanticsNode = semanticsNode;
                                                                }
                                                            }
                                                            i8 = 0;
                                                            while (true) {
                                                                if (i8 < i6 - i7) {
                                                                    i9 = i8;
                                                                    break;
                                                                }
                                                                i9 = i8;
                                                                if (charSequence.charAt((length - 1) - i8) != charSequence2.charAt((length2 - 1) - i9)) {
                                                                    break;
                                                                    break;
                                                                }
                                                                i8 = i9 + 1;
                                                            }
                                                            int i110 = (length - i9) - i7;
                                                            int i111 = (length2 - i9) - i7;
                                                            semanticsConfiguration = semanticsNode2.d;
                                                            semanticsPropertyKey7 = SemanticsActions.h;
                                                            if (semanticsConfiguration.f.containsKey(semanticsPropertyKey7)) {
                                                                semanticsConfigurationH2 = semanticsNode2.h();
                                                                semanticsPropertyKey9 = SemanticsProperties.C;
                                                                if (semanticsConfigurationH2.f.containsKey(semanticsPropertyKey9)) {
                                                                    z4 = false;
                                                                } else {
                                                                    z4 = false;
                                                                }
                                                            } else {
                                                                z4 = false;
                                                            }
                                                            if (semanticsNode2.d.f.containsKey(semanticsPropertyKey7)) {
                                                                semanticsConfigurationH = semanticsNode2.h();
                                                                semanticsPropertyKey8 = SemanticsProperties.C;
                                                                if (semanticsConfigurationH.f.containsKey(semanticsPropertyKey8)) {
                                                                    z5 = false;
                                                                } else {
                                                                    z5 = false;
                                                                }
                                                            } else {
                                                                z5 = false;
                                                            }
                                                            if (z4) {
                                                                c = 16;
                                                            } else {
                                                                c = 16;
                                                            }
                                                            c2 = ' ';
                                                            num3 = num;
                                                            accessibilityEventQ = androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), num3, num, Integer.valueOf(length2), charSequenceW);
                                                            accessibilityEventQ.setClassName("android.widget.EditText");
                                                            androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                            if (z4) {
                                                            }
                                                            long j7 = ((TextRange) semanticsConfiguration2.c(SemanticsProperties.y)).a;
                                                            accessibilityEventQ.setFromIndex((int) (j7 >> c2));
                                                            accessibilityEventQ.setToIndex((int) (j7 & 4294967295L));
                                                            androidComposeViewAccessibilityDelegateCompat.N(accessibilityEventQ);
                                                        } else {
                                                            iIntValue = iIntValue;
                                                            semanticsNode = semanticsNode;
                                                            i = i;
                                                            AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(iIntValue), 2048, 2, 8);
                                                        }
                                                        num3 = num3;
                                                    } else {
                                                        iIntValue = iIntValue;
                                                        semanticsNode = semanticsNode;
                                                        num2 = num2;
                                                        i = i;
                                                        semanticsPropertyKey5 = SemanticsProperties.y;
                                                        if (Intrinsics.a(key, semanticsPropertyKey5)) {
                                                            obj5 = linkedHashMap3.get(semanticsPropertyKey4);
                                                            if (obj5 == null) {
                                                                obj5 = null;
                                                            }
                                                            annotatedString = (AnnotatedString) obj5;
                                                            if (annotatedString != null) {
                                                                str2 = str3;
                                                            }
                                                            long j8 = ((TextRange) semanticsConfiguration2.c(semanticsPropertyKey5)).a;
                                                            num3 = num3;
                                                            androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.q(androidComposeViewAccessibilityDelegateCompat.K(iIntValue), Integer.valueOf((int) (j8 >> 32)), Integer.valueOf((int) (j8 & 4294967295L)), Integer.valueOf(str2.length()), AndroidComposeViewAccessibilityDelegateCompat.W(str2)));
                                                            androidComposeViewAccessibilityDelegateCompat.R(i);
                                                        } else {
                                                            num3 = num3;
                                                            semanticsNode2 = semanticsNode2;
                                                            if (Intrinsics.a(key, semanticsPropertyKey10)) {
                                                                zA2 = true;
                                                            } else {
                                                                zA2 = Intrinsics.a(key, SemanticsProperties.p);
                                                            }
                                                            if (zA2) {
                                                                layoutNode2 = layoutNode;
                                                                androidComposeViewAccessibilityDelegateCompat.E(layoutNode2);
                                                                size3 = arrayList.size();
                                                                i5 = 0;
                                                                while (true) {
                                                                    if (i5 < size3) {
                                                                        arrayList = arrayList;
                                                                        scrollObservationScope2 = null;
                                                                        break;
                                                                    }
                                                                    arrayList = arrayList;
                                                                    if (((ScrollObservationScope) arrayList.get(i5)).f == iIntValue) {
                                                                        scrollObservationScope2 = (ScrollObservationScope) arrayList.get(i5);
                                                                        break;
                                                                    } else {
                                                                        i5++;
                                                                        arrayList = arrayList;
                                                                    }
                                                                }
                                                                scrollObservationScope2.getClass();
                                                                obj3 = linkedHashMap3.get(semanticsPropertyKey10);
                                                                if (obj3 == null) {
                                                                    obj3 = null;
                                                                }
                                                                scrollObservationScope2.j = (ScrollAxisRange) obj3;
                                                                obj4 = linkedHashMap3.get(SemanticsProperties.p);
                                                                if (obj4 == null) {
                                                                    obj4 = null;
                                                                }
                                                                scrollObservationScope2.k = (ScrollAxisRange) obj4;
                                                                if (scrollObservationScope2.g.contains(scrollObservationScope2)) {
                                                                    androidComposeView3.getSnapshotObserver().b(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat.U, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(scrollObservationScope2, androidComposeViewAccessibilityDelegateCompat));
                                                                }
                                                            } else {
                                                                arrayList = arrayList;
                                                                layoutNode2 = layoutNode;
                                                                if (Intrinsics.a(key, SemanticsProperties.k)) {
                                                                    value = next.getValue();
                                                                    value.getClass();
                                                                    if (((Boolean) value).booleanValue()) {
                                                                        i4 = 8;
                                                                        androidComposeViewAccessibilityDelegateCompat.N(androidComposeViewAccessibilityDelegateCompat.p(androidComposeViewAccessibilityDelegateCompat.K(i), 8));
                                                                    } else {
                                                                        i4 = 8;
                                                                    }
                                                                    AndroidComposeViewAccessibilityDelegateCompat.P(androidComposeViewAccessibilityDelegateCompat, androidComposeViewAccessibilityDelegateCompat.K(i), 2048, num3, i4);
                                                                } else {
                                                                    semanticsPropertyKey6 = SemanticsActions.u;
                                                                    if (Intrinsics.a(key, semanticsPropertyKey6)) {
                                                                        list = (List) semanticsConfiguration2.c(semanticsPropertyKey6);
                                                                        obj2 = linkedHashMap4.get(semanticsPropertyKey6);
                                                                        if (obj2 == null) {
                                                                            obj2 = null;
                                                                        }
                                                                        list2 = (List) obj2;
                                                                        if (list2 != null) {
                                                                            linkedHashSet = new LinkedHashSet();
                                                                            size = list.size();
                                                                            while (i2 < size) {
                                                                                linkedHashSet.add(((CustomAccessibilityAction) list.get(i2)).a);
                                                                            }
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            size2 = list2.size();
                                                                            while (i3 < size2) {
                                                                                linkedHashSet2.add(((CustomAccessibilityAction) list2.get(i3)).a);
                                                                            }
                                                                            if (linkedHashSet.containsAll(linkedHashSet2)) {
                                                                            }
                                                                            z7 = true;
                                                                        } else if (!list.isEmpty()) {
                                                                            num2 = num2;
                                                                            i10 = i;
                                                                            semanticsNode2 = semanticsNode2;
                                                                            num3 = num3;
                                                                            arrayList3 = arrayList3;
                                                                            z7 = true;
                                                                        }
                                                                    } else {
                                                                        if (next.getValue() instanceof AccessibilityAction) {
                                                                            Object value14 = next.getValue();
                                                                            value14.getClass();
                                                                            accessibilityAction = (AccessibilityAction) value14;
                                                                            obj = linkedHashMap4.get(next.getKey());
                                                                            if (obj == null) {
                                                                                obj = null;
                                                                            }
                                                                            if (accessibilityAction != obj) {
                                                                                if (obj instanceof AccessibilityAction) {
                                                                                    String str8 = accessibilityAction.a;
                                                                                    AccessibilityAction accessibilityAction5 = (AccessibilityAction) obj;
                                                                                    Function function5 = accessibilityAction5.b;
                                                                                    if (Intrinsics.a(str8, accessibilityAction5.a)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!z3) {
                                                                                z7 = false;
                                                                            }
                                                                        }
                                                                        z7 = true;
                                                                    }
                                                                }
                                                            }
                                                            num2 = num2;
                                                            i10 = i;
                                                            semanticsNode2 = semanticsNode2;
                                                            num3 = num3;
                                                            arrayList3 = arrayList3;
                                                        }
                                                    }
                                                    layoutNode2 = layoutNode;
                                                    num2 = num2;
                                                    i10 = i;
                                                    semanticsNode2 = semanticsNode2;
                                                    num3 = num3;
                                                    arrayList3 = arrayList3;
                                                }
                                            }
                                            iIntValue = iIntValue;
                                            num3 = num3;
                                            semanticsNode = semanticsNode;
                                            num2 = num2;
                                            semanticsNode2 = semanticsNode2;
                                            i = i;
                                            layoutNode2 = layoutNode;
                                            num2 = num2;
                                            i10 = i;
                                            semanticsNode2 = semanticsNode2;
                                            num3 = num3;
                                            arrayList3 = arrayList3;
                                        }
                                    }
                                }
                                iIntValue = iIntValue;
                                semanticsNode = semanticsNode;
                                num2 = num2;
                                layoutNode2 = layoutNode2;
                                arrayList = arrayList;
                                i = i10;
                                num2 = num2;
                                i10 = i;
                                semanticsNode2 = semanticsNode2;
                                num3 = num3;
                                arrayList3 = arrayList3;
                            }
                            layoutNode2 = layoutNode2;
                            arrayList2 = arrayList;
                            iIntValue = iIntValue;
                            linkedHashMap2 = linkedHashMap;
                            semanticsNode = semanticsNode;
                        }
                    } else {
                        Iterator<Map.Entry<? extends SemanticsPropertyKey<?>, ? extends Object>> it5 = semanticsConfiguration2.iterator();
                        while (it5.hasNext()) {
                            SemanticsPropertyKey<?> key3 = it5.next().getKey();
                            SemanticsPropertyKey semanticsPropertyKey11 = SemanticsProperties.u;
                            if (Intrinsics.a(key3, semanticsPropertyKey11)) {
                                Object obj15 = linkedHashMap3.get(semanticsPropertyKey11);
                                if (obj15 == null) {
                                    obj15 = null;
                                }
                                List list7 = (List) obj15;
                                String strValueOf2 = String.valueOf(list7 != null ? (AnnotatedString) CollectionsKt.y(list7) : null);
                                ContentCaptureSessionCompat contentCaptureSessionCompat2 = androidComposeViewAccessibilityDelegateCompat.E;
                                if (contentCaptureSessionCompat2 != null) {
                                    AutofillId autofillIdA2 = contentCaptureSessionCompat2.a(i10);
                                    if (autofillIdA2 == null) {
                                        j.m("Invalid content capture ID");
                                        return;
                                    }
                                    contentCaptureSessionCompat2.c(autofillIdA2, strValueOf2);
                                }
                                it = it;
                            }
                        }
                    }
                }
                AndroidComposeView androidComposeView4 = androidComposeView2;
                LinkedHashMap linkedHashMap6 = linkedHashMap2;
                ArraySet arraySet = new ArraySet(0);
                ArraySet arraySet2 = androidComposeViewAccessibilityDelegateCompat.J;
                Iterator it6 = arraySet2.iterator();
                while (true) {
                    IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it6;
                    if (!indexBasedArrayIterator.hasNext()) {
                        break;
                    }
                    int iIntValue2 = ((Number) indexBasedArrayIterator.next()).intValue();
                    SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) androidComposeViewAccessibilityDelegateCompat.v().get(Integer.valueOf(iIntValue2));
                    SemanticsNode semanticsNode8 = semanticsNodeWithAdjustedBounds2 != null ? semanticsNodeWithAdjustedBounds2.a : null;
                    if (semanticsNode8 != null) {
                        if (!semanticsNode8.h().f.containsKey(SemanticsProperties.d)) {
                        }
                    }
                    arraySet.add(Integer.valueOf(iIntValue2));
                    LinkedHashMap linkedHashMap7 = linkedHashMap6;
                    AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy semanticsNodeCopy2 = (AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy) linkedHashMap7.get(Integer.valueOf(iIntValue2));
                    if (semanticsNodeCopy2 != null) {
                        Object obj16 = semanticsNodeCopy2.b.f.get(SemanticsProperties.d);
                        if (obj16 == null) {
                            obj16 = null;
                        }
                        str = (String) obj16;
                    } else {
                        str = null;
                    }
                    androidComposeViewAccessibilityDelegateCompat.Q(str, iIntValue2, 32);
                    linkedHashMap6 = linkedHashMap7;
                }
                LinkedHashMap linkedHashMap8 = linkedHashMap6;
                int i20 = arraySet.h;
                for (int i21 = 0; i21 < i20; i21++) {
                    arraySet2.remove(arraySet.g[i21]);
                }
                linkedHashMap8.clear();
                for (Map.Entry entry : androidComposeViewAccessibilityDelegateCompat.v().entrySet()) {
                    SemanticsConfiguration semanticsConfigurationH3 = ((SemanticsNodeWithAdjustedBounds) entry.getValue()).a.h();
                    SemanticsPropertyKey semanticsPropertyKey12 = SemanticsProperties.d;
                    if (semanticsConfigurationH3.f.containsKey(semanticsPropertyKey12) && arraySet2.add(entry.getKey())) {
                        androidComposeViewAccessibilityDelegateCompat.Q((String) ((SemanticsNodeWithAdjustedBounds) entry.getValue()).a.d.c(semanticsPropertyKey12), ((Number) entry.getKey()).intValue(), 16);
                    }
                    linkedHashMap8.put(entry.getKey(), new AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy(((SemanticsNodeWithAdjustedBounds) entry.getValue()).a, androidComposeViewAccessibilityDelegateCompat.v()));
                }
                androidComposeViewAccessibilityDelegateCompat.Q = new AndroidComposeViewAccessibilityDelegateCompat.SemanticsNodeCopy(androidComposeView4.getSemanticsOwner().a(), androidComposeViewAccessibilityDelegateCompat.v());
                androidComposeViewAccessibilityDelegateCompat.R = false;
            }
        };
        this.T = new ArrayList();
        this.U = new Function1<ScrollObservationScope, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ScrollObservationScope scrollObservationScope = (ScrollObservationScope) obj;
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.V;
                if (scrollObservationScope.g.contains(scrollObservationScope)) {
                    AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.g;
                    androidComposeViewAccessibilityDelegateCompat.i.getSnapshotObserver().b(scrollObservationScope, androidComposeViewAccessibilityDelegateCompat.U, new AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(scrollObservationScope, androidComposeViewAccessibilityDelegateCompat));
                }
                return Unit.a;
            }
        };
    }

    public static TextLayoutResult A(SemanticsConfiguration semanticsConfiguration) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        Object obj = semanticsConfiguration.f.get(SemanticsActions.a);
        if (obj == null) {
            obj = null;
        }
        AccessibilityAction accessibilityAction = (AccessibilityAction) obj;
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.b) == null || !((Boolean) function1.i(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    public static final boolean H(ScrollAxisRange scrollAxisRange, float f) {
        Function0 function0 = scrollAxisRange.a;
        if (f >= 0.0f || ((Number) function0.invoke()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.b.invoke()).floatValue();
        }
        return true;
    }

    public static final boolean I(ScrollAxisRange scrollAxisRange) {
        Function0 function0 = scrollAxisRange.a;
        boolean z = scrollAxisRange.c;
        if (((Number) function0.invoke()).floatValue() <= 0.0f || z) {
            return ((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.b.invoke()).floatValue() && z;
        }
        return true;
    }

    public static final boolean J(ScrollAxisRange scrollAxisRange) {
        Function0 function0 = scrollAxisRange.a;
        boolean z = scrollAxisRange.c;
        if (((Number) function0.invoke()).floatValue() >= ((Number) scrollAxisRange.b.invoke()).floatValue() || z) {
            return ((Number) function0.invoke()).floatValue() > 0.0f && z;
        }
        return true;
    }

    public static /* synthetic */ void P(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        androidComposeViewAccessibilityDelegateCompat.O(i, i2, num, null);
    }

    public static CharSequence W(CharSequence charSequence) {
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int i = 100000;
        if (charSequence.length() <= 100000) {
            return charSequence;
        }
        if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
            i = 99999;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i);
        charSequenceSubSequence.getClass();
        return charSequenceSubSequence;
    }

    public static boolean w(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.d.f.get(SemanticsProperties.B);
        if (obj == null) {
            obj = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj;
        LinkedHashMap linkedHashMap = semanticsNode.d.f;
        Object obj2 = linkedHashMap.get(SemanticsProperties.s);
        if (obj2 == null) {
            obj2 = null;
        }
        Role role = (Role) obj2;
        boolean z = toggleableState != null;
        Object obj3 = linkedHashMap.get(SemanticsProperties.A);
        if (((Boolean) (obj3 != null ? obj3 : null)) == null || (role != null && role.a == 4)) {
            return z;
        }
        return true;
    }

    public static String z(SemanticsNode semanticsNode) {
        AnnotatedString annotatedString;
        if (semanticsNode != null) {
            SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
            LinkedHashMap linkedHashMap = semanticsConfiguration.f;
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.a;
            if (linkedHashMap.containsKey(semanticsPropertyKey)) {
                return ListUtilsKt.a((List) semanticsConfiguration.c(semanticsPropertyKey), ",", null, 62);
            }
            if (linkedHashMap.containsKey(SemanticsActions.h)) {
                Object obj = linkedHashMap.get(SemanticsProperties.x);
                if (obj == null) {
                    obj = null;
                }
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                if (annotatedString2 != null) {
                    return annotatedString2.f;
                }
            } else {
                Object obj2 = linkedHashMap.get(SemanticsProperties.u);
                if (obj2 == null) {
                    obj2 = null;
                }
                List list = (List) obj2;
                if (list != null && (annotatedString = (AnnotatedString) CollectionsKt.y(list)) != null) {
                    return annotatedString.f;
                }
            }
        }
        return null;
    }

    public final boolean B() {
        return this.l.isEnabled() && !this.o.isEmpty();
    }

    public final boolean C(SemanticsNode semanticsNode) {
        Object obj = semanticsNode.d.f.get(SemanticsProperties.a);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        return semanticsNode.d.g || (semanticsNode.k() && ((list != null ? (String) CollectionsKt.y(list) : null) != null || y(semanticsNode) != null || x(semanticsNode) != null || w(semanticsNode)));
    }

    public final void D() {
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.E;
        if (contentCaptureSessionCompat == null) {
            return;
        }
        ArrayMap arrayMap = this.F;
        if (!arrayMap.isEmpty()) {
            List listK0 = CollectionsKt.k0(arrayMap.values());
            ArrayList arrayList = new ArrayList(listK0.size());
            int size = listK0.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(((ViewStructureCompat) listK0.get(i)).a);
            }
            contentCaptureSessionCompat.d(arrayList);
            arrayMap.clear();
        }
        ArraySet arraySet = this.G;
        if (arraySet.isEmpty()) {
            return;
        }
        List listK1 = CollectionsKt.k0(arraySet);
        ArrayList arrayList2 = new ArrayList(listK1.size());
        int size2 = listK1.size();
        for (int i2 = 0; i2 < size2; i2++) {
            arrayList2.add(Long.valueOf(((Number) listK1.get(i2)).intValue()));
        }
        contentCaptureSessionCompat.e(CollectionsKt.l0(arrayList2));
        arraySet.clear();
    }

    public final void E(LayoutNode layoutNode) {
        if (this.B.add(layoutNode)) {
            this.C.t(Unit.a);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void G(LifecycleOwner lifecycleOwner) {
        X(this.i.getSemanticsOwner().a());
        D();
    }

    public final int K(int i) {
        if (i == this.i.getSemanticsOwner().a().g) {
            return -1;
        }
        return i;
    }

    public final void L(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List listG = semanticsNode.g(false, true);
        LayoutNode layoutNode = semanticsNode.c;
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) listG.get(i);
            Map mapV = v();
            int i2 = semanticsNode2.g;
            if (mapV.containsKey(Integer.valueOf(i2))) {
                if (!semanticsNodeCopy.c.contains(Integer.valueOf(i2))) {
                    E(layoutNode);
                    return;
                }
                linkedHashSet.add(Integer.valueOf(i2));
            }
        }
        Iterator it = semanticsNodeCopy.c.iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(((Number) it.next()).intValue()))) {
                E(layoutNode);
                return;
            }
        }
        List listG2 = semanticsNode.g(false, true);
        int size2 = listG2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            SemanticsNode semanticsNode3 = (SemanticsNode) listG2.get(i3);
            if (v().containsKey(Integer.valueOf(semanticsNode3.g))) {
                Object obj = this.P.get(Integer.valueOf(semanticsNode3.g));
                obj.getClass();
                L(semanticsNode3, (SemanticsNodeCopy) obj);
            }
        }
    }

    public final void M(SemanticsNode semanticsNode, SemanticsNodeCopy semanticsNodeCopy) {
        List listG = semanticsNode.g(false, true);
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = (SemanticsNode) listG.get(i);
            if (v().containsKey(Integer.valueOf(semanticsNode2.g)) && !semanticsNodeCopy.c.contains(Integer.valueOf(semanticsNode2.g))) {
                X(semanticsNode2);
            }
        }
        LinkedHashMap linkedHashMap = this.P;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!v().containsKey(entry.getKey())) {
                int iIntValue = ((Number) entry.getKey()).intValue();
                Integer numValueOf = Integer.valueOf(iIntValue);
                ArrayMap arrayMap = this.F;
                if (arrayMap.containsKey(numValueOf)) {
                    arrayMap.remove(Integer.valueOf(iIntValue));
                } else {
                    this.G.add(Integer.valueOf(iIntValue));
                }
            }
        }
        List listG2 = semanticsNode.g(false, true);
        int size2 = listG2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SemanticsNode semanticsNode3 = (SemanticsNode) listG2.get(i2);
            Map mapV = v();
            int i3 = semanticsNode3.g;
            if (mapV.containsKey(Integer.valueOf(i3)) && linkedHashMap.containsKey(Integer.valueOf(i3))) {
                Object obj = linkedHashMap.get(Integer.valueOf(i3));
                obj.getClass();
                M(semanticsNode3, (SemanticsNodeCopy) obj);
            }
        }
    }

    public final boolean N(AccessibilityEvent accessibilityEvent) {
        if (!B()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.u = true;
        }
        try {
            return ((Boolean) ((AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1) this.k).i(accessibilityEvent)).booleanValue();
        } finally {
            this.u = false;
        }
    }

    public final boolean O(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        if (!B() && this.E == null) {
            return false;
        }
        AccessibilityEvent accessibilityEventP = p(i, i2);
        if (num != null) {
            accessibilityEventP.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventP.setContentDescription(ListUtilsKt.a(list, ",", null, 62));
        }
        return N(accessibilityEventP);
    }

    public final void Q(String str, int i, int i2) {
        AccessibilityEvent accessibilityEventP = p(K(i), 32);
        accessibilityEventP.setContentChangeTypes(i2);
        if (str != null) {
            accessibilityEventP.getText().add(str);
        }
        N(accessibilityEventP);
    }

    public final void R(int i) {
        PendingTextTraversedEvent pendingTextTraversedEvent = this.H;
        if (pendingTextTraversedEvent != null) {
            SemanticsNode semanticsNode = pendingTextTraversedEvent.a;
            if (i != semanticsNode.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - pendingTextTraversedEvent.f <= 1000) {
                AccessibilityEvent accessibilityEventP = p(K(semanticsNode.g), 131072);
                accessibilityEventP.setFromIndex(pendingTextTraversedEvent.d);
                accessibilityEventP.setToIndex(pendingTextTraversedEvent.e);
                accessibilityEventP.setAction(pendingTextTraversedEvent.b);
                accessibilityEventP.setMovementGranularity(pendingTextTraversedEvent.c);
                accessibilityEventP.getText().add(z(semanticsNode));
                N(accessibilityEventP);
            }
        }
        this.H = null;
    }

    public final void S(LayoutNode layoutNode, ArraySet arraySet) {
        SemanticsConfiguration semanticsConfigurationV;
        LayoutNode layoutNodeC;
        if (layoutNode.K() && !this.i.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            ArraySet arraySet2 = this.B;
            int i = arraySet2.h;
            for (int i2 = 0; i2 < i; i2++) {
                if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.e((LayoutNode) arraySet2.g[i2], layoutNode)) {
                    return;
                }
            }
            if (!layoutNode.F.d(8)) {
                layoutNode = AndroidComposeViewAccessibilityDelegateCompat_androidKt.c(layoutNode, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1.g);
            }
            if (layoutNode == null || (semanticsConfigurationV = layoutNode.v()) == null) {
                return;
            }
            if (!semanticsConfigurationV.g && (layoutNodeC = AndroidComposeViewAccessibilityDelegateCompat_androidKt.c(layoutNode, AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1.g)) != null) {
                layoutNode = layoutNodeC;
            }
            int i3 = layoutNode.g;
            if (arraySet.add(Integer.valueOf(i3))) {
                P(this, K(i3), 2048, 1, 8);
            }
        }
    }

    public final void T(LayoutNode layoutNode) {
        if (layoutNode.K() && !this.i.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int i = layoutNode.g;
            ScrollAxisRange scrollAxisRange = (ScrollAxisRange) this.v.get(Integer.valueOf(i));
            ScrollAxisRange scrollAxisRange2 = (ScrollAxisRange) this.w.get(Integer.valueOf(i));
            if (scrollAxisRange == null && scrollAxisRange2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventP = p(i, 4096);
            if (scrollAxisRange != null) {
                accessibilityEventP.setScrollX((int) ((Number) scrollAxisRange.a.invoke()).floatValue());
                accessibilityEventP.setMaxScrollX((int) ((Number) scrollAxisRange.b.invoke()).floatValue());
            }
            if (scrollAxisRange2 != null) {
                accessibilityEventP.setScrollY((int) ((Number) scrollAxisRange2.a.invoke()).floatValue());
                accessibilityEventP.setMaxScrollY((int) ((Number) scrollAxisRange2.b.invoke()).floatValue());
            }
            N(accessibilityEventP);
        }
    }

    public final boolean U(SemanticsNode semanticsNode, int i, int i2, boolean z) {
        String strZ;
        SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
        int i3 = semanticsNode.g;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsActions.g;
        if (semanticsConfiguration.f.containsKey(semanticsPropertyKey) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.a(semanticsNode)) {
            Function3 function3 = (Function3) ((AccessibilityAction) semanticsNode.d.c(semanticsPropertyKey)).b;
            if (function3 != null) {
                return ((Boolean) function3.g(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.z) && (strZ = z(semanticsNode)) != null) {
            if (i < 0 || i != i2 || i2 > strZ.length()) {
                i = -1;
            }
            this.z = i;
            boolean z2 = strZ.length() > 0;
            N(q(K(i3), z2 ? Integer.valueOf(this.z) : null, z2 ? Integer.valueOf(this.z) : null, z2 ? Integer.valueOf(strZ.length()) : null, strZ));
            R(i3);
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ba A[EDGE_INSN: B:28:0x00ba->B:29:0x00ce BREAK  A[LOOP:2: B:17:0x0052->B:27:0x00b7]] */
    public final ArrayList V(ArrayList arrayList, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            r((SemanticsNode) arrayList.get(i), arrayList2, linkedHashMap);
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size() - 1;
        if (size2 >= 0) {
            int i2 = 0;
            while (true) {
                SemanticsNode semanticsNode = (SemanticsNode) arrayList2.get(i2);
                if (i2 == 0) {
                    arrayList3.add(new Pair(semanticsNode.f(), CollectionsKt.N(semanticsNode)));
                    break;
                }
                float f = semanticsNode.f().b;
                float f2 = semanticsNode.f().d;
                boolean z2 = f >= f2;
                int size3 = arrayList3.size() - 1;
                if (size3 < 0) {
                    arrayList3.add(new Pair(semanticsNode.f(), CollectionsKt.N(semanticsNode)));
                    break;
                }
                int i3 = 0;
                while (true) {
                    Rect rect = (Rect) ((Pair) arrayList3.get(i3)).f;
                    float f3 = rect.b;
                    float f4 = rect.d;
                    boolean z3 = f3 >= f4;
                    if (!z2 && !z3 && Math.max(f, f3) < Math.min(f2, f4)) {
                        arrayList3.set(i3, new Pair(new Rect(Math.max(rect.a, 0.0f), Math.max(rect.b, f), Math.min(rect.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((Pair) arrayList3.get(i3)).g));
                        ((List) ((Pair) arrayList3.get(i3)).g).add(semanticsNode);
                        break;
                    }
                    if (i3 == size3) {
                        arrayList3.add(new Pair(semanticsNode.f(), CollectionsKt.N(semanticsNode)));
                        break;
                    }
                    i3++;
                }
                if (i2 == size2) {
                    break;
                }
                i2++;
            }
        }
        CollectionsKt.Z(arrayList3, TopBottomBoundsComparator.f);
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        for (int i4 = 0; i4 < size4; i4++) {
            Pair pair = (Pair) arrayList3.get(i4);
            List list = (List) pair.g;
            Comparator comparator = z ? RtlBoundsComparator.f : LtrBoundsComparator.f;
            LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
            final AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1 androidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1 = new AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1(comparator);
            CollectionsKt.Z(list, new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int iCompare = androidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1.compare(obj, obj2);
                    return iCompare != 0 ? iCompare : ComparisonsKt.a(Integer.valueOf(((SemanticsNode) obj).g), Integer.valueOf(((SemanticsNode) obj2).g));
                }
            });
            arrayList4.addAll((Collection) pair.g);
        }
        CollectionsKt.Z(arrayList4, new Comparator() { // from class: androidx.compose.ui.platform.a
            public final /* synthetic */ Function2 f = AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2.g;

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int[] iArr = AndroidComposeViewAccessibilityDelegateCompat.V;
                return ((Number) this.f.invoke(obj, obj2)).intValue();
            }
        });
        int size5 = 0;
        while (size5 <= arrayList4.size() - 1) {
            List list2 = (List) linkedHashMap.get(Integer.valueOf(((SemanticsNode) arrayList4.get(size5)).g));
            if (list2 != null) {
                if (C((SemanticsNode) arrayList4.get(size5))) {
                    size5++;
                } else {
                    arrayList4.remove(size5);
                }
                arrayList4.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void X(SemanticsNode semanticsNode) {
        Function1 function1;
        AutofillId autofillIdA;
        NodeCoordinator nodeCoordinatorC;
        String strB;
        Function1 function2;
        if (this.E == null) {
            return;
        }
        LinkedHashMap linkedHashMap = semanticsNode.d.f;
        int i = semanticsNode.g;
        Object obj = linkedHashMap.get(SemanticsProperties.w);
        ViewStructureCompat viewStructureCompat = null;
        viewStructureCompat = null;
        viewStructureCompat = null;
        if (obj == null) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (this.p == TranslateStatus.f && Intrinsics.a(bool, Boolean.TRUE)) {
            Object obj2 = linkedHashMap.get(SemanticsActions.j);
            if (obj2 == null) {
                obj2 = null;
            }
            AccessibilityAction accessibilityAction = (AccessibilityAction) obj2;
            if (accessibilityAction != null && (function2 = (Function1) accessibilityAction.b) != null) {
            }
        } else if (this.p == TranslateStatus.g && Intrinsics.a(bool, Boolean.FALSE)) {
            Object obj3 = linkedHashMap.get(SemanticsActions.j);
            if (obj3 == null) {
                obj3 = null;
            }
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) obj3;
            if (accessibilityAction2 != null && (function1 = (Function1) accessibilityAction2.b) != null) {
            }
        }
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.E;
        if (contentCaptureSessionCompat != null) {
            AutofillIdCompat autofillIdCompatA = ViewCompatShims.a(this.i);
            SemanticsNode semanticsNodeI = semanticsNode.i();
            if (semanticsNodeI != null) {
                autofillIdA = contentCaptureSessionCompat.a(semanticsNodeI.g);
                if (autofillIdA != null) {
                }
            } else {
                autofillIdA = autofillIdCompatA.a;
            }
            ViewStructureCompat viewStructureCompatB = contentCaptureSessionCompat.b(autofillIdA, i);
            SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
            LinkedHashMap linkedHashMap2 = semanticsConfiguration.f;
            if (!linkedHashMap2.containsKey(SemanticsProperties.C)) {
                Object obj4 = linkedHashMap2.get(SemanticsProperties.u);
                if (obj4 == null) {
                    obj4 = null;
                }
                List list = (List) obj4;
                if (list != null) {
                    viewStructureCompatB.a("android.widget.TextView");
                    viewStructureCompatB.d(ListUtilsKt.a(list, "\n", null, 62));
                }
                Object obj5 = linkedHashMap2.get(SemanticsProperties.x);
                if (obj5 == null) {
                    obj5 = null;
                }
                AnnotatedString annotatedString = (AnnotatedString) obj5;
                if (annotatedString != null) {
                    viewStructureCompatB.a("android.widget.EditText");
                    viewStructureCompatB.d(annotatedString);
                }
                Object obj6 = linkedHashMap2.get(SemanticsProperties.a);
                if (obj6 == null) {
                    obj6 = null;
                }
                List list2 = (List) obj6;
                if (list2 != null) {
                    viewStructureCompatB.b(ListUtilsKt.a(list2, "\n", null, 62));
                }
                Object obj7 = linkedHashMap2.get(SemanticsProperties.s);
                if (obj7 == null) {
                    obj7 = null;
                }
                Role role = (Role) obj7;
                if (role != null && (strB = AndroidComposeViewAccessibilityDelegateCompat_androidKt.b(role.a)) != null) {
                    viewStructureCompatB.a(strB);
                }
                TextLayoutResult textLayoutResultA = A(semanticsConfiguration);
                if (textLayoutResultA != null) {
                    TextLayoutInput textLayoutInput = textLayoutResultA.a;
                    TextStyle textStyle = textLayoutInput.b;
                    Density density = textLayoutInput.g;
                    viewStructureCompatB.e(density.getH() * density.getG() * TextUnit.c(textStyle.a.fontSize));
                }
                SemanticsNode semanticsNodeI2 = semanticsNode.i();
                Rect rectR = Rect.e;
                if (semanticsNodeI2 != null && (nodeCoordinatorC = semanticsNode.c()) != null) {
                    NodeCoordinator nodeCoordinator = nodeCoordinatorC.Q0().r ? nodeCoordinatorC : null;
                    if (nodeCoordinator != null) {
                        rectR = DelegatableNodeKt.d(semanticsNodeI2.a, 8).r(nodeCoordinator, true);
                    }
                }
                viewStructureCompatB.c((int) rectR.a, (int) rectR.b, (int) rectR.g(), (int) rectR.d());
                viewStructureCompat = viewStructureCompatB;
            }
        }
        if (viewStructureCompat != null) {
            Integer numValueOf = Integer.valueOf(i);
            ArraySet arraySet = this.G;
            if (arraySet.contains(numValueOf)) {
                arraySet.remove(Integer.valueOf(i));
            } else {
                this.F.put(Integer.valueOf(i), viewStructureCompat);
            }
        }
        List listG = semanticsNode.g(false, true);
        int size = listG.size();
        for (int i2 = 0; i2 < size; i2++) {
            X((SemanticsNode) listG.get(i2));
        }
    }

    public final void Y(SemanticsNode semanticsNode) {
        if (this.E == null) {
            return;
        }
        int i = semanticsNode.g;
        Integer numValueOf = Integer.valueOf(i);
        ArrayMap arrayMap = this.F;
        if (arrayMap.containsKey(numValueOf)) {
            arrayMap.remove(Integer.valueOf(i));
        } else {
            this.G.add(Integer.valueOf(i));
        }
        List listG = semanticsNode.g(false, true);
        int size = listG.size();
        for (int i2 = 0; i2 < size; i2++) {
            Y((SemanticsNode) listG.get(i2));
        }
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final AccessibilityNodeProviderCompat b(View view) {
        return this.r;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d8  */
    public final void l(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        SemanticsNode semanticsNode;
        long jE;
        RectF rectF;
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) v().get(Integer.valueOf(i));
        if (semanticsNodeWithAdjustedBounds == null || (semanticsNode = semanticsNodeWithAdjustedBounds.a) == null) {
            return;
        }
        SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
        LinkedHashMap linkedHashMap = semanticsConfiguration.f;
        String strZ = z(semanticsNode);
        if (Intrinsics.a(str, this.M)) {
            Integer num = (Integer) this.K.get(Integer.valueOf(i));
            if (num != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
                return;
            }
            return;
        }
        if (Intrinsics.a(str, this.N)) {
            Integer num2 = (Integer) this.L.get(Integer.valueOf(i));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!linkedHashMap.containsKey(SemanticsActions.a) || bundle == null || !Intrinsics.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.t;
            if (!linkedHashMap.containsKey(semanticsPropertyKey) || bundle == null || !Intrinsics.a(str, "androidx.compose.ui.semantics.testTag")) {
                if (Intrinsics.a(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, semanticsNode.g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(semanticsPropertyKey);
                String str2 = (String) (obj != null ? obj : null);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i3 > 0 && i2 >= 0) {
            if (i2 < (strZ != null ? strZ.length() : Integer.MAX_VALUE)) {
                TextLayoutResult textLayoutResultA = A(semanticsConfiguration);
                if (textLayoutResultA == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = i2 + i4;
                    if (i5 >= textLayoutResultA.a.a.f.length()) {
                        arrayList.add(null);
                    } else {
                        Rect rectB = textLayoutResultA.b(i5);
                        NodeCoordinator nodeCoordinatorC = semanticsNode.c();
                        if (nodeCoordinatorC == null) {
                            jE = Offset.b;
                        } else {
                            if (!nodeCoordinatorC.Q0().r) {
                                nodeCoordinatorC = null;
                            }
                            if (nodeCoordinatorC != null) {
                                jE = LayoutCoordinatesKt.e(nodeCoordinatorC);
                            } else {
                                jE = Offset.b;
                            }
                        }
                        Rect rectK = rectB.k(jE);
                        Rect rectE = semanticsNode.e();
                        Rect rectH = rectK.i(rectE) ? rectK.h(rectE) : null;
                        if (rectH != null) {
                            long jA = OffsetKt.a(rectH.a, rectH.b);
                            AndroidComposeView androidComposeView = this.i;
                            long jD = androidComposeView.D(jA);
                            long jD2 = androidComposeView.D(OffsetKt.a(rectH.c, rectH.d));
                            rectF = new RectF(Offset.d(jD), Offset.e(jD), Offset.d(jD2), Offset.e(jD2));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                }
                accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    public final android.graphics.Rect m(SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds) {
        android.graphics.Rect rect = semanticsNodeWithAdjustedBounds.b;
        long jA = OffsetKt.a(rect.left, rect.top);
        AndroidComposeView androidComposeView = this.i;
        long jD = androidComposeView.D(jA);
        long jD2 = androidComposeView.D(OffsetKt.a(rect.right, rect.bottom));
        return new android.graphics.Rect((int) Math.floor(Offset.d(jD)), (int) Math.floor(Offset.e(jD)), (int) Math.ceil(Offset.d(jD2)), (int) Math.ceil(Offset.e(jD2)));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0075 A[Catch: all -> 0x0087, TRY_LEAVE, TryCatch #1 {all -> 0x0087, blocks: (B:24:0x005a, B:28:0x006d, B:30:0x0075, B:36:0x0083, B:39:0x008b, B:41:0x0091, B:43:0x0096, B:44:0x00a5, B:46:0x00ac, B:47:0x00b5, B:23:0x004f), top: B:56:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:33:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0083 A[Catch: all -> 0x0087, TRY_ENTER, TryCatch #1 {all -> 0x0087, blocks: (B:24:0x005a, B:28:0x006d, B:30:0x0075, B:36:0x0083, B:39:0x008b, B:41:0x0091, B:43:0x0096, B:44:0x00a5, B:46:0x00ac, B:47:0x00b5, B:23:0x004f), top: B:56:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:41:0x0091 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:24:0x005a, B:28:0x006d, B:30:0x0075, B:36:0x0083, B:39:0x008b, B:41:0x0091, B:43:0x0096, B:44:0x00a5, B:46:0x00ac, B:47:0x00b5, B:23:0x004f), top: B:56:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0096 A[Catch: all -> 0x0087, LOOP:0: B:42:0x0094->B:43:0x0096, LOOP_END, TryCatch #1 {all -> 0x0087, blocks: (B:24:0x005a, B:28:0x006d, B:30:0x0075, B:36:0x0083, B:39:0x008b, B:41:0x0091, B:43:0x0096, B:44:0x00a5, B:46:0x00ac, B:47:0x00b5, B:23:0x004f), top: B:56:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ac A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:24:0x005a, B:28:0x006d, B:30:0x0075, B:36:0x0083, B:39:0x008b, B:41:0x0091, B:43:0x0096, B:44:0x00a5, B:46:0x00ac, B:47:0x00b5, B:23:0x004f), top: B:56:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00d3 -> B:24:0x005a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object n(kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.n(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean o(boolean z, int i, long j) {
        SemanticsPropertyKey semanticsPropertyKey;
        if (Intrinsics.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            Collection collectionValues = v().values();
            if (!Offset.b(j, Offset.d)) {
                if (Float.isNaN(Offset.d(j)) || Float.isNaN(Offset.e(j))) {
                    j.m("Offset argument contained a NaN value.");
                } else {
                    if (z) {
                        semanticsPropertyKey = SemanticsProperties.p;
                    } else {
                        if (z) {
                            y5.d();
                            return false;
                        }
                        semanticsPropertyKey = SemanticsProperties.o;
                    }
                    Collection<SemanticsNodeWithAdjustedBounds> collection = collectionValues;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        for (SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds : collection) {
                            android.graphics.Rect rect = semanticsNodeWithAdjustedBounds.b;
                            float f = rect.left;
                            float f2 = rect.top;
                            float f3 = rect.right;
                            float f4 = rect.bottom;
                            if (Offset.d(j) >= f && Offset.d(j) < f3 && Offset.e(j) >= f2 && Offset.e(j) < f4) {
                                Object obj = semanticsNodeWithAdjustedBounds.a.h().f.get(semanticsPropertyKey);
                                if (obj == null) {
                                    obj = null;
                                }
                                ScrollAxisRange scrollAxisRange = (ScrollAxisRange) obj;
                                if (scrollAxisRange != null) {
                                    boolean z2 = scrollAxisRange.c;
                                    int i2 = z2 ? -i : i;
                                    if (i == 0 && z2) {
                                        i2 = -1;
                                    }
                                    Function0 function0 = scrollAxisRange.a;
                                    if (i2 < 0) {
                                        if (((Number) function0.invoke()).floatValue() > 0.0f) {
                                            return true;
                                        }
                                    } else if (((Number) function0.invoke()).floatValue() < ((Number) scrollAxisRange.b.invoke()).floatValue()) {
                                        return true;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final AccessibilityEvent p(int i, int i2) {
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i2);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        AndroidComposeView androidComposeView = this.i;
        accessibilityEventObtain.setPackageName(androidComposeView.getContext().getPackageName());
        accessibilityEventObtain.setSource(androidComposeView, i);
        if (B() && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) v().get(Integer.valueOf(i))) != null) {
            accessibilityEventObtain.setPassword(semanticsNodeWithAdjustedBounds.a.h().f.containsKey(SemanticsProperties.C));
        }
        return accessibilityEventObtain;
    }

    public final AccessibilityEvent q(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventP = p(i, 8192);
        if (num != null) {
            accessibilityEventP.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventP.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventP.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventP.getText().add(charSequence);
        }
        return accessibilityEventP;
    }

    public final void r(SemanticsNode semanticsNode, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        LayoutNode layoutNode = semanticsNode.c;
        int i = semanticsNode.g;
        boolean z = layoutNode.z == LayoutDirection.g;
        boolean zBooleanValue = ((Boolean) semanticsNode.h().e(SemanticsProperties.l, AndroidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1.g)).booleanValue();
        if ((zBooleanValue || C(semanticsNode)) && v().keySet().contains(Integer.valueOf(i))) {
            arrayList.add(semanticsNode);
        }
        boolean z2 = semanticsNode.b;
        if (zBooleanValue) {
            linkedHashMap.put(Integer.valueOf(i), V(new ArrayList(semanticsNode.g(!z2, false)), z));
            return;
        }
        List listG = semanticsNode.g(!z2, false);
        int size = listG.size();
        for (int i2 = 0; i2 < size; i2++) {
            r((SemanticsNode) listG.get(i2), arrayList, linkedHashMap);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void s(LifecycleOwner lifecycleOwner) {
        Y(this.i.getSemanticsOwner().a());
        D();
    }

    public final int t(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
        if (!semanticsConfiguration.f.containsKey(SemanticsProperties.a)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.y;
            if (semanticsConfiguration.f.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration.c(semanticsPropertyKey)).a & 4294967295L);
            }
        }
        return this.z;
    }

    public final int u(SemanticsNode semanticsNode) {
        SemanticsConfiguration semanticsConfiguration = semanticsNode.d;
        if (!semanticsConfiguration.f.containsKey(SemanticsProperties.a)) {
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.y;
            if (semanticsConfiguration.f.containsKey(semanticsPropertyKey)) {
                return (int) (((TextRange) semanticsConfiguration.c(semanticsPropertyKey)).a >> 32);
            }
        }
        return this.z;
    }

    public final Map v() {
        if (this.D) {
            this.D = false;
            SemanticsNode semanticsNodeA = this.i.getSemanticsOwner().a();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LayoutNode layoutNode = semanticsNodeA.c;
            if (layoutNode.L() && layoutNode.K()) {
                Rect rectE = semanticsNodeA.e();
                AndroidComposeViewAccessibilityDelegateCompat_androidKt.d(new Region(MathKt.b(rectE.a), MathKt.b(rectE.b), MathKt.b(rectE.c), MathKt.b(rectE.d)), semanticsNodeA, linkedHashMap, semanticsNodeA, new Region());
            }
            this.I = linkedHashMap;
            if (B()) {
                HashMap map = this.K;
                map.clear();
                HashMap map2 = this.L;
                map2.clear();
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) v().get(-1);
                SemanticsNode semanticsNode = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.a : null;
                semanticsNode.getClass();
                int i = 1;
                ArrayList arrayListV = V(CollectionsKt.N(semanticsNode), semanticsNode.c.z == LayoutDirection.g);
                int size = arrayListV.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((SemanticsNode) arrayListV.get(i - 1)).g;
                        int i3 = ((SemanticsNode) arrayListV.get(i)).g;
                        map2.put(l.h(i3, map, Integer.valueOf(i2), i3), Integer.valueOf(i2));
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.I;
    }

    public final String x(SemanticsNode semanticsNode) {
        int iC;
        Object string = semanticsNode.d.f.get(SemanticsProperties.b);
        if (string == null) {
            string = null;
        }
        LinkedHashMap linkedHashMap = semanticsNode.d.f;
        Object obj = linkedHashMap.get(SemanticsProperties.B);
        if (obj == null) {
            obj = null;
        }
        ToggleableState toggleableState = (ToggleableState) obj;
        Object obj2 = linkedHashMap.get(SemanticsProperties.s);
        if (obj2 == null) {
            obj2 = null;
        }
        Role role = (Role) obj2;
        AndroidComposeView androidComposeView = this.i;
        if (toggleableState != null) {
            int iOrdinal = toggleableState.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 && string == null) {
                        string = androidComposeView.getContext().getResources().getString(R.string.indeterminate);
                    }
                } else if (role != null && role.a == 2 && string == null) {
                    string = androidComposeView.getContext().getResources().getString(R.string.off);
                }
            } else if (role != null && role.a == 2 && string == null) {
                string = androidComposeView.getContext().getResources().getString(R.string.on);
            }
        }
        Object obj3 = linkedHashMap.get(SemanticsProperties.A);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((role == null || role.a != 4) && string == null) {
                string = zBooleanValue ? androidComposeView.getContext().getResources().getString(R.string.selected) : androidComposeView.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(SemanticsProperties.c);
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) (obj4 != null ? obj4 : null);
        if (progressBarRangeInfo != null) {
            if (progressBarRangeInfo != ProgressBarRangeInfo.d) {
                if (string == null) {
                    ClosedFloatingPointRange closedFloatingPointRange = progressBarRangeInfo.b;
                    float fB = RangesKt.b(((Number) closedFloatingPointRange.c()).floatValue() - ((Number) closedFloatingPointRange.b()).floatValue() == 0.0f ? 0.0f : (progressBarRangeInfo.a - ((Number) closedFloatingPointRange.b()).floatValue()) / (((Number) closedFloatingPointRange.c()).floatValue() - ((Number) closedFloatingPointRange.b()).floatValue()), 0.0f, 1.0f);
                    if (fB == 0.0f) {
                        iC = 0;
                    } else {
                        iC = fB == 1.0f ? 100 : RangesKt.c(MathKt.b(fB * 100.0f), 1, 99);
                    }
                    string = androidComposeView.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(iC));
                }
            } else if (string == null) {
                string = androidComposeView.getContext().getResources().getString(R.string.in_progress);
            }
        }
        return (String) string;
    }

    public final SpannableString y(SemanticsNode semanticsNode) {
        AnnotatedString annotatedString;
        AndroidComposeView androidComposeView = this.i;
        androidComposeView.getFontFamilyResolver();
        Object obj = semanticsNode.d.f.get(SemanticsProperties.x);
        SpannableString spannableStringA = null;
        if (obj == null) {
            obj = null;
        }
        AnnotatedString annotatedString2 = (AnnotatedString) obj;
        URLSpanCache uRLSpanCache = this.O;
        SpannableString spannableString = (SpannableString) W(annotatedString2 != null ? AndroidAccessibilitySpannableString_androidKt.a(annotatedString2, androidComposeView.getDensity(), uRLSpanCache) : null);
        Object obj2 = semanticsNode.d.f.get(SemanticsProperties.u);
        if (obj2 == null) {
            obj2 = null;
        }
        List list = (List) obj2;
        if (list != null && (annotatedString = (AnnotatedString) CollectionsKt.y(list)) != null) {
            spannableStringA = AndroidAccessibilitySpannableString_androidKt.a(annotatedString, androidComposeView.getDensity(), uRLSpanCache);
        }
        return spannableString == null ? (SpannableString) W(spannableStringA) : spannableString;
    }
}
