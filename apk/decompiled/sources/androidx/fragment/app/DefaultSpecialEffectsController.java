package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.activity.BackEventCompat;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.motobuds.R;
import defpackage.j;
import defpackage.q;
import java.util.ArrayList;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001:\b\u0002\u0003\u0004\u0005\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController;", "Landroidx/fragment/app/SpecialEffectsController;", "AnimationEffect", "AnimationInfo", "AnimatorEffect", "Api24Impl", "Api26Impl", "SpecialEffectsInfo", "TransitionEffect", "TransitionInfo", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DefaultSpecialEffectsController extends SpecialEffectsController {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class AnimationEffect extends SpecialEffectsController.Effect {
        public final AnimationInfo c;

        public AnimationEffect(AnimationInfo animationInfo) {
            this.c = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void b(ViewGroup viewGroup) {
            viewGroup.getClass();
            SpecialEffectsController.Operation operation = this.c.a;
            View view = operation.c.O;
            view.clearAnimation();
            viewGroup.endViewTransition(view);
            operation.c(this);
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has been cancelled.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void c(final ViewGroup viewGroup) {
            viewGroup.getClass();
            AnimationInfo animationInfo = this.c;
            final SpecialEffectsController.Operation operation = animationInfo.a;
            if (animationInfo.a()) {
                operation.c(this);
                return;
            }
            Context context = viewGroup.getContext();
            final View view = operation.c.O;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animationOrAnimatorB = animationInfo.b(context);
            if (animationOrAnimatorB == null) {
                j.m("Required value was null.");
                return;
            }
            Animation animation = animationOrAnimatorB.a;
            if (animation == null) {
                j.m("Required value was null.");
                return;
            }
            if (operation.a != SpecialEffectsController.Operation.State.f) {
                view.startAnimation(animation);
                operation.c(this);
                return;
            }
            viewGroup.startViewTransition(view);
            FragmentAnim.EndViewTransitionAnimation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation, viewGroup, view);
            endViewTransitionAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimationEffect$onCommit$1
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation2) {
                    animation2.getClass();
                    final ViewGroup viewGroup2 = viewGroup;
                    final View view2 = view;
                    final DefaultSpecialEffectsController.AnimationEffect animationEffect = this;
                    viewGroup2.post(new Runnable() { // from class: androidx.fragment.app.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup viewGroup3 = viewGroup2;
                            viewGroup3.getClass();
                            viewGroup3.endViewTransition(view2);
                            DefaultSpecialEffectsController.AnimationEffect animationEffect2 = animationEffect;
                            animationEffect2.c.a.c(animationEffect2);
                        }
                    });
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "Animation from operation " + operation + " has ended.");
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation2) {
                    animation2.getClass();
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation2) {
                    animation2.getClass();
                    if (FragmentManager.P(2)) {
                        Log.v("FragmentManager", "Animation from operation " + operation + " has reached onAnimationStart.");
                    }
                }
            });
            view.startAnimation(endViewTransitionAnimation);
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Animation from operation " + operation + " has started.");
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class AnimationInfo extends SpecialEffectsInfo {
        public final boolean b;
        public boolean c;
        public FragmentAnim.AnimationOrAnimator d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, boolean z) {
            super(operation);
            operation.getClass();
            this.b = z;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0026  */
        /* JADX WARN: Code duplicated, block: B:80:0x00e4 A[Catch: RuntimeException -> 0x00ea, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x00ea, blocks: (B:78:0x00de, B:80:0x00e4), top: B:91:0x00de }] */
        public final FragmentAnim.AnimationOrAnimator b(Context context) {
            int i;
            FragmentAnim.AnimationOrAnimator animationOrAnimator;
            Animator animatorLoadAnimator;
            int iA;
            if (this.c) {
                return this.d;
            }
            SpecialEffectsController.Operation operation = this.a;
            Fragment fragment = operation.c;
            boolean z = operation.a == SpecialEffectsController.Operation.State.g;
            Fragment.AnimationInfo animationInfo = fragment.R;
            int i2 = animationInfo == null ? 0 : animationInfo.f;
            if (this.b) {
                if (z) {
                    if (animationInfo == null) {
                        i = 0;
                    } else {
                        i = animationInfo.d;
                    }
                } else if (animationInfo == null) {
                    i = 0;
                } else {
                    i = animationInfo.e;
                }
            } else if (z) {
                if (animationInfo == null) {
                    i = 0;
                } else {
                    i = animationInfo.b;
                }
            } else if (animationInfo == null) {
                i = 0;
            } else {
                i = animationInfo.c;
            }
            fragment.g0(0, 0, 0, 0);
            ViewGroup viewGroup = fragment.N;
            FragmentAnim.AnimationOrAnimator animationOrAnimator2 = null;
            if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
                fragment.N.setTag(R.id.visible_removing_fragment_view_tag, null);
            }
            ViewGroup viewGroup2 = fragment.N;
            if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
                if (i == 0 && i2 != 0) {
                    if (i2 == 4097) {
                        iA = z ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                    } else if (i2 == 8194) {
                        iA = z ? R.animator.fragment_close_enter : R.animator.fragment_close_exit;
                    } else if (i2 == 8197) {
                        iA = z ? FragmentAnim.a(context, android.R.attr.activityCloseEnterAnimation) : FragmentAnim.a(context, android.R.attr.activityCloseExitAnimation);
                    } else if (i2 == 4099) {
                        iA = z ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit;
                    } else if (i2 != 4100) {
                        iA = -1;
                    } else {
                        iA = z ? FragmentAnim.a(context, android.R.attr.activityOpenEnterAnimation) : FragmentAnim.a(context, android.R.attr.activityOpenExitAnimation);
                    }
                    i = iA;
                }
                if (i != 0) {
                    boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(i));
                    if (zEquals) {
                        try {
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, i);
                            if (animationLoadAnimation != null) {
                                animationOrAnimator = new FragmentAnim.AnimationOrAnimator(animationLoadAnimation);
                                animationOrAnimator2 = animationOrAnimator;
                            }
                        } catch (Resources.NotFoundException e) {
                            throw e;
                        } catch (RuntimeException unused) {
                            try {
                                animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                                if (animatorLoadAnimator != null) {
                                    animationOrAnimator = new FragmentAnim.AnimationOrAnimator(animatorLoadAnimator);
                                    animationOrAnimator2 = animationOrAnimator;
                                }
                            } catch (RuntimeException e2) {
                                if (zEquals) {
                                    throw e2;
                                }
                                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, i);
                                if (animationLoadAnimation2 != null) {
                                    animationOrAnimator2 = new FragmentAnim.AnimationOrAnimator(animationLoadAnimation2);
                                }
                            }
                        }
                    } else {
                        animatorLoadAnimator = AnimatorInflater.loadAnimator(context, i);
                        if (animatorLoadAnimator != null) {
                            animationOrAnimator = new FragmentAnim.AnimationOrAnimator(animatorLoadAnimator);
                            animationOrAnimator2 = animationOrAnimator;
                        }
                    }
                }
            }
            this.d = animationOrAnimator2;
            this.c = true;
            return animationOrAnimator2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimatorEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class AnimatorEffect extends SpecialEffectsController.Effect {
        public final AnimationInfo c;
        public AnimatorSet d;

        public AnimatorEffect(AnimationInfo animationInfo) {
            this.c = animationInfo;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void b(ViewGroup viewGroup) {
            viewGroup.getClass();
            AnimatorSet animatorSet = this.d;
            SpecialEffectsController.Operation operation = this.c.a;
            if (animatorSet == null) {
                operation.c(this);
                return;
            }
            if (operation.g) {
                Api26Impl.a.a(animatorSet);
            } else {
                animatorSet.end();
            }
            if (FragmentManager.P(2)) {
                StringBuilder sb = new StringBuilder("Animator from operation ");
                sb.append(operation);
                sb.append(" has been canceled");
                sb.append(operation.g ? " with seeking." : ".");
                sb.append(' ');
                Log.v("FragmentManager", sb.toString());
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void c(ViewGroup viewGroup) {
            viewGroup.getClass();
            SpecialEffectsController.Operation operation = this.c.a;
            AnimatorSet animatorSet = this.d;
            if (animatorSet == null) {
                operation.c(this);
                return;
            }
            animatorSet.start();
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Animator from operation " + operation + " has started.");
            }
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void d(BackEventCompat backEventCompat, ViewGroup viewGroup) {
            backEventCompat.getClass();
            viewGroup.getClass();
            SpecialEffectsController.Operation operation = this.c.a;
            AnimatorSet animatorSet = this.d;
            if (animatorSet == null) {
                operation.c(this);
                return;
            }
            if (Build.VERSION.SDK_INT < 34 || !operation.c.s) {
                return;
            }
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Adding BackProgressCallbacks for Animators to operation " + operation);
            }
            long jA = Api24Impl.a.a(animatorSet);
            long j = (long) (backEventCompat.c * jA);
            if (j == 0) {
                j = 1;
            }
            if (j == jA) {
                j = jA - 1;
            }
            if (FragmentManager.P(2)) {
                Log.v("FragmentManager", "Setting currentPlayTime to " + j + " for Animator " + animatorSet + " on operation " + operation);
            }
            Api26Impl.a.b(animatorSet, j);
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void e(final ViewGroup viewGroup) {
            final AnimatorEffect animatorEffect;
            viewGroup.getClass();
            AnimationInfo animationInfo = this.c;
            if (animationInfo.a()) {
                return;
            }
            Context context = viewGroup.getContext();
            context.getClass();
            FragmentAnim.AnimationOrAnimator animationOrAnimatorB = animationInfo.b(context);
            this.d = animationOrAnimatorB != null ? animationOrAnimatorB.b : null;
            final SpecialEffectsController.Operation operation = animationInfo.a;
            Fragment fragment = operation.c;
            final boolean z = operation.a == SpecialEffectsController.Operation.State.h;
            final View view = fragment.O;
            viewGroup.startViewTransition(view);
            AnimatorSet animatorSet = this.d;
            if (animatorSet != null) {
                animatorEffect = this;
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.DefaultSpecialEffectsController$AnimatorEffect$onStart$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        animator.getClass();
                        ViewGroup viewGroup2 = viewGroup;
                        View view2 = view;
                        viewGroup2.endViewTransition(view2);
                        boolean z2 = z;
                        SpecialEffectsController.Operation operation2 = operation;
                        if (z2) {
                            SpecialEffectsController.Operation.State state = operation2.a;
                            view2.getClass();
                            state.a(view2, viewGroup2);
                        }
                        DefaultSpecialEffectsController.AnimatorEffect animatorEffect2 = animatorEffect;
                        animatorEffect2.c.a.c(animatorEffect2);
                        if (FragmentManager.P(2)) {
                            Log.v("FragmentManager", "Animator from operation " + operation2 + " has ended.");
                        }
                    }
                });
            } else {
                animatorEffect = this;
            }
            AnimatorSet animatorSet2 = animatorEffect.d;
            if (animatorSet2 != null) {
                animatorSet2.setTarget(view);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$Api24Impl;", "", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)J", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Api24Impl {
        public static final Api24Impl a = new Api24Impl();

        @DoNotInline
        public final long a(@NotNull AnimatorSet animatorSet) {
            animatorSet.getClass();
            return animatorSet.getTotalDuration();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RequiresApi
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$Api26Impl;", "", "Landroid/animation/AnimatorSet;", "animatorSet", "", "a", "(Landroid/animation/AnimatorSet;)V", "", "time", "b", "(Landroid/animation/AnimatorSet;J)V", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Api26Impl {
        public static final Api26Impl a = new Api26Impl();

        @DoNotInline
        public final void a(@NotNull AnimatorSet animatorSet) {
            animatorSet.getClass();
            animatorSet.reverse();
        }

        @DoNotInline
        public final void b(@NotNull AnimatorSet animatorSet, long time) {
            animatorSet.getClass();
            animatorSet.setCurrentPlayTime(time);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0010\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static class SpecialEffectsInfo {
        public final SpecialEffectsController.Operation a;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation) {
            operation.getClass();
            this.a = operation;
        }

        public final boolean a() {
            SpecialEffectsController.Operation operation = this.a;
            View view = operation.c.O;
            SpecialEffectsController.Operation.State stateA = view != null ? SpecialEffectsController.Operation.State.Companion.a(view) : null;
            SpecialEffectsController.Operation.State state = operation.a;
            if (stateA == state) {
                return true;
            }
            SpecialEffectsController.Operation.State state2 = SpecialEffectsController.Operation.State.g;
            return (stateA == state2 || state == state2) ? false : true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionEffect;", "Landroidx/fragment/app/SpecialEffectsController$Effect;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class TransitionEffect extends SpecialEffectsController.Effect {
        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final boolean a() {
            throw null;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void b(ViewGroup viewGroup) {
            viewGroup.getClass();
            throw null;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void c(ViewGroup viewGroup) {
            throw null;
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void d(BackEventCompat backEventCompat, ViewGroup viewGroup) {
            backEventCompat.getClass();
            viewGroup.getClass();
        }

        @Override // androidx.fragment.app.SpecialEffectsController.Effect
        public final void e(ViewGroup viewGroup) {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class TransitionInfo extends SpecialEffectsInfo {
    }

    @Override // androidx.fragment.app.SpecialEffectsController
    public final void b(ArrayList arrayList, boolean z) {
        Object obj;
        SpecialEffectsController.Operation.State state;
        Object obj2;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            obj = null;
            state = SpecialEffectsController.Operation.State.g;
            if (i >= size) {
                obj2 = null;
                break;
            }
            obj2 = arrayList.get(i);
            i++;
            SpecialEffectsController.Operation operation = (SpecialEffectsController.Operation) obj2;
            View view = operation.c.O;
            view.getClass();
            if (SpecialEffectsController.Operation.State.Companion.a(view) == state && operation.a != state) {
                break;
            }
        }
        SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) obj2;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        while (listIterator.hasPrevious()) {
            Object objPrevious = listIterator.previous();
            SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) objPrevious;
            View view2 = operation3.c.O;
            view2.getClass();
            if (SpecialEffectsController.Operation.State.Companion.a(view2) != state && operation3.a == state) {
                obj = objPrevious;
                break;
            }
        }
        SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) obj;
        int i2 = 2;
        if (FragmentManager.P(2)) {
            Log.v("FragmentManager", "Executing operations from " + operation2 + " to " + operation4);
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Fragment fragment = ((SpecialEffectsController.Operation) CollectionsKt.E(arrayList)).c;
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList.get(i3);
            i3++;
            Fragment.AnimationInfo animationInfo = ((SpecialEffectsController.Operation) obj3).c.R;
            Fragment.AnimationInfo animationInfo2 = fragment.R;
            animationInfo.b = animationInfo2.b;
            animationInfo.c = animationInfo2.c;
            animationInfo.d = animationInfo2.d;
            animationInfo.e = animationInfo2.e;
            i2 = i2;
        }
        int i4 = i2;
        int size3 = arrayList.size();
        int i5 = 0;
        while (true) {
            boolean z2 = true;
            if (i5 >= size3) {
                break;
            }
            Object obj4 = arrayList.get(i5);
            i5++;
            SpecialEffectsController.Operation operation5 = (SpecialEffectsController.Operation) obj4;
            arrayList2.add(new AnimationInfo(operation5, z));
            if (!z ? operation5 != operation4 : operation5 != operation2) {
                z2 = false;
            }
            Fragment fragment2 = operation5.c;
            TransitionInfo transitionInfo = new TransitionInfo(operation5);
            if (operation5.a == state) {
                if (z) {
                    Fragment.AnimationInfo animationInfo3 = fragment2.R;
                } else {
                    fragment2.getClass();
                }
            } else if (z) {
                Fragment.AnimationInfo animationInfo4 = fragment2.R;
            } else {
                fragment2.getClass();
            }
            if (operation5.a == state) {
                if (z) {
                    Fragment.AnimationInfo animationInfo5 = fragment2.R;
                } else {
                    Fragment.AnimationInfo animationInfo6 = fragment2.R;
                }
            }
            if (z2) {
                if (z) {
                    Fragment.AnimationInfo animationInfo7 = fragment2.R;
                } else {
                    fragment2.getClass();
                }
            }
            arrayList3.add(transitionInfo);
            operation5.d.add(new q(this, 6, operation5));
        }
        ArrayList arrayList4 = new ArrayList();
        int size4 = arrayList3.size();
        int i6 = 0;
        while (i6 < size4) {
            Object obj5 = arrayList3.get(i6);
            i6++;
            if (!((TransitionInfo) obj5).a()) {
                arrayList4.add(obj5);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        int size5 = arrayList4.size();
        int i7 = 0;
        while (i7 < size5) {
            Object obj6 = arrayList4.get(i7);
            i7++;
            ((TransitionInfo) obj6).getClass();
        }
        int size6 = arrayList5.size();
        int i8 = 0;
        while (i8 < size6) {
            Object obj7 = arrayList5.get(i8);
            i8++;
            ((TransitionInfo) obj7).getClass();
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        int size7 = arrayList2.size();
        int i9 = 0;
        while (i9 < size7) {
            Object obj8 = arrayList2.get(i9);
            i9++;
            CollectionsKt.i(arrayList7, ((AnimationInfo) obj8).a.k);
        }
        boolean zIsEmpty = arrayList7.isEmpty();
        int size8 = arrayList2.size();
        boolean z3 = false;
        int i10 = 0;
        while (i10 < size8) {
            Object obj9 = arrayList2.get(i10);
            i10++;
            AnimationInfo animationInfo8 = (AnimationInfo) obj9;
            Context context = this.a.getContext();
            SpecialEffectsController.Operation operation6 = animationInfo8.a;
            context.getClass();
            FragmentAnim.AnimationOrAnimator animationOrAnimatorB = animationInfo8.b(context);
            if (animationOrAnimatorB != null) {
                if (animationOrAnimatorB.b == null) {
                    arrayList6.add(animationInfo8);
                } else {
                    Fragment fragment3 = operation6.c;
                    if (operation6.k.isEmpty()) {
                        if (operation6.a == SpecialEffectsController.Operation.State.h) {
                            operation6.i = false;
                        }
                        operation6.j.add(new AnimatorEffect(animationInfo8));
                        z3 = true;
                    } else if (FragmentManager.P(i4)) {
                        Log.v("FragmentManager", "Ignoring Animator set on " + fragment3 + " as this Fragment was involved in a Transition.");
                    }
                }
            }
        }
        int i11 = 0;
        int size9 = arrayList6.size();
        while (i11 < size9) {
            Object obj10 = arrayList6.get(i11);
            i11++;
            AnimationInfo animationInfo9 = (AnimationInfo) obj10;
            SpecialEffectsController.Operation operation7 = animationInfo9.a;
            Fragment fragment4 = operation7.c;
            if (zIsEmpty) {
                if (!z3) {
                    operation7.j.add(new AnimationEffect(animationInfo9));
                } else if (FragmentManager.P(i4)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragment4 + " as Animations cannot run alongside Animators.");
                }
            } else if (FragmentManager.P(i4)) {
                Log.v("FragmentManager", "Ignoring Animation set on " + fragment4 + " as Animations cannot run alongside Transitions.");
            }
        }
    }
}
