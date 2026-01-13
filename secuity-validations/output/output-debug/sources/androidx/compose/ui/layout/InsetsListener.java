package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.collection.IntObjectMap;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WindowInsetsRulers.android.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010(\u001a\u00020)2\u0006\u0010,\u001a\u00020+H\u0016J\u0018\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020\u00142\u0006\u0010(\u001a\u00020)H\u0002J\u001e\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u00020\u00102\f\u00101\u001a\b\u0012\u0004\u0012\u00020)02H\u0016J\u0010\u00103\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u00104\u001a\u00020'2\u0006\u0010.\u001a\u00020\u0014H\u0002J\u0018\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u0002072\u0006\u00100\u001a\u00020\u0010H\u0016J\u0010\u00108\u001a\u00020'2\u0006\u00100\u001a\u00020\u0010H\u0002J\b\u00109\u001a\u00020'H\u0016J\u0010\u0010:\u001a\u00020'2\u0006\u00106\u001a\u000207H\u0016J\u0010\u0010;\u001a\u00020'2\u0006\u00106\u001a\u000207H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d0\u001c¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006<"}, d2 = {"Landroidx/compose/ui/layout/InsetsListener;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Ljava/lang/Runnable;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/View$OnAttachStateChangeListener;", "composeView", "Landroidx/compose/ui/platform/AndroidComposeView;", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "getComposeView", "()Landroidx/compose/ui/platform/AndroidComposeView;", "prepared", "", "runningAnimationMask", "", "savedInsets", "Landroidx/core/view/WindowInsetsCompat;", "insetsValues", "Landroidx/collection/ScatterMap;", "", "Landroidx/compose/ui/layout/WindowWindowInsetsAnimationValues;", "getInsetsValues", "()Landroidx/collection/ScatterMap;", "generation", "Landroidx/compose/runtime/MutableIntState;", "getGeneration", "()Landroidx/compose/runtime/MutableIntState;", "displayCutouts", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/runtime/MutableState;", "Landroid/graphics/Rect;", "getDisplayCutouts", "()Landroidx/collection/MutableObjectList;", "displayCutoutRulers", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "Landroidx/compose/ui/layout/RectRulers;", "getDisplayCutoutRulers", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "onPrepare", "", "animation", "Landroidx/core/view/WindowInsetsAnimationCompat;", "onStart", "Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "bounds", "updateInsetAnimationInfo", "insetsValue", "onProgress", "insets", "runningAnimations", "", "onEnd", "stopAnimationForRuler", "onApplyWindowInsets", "view", "Landroid/view/View;", "updateInsets", "run", "onViewAttachedToWindow", "onViewDetachedFromWindow", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    public static final int $stable = 8;
    private final AndroidComposeView composeView;
    private final SnapshotStateList<RectRulers> displayCutoutRulers;
    private final MutableObjectList<MutableState<Rect>> displayCutouts;
    private final MutableIntState generation;
    private final ScatterMap<Object, WindowWindowInsetsAnimationValues> insetsValues;
    private boolean prepared;
    private int runningAnimationMask;
    private WindowInsetsCompat savedInsets;

    public final AndroidComposeView getComposeView() {
        return this.composeView;
    }

    public InsetsListener(AndroidComposeView composeView) {
        super(1);
        this.composeView = composeView;
        MutableScatterMap it = new MutableScatterMap(9);
        it.set(WindowInsetsRulers.INSTANCE.getCaptionBar(), new WindowWindowInsetsAnimationValues("caption bar"));
        it.set(WindowInsetsRulers.INSTANCE.getDisplayCutout(), new WindowWindowInsetsAnimationValues("display cutout"));
        it.set(WindowInsetsRulers.INSTANCE.getIme(), new WindowWindowInsetsAnimationValues("ime"));
        it.set(WindowInsetsRulers.INSTANCE.getMandatorySystemGestures(), new WindowWindowInsetsAnimationValues("mandatory system gestures"));
        it.set(WindowInsetsRulers.INSTANCE.getNavigationBars(), new WindowWindowInsetsAnimationValues("navigation bars"));
        it.set(WindowInsetsRulers.INSTANCE.getStatusBars(), new WindowWindowInsetsAnimationValues("status bars"));
        it.set(WindowInsetsRulers.INSTANCE.getSystemGestures(), new WindowWindowInsetsAnimationValues("system gestures"));
        it.set(WindowInsetsRulers.INSTANCE.getTappableElement(), new WindowWindowInsetsAnimationValues("tappable element"));
        it.set(WindowInsetsRulers.INSTANCE.getWaterfall(), new WindowWindowInsetsAnimationValues("waterfall"));
        this.insetsValues = it;
        this.generation = SnapshotIntStateKt.mutableIntStateOf(0);
        this.displayCutouts = new MutableObjectList<>(4);
        this.displayCutoutRulers = SnapshotStateKt.mutableStateListOf();
    }

    public final ScatterMap<Object, WindowWindowInsetsAnimationValues> getInsetsValues() {
        return this.insetsValues;
    }

    public final MutableIntState getGeneration() {
        return this.generation;
    }

    public final MutableObjectList<MutableState<Rect>> getDisplayCutouts() {
        return this.displayCutouts;
    }

    public final SnapshotStateList<RectRulers> getDisplayCutoutRulers() {
        return this.displayCutoutRulers;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat animation) {
        this.prepared = true;
        super.onPrepare(animation);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat animation, WindowInsetsAnimationCompat.BoundsCompat bounds) throws Throwable {
        WindowInsetsCompat insets = this.savedInsets;
        this.prepared = false;
        this.savedInsets = null;
        if (animation.getDurationMillis() > 0 && insets != null) {
            int type = animation.getTypeMask();
            this.runningAnimationMask |= type;
            WindowInsetsRulers rulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(type);
            if (rulers != null) {
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(rulers);
                Intrinsics.checkNotNull(windowWindowInsetsAnimationValues);
                WindowWindowInsetsAnimationValues insetsValue = windowWindowInsetsAnimationValues;
                Insets insets$iv = insets.getInsets(type);
                long target = ValueInsets.m5611constructorimpl((insets$iv.left << 48) | (insets$iv.top << 32) | (insets$iv.right << 16) | insets$iv.bottom);
                long current = insetsValue.getCurrent();
                if (!ValueInsets.m5613equalsimpl0(target, current)) {
                    insetsValue.m5629setSourceValueInsetsYnlvx88(current);
                    insetsValue.m5630setTargetValueInsetsYnlvx88(target);
                    insetsValue.setAnimating(true);
                    updateInsetAnimationInfo(insetsValue, animation);
                    MutableIntState mutableIntState = this.generation;
                    mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
                    Snapshot.INSTANCE.sendApplyNotifications();
                }
            }
        }
        return super.onStart(animation, bounds);
    }

    private final void updateInsetAnimationInfo(WindowWindowInsetsAnimationValues insetsValue, WindowInsetsAnimationCompat animation) {
        insetsValue.setFraction(animation.getInterpolatedFraction());
        insetsValue.setAlpha(animation.getAlpha());
        insetsValue.setDurationMillis(animation.getDurationMillis());
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) throws Throwable {
        int size = runningAnimations.size();
        for (int index$iv = 0; index$iv < size; index$iv++) {
            Object item$iv = runningAnimations.get(index$iv);
            WindowInsetsAnimationCompat animation = (WindowInsetsAnimationCompat) item$iv;
            int typeMask = animation.getTypeMask();
            WindowInsetsRulers rulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(typeMask);
            if (rulers != null) {
                WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(rulers);
                Intrinsics.checkNotNull(windowWindowInsetsAnimationValues);
                WindowWindowInsetsAnimationValues insetsValue = windowWindowInsetsAnimationValues;
                if (insetsValue.isAnimating()) {
                    updateInsetAnimationInfo(insetsValue, animation);
                }
            }
        }
        updateInsets(insets);
        return insets;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(WindowInsetsAnimationCompat animation) throws Throwable {
        this.prepared = false;
        int type = animation.getTypeMask();
        this.runningAnimationMask &= ~type;
        this.savedInsets = null;
        WindowInsetsRulers rulers = (WindowInsetsRulers) WindowInsetsRulers_androidKt.AnimatableRulers.get(type);
        if (rulers != null) {
            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(rulers);
            Intrinsics.checkNotNull(windowWindowInsetsAnimationValues);
            WindowWindowInsetsAnimationValues insetsValue = windowWindowInsetsAnimationValues;
            insetsValue.setFraction(0.0f);
            insetsValue.setAlpha(1.0f);
            insetsValue.setDurationMillis(0L);
            insetsValue.setFraction(0.0f);
            stopAnimationForRuler(insetsValue);
            MutableIntState mutableIntState = this.generation;
            mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
            Snapshot.INSTANCE.sendApplyNotifications();
        }
        super.onEnd(animation);
    }

    private final void stopAnimationForRuler(WindowWindowInsetsAnimationValues insetsValue) {
        insetsValue.setAnimating(false);
        insetsValue.m5629setSourceValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
        insetsValue.m5630setTargetValueInsetsYnlvx88(ValueInsets_androidKt.getUnsetValueInsets());
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat insets) throws Throwable {
        if (this.prepared) {
            this.savedInsets = insets;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (this.runningAnimationMask == 0) {
            updateInsets(insets);
        }
        return insets;
    }

    private final void updateInsets(WindowInsetsCompat insets) throws Throwable {
        int i;
        boolean z;
        boolean hasInsets;
        boolean changed;
        long waterfall;
        DisplayCutoutCompat cutout;
        long cutoutInsets;
        boolean changed2;
        int[] k$iv;
        Object[] v$iv;
        IntObjectMap this_$iv$iv;
        int $i$f$forEachIndexed;
        int j$iv$iv;
        int[] k$iv2;
        Object[] v$iv2;
        IntObjectMap this_$iv$iv2;
        int $i$f$forEachIndexed2;
        IntObjectMap this_$iv;
        int $i$f$forEach;
        int[] k$iv3;
        Object[] v$iv3;
        IntObjectMap this_$iv2;
        int $i$f$forEach2;
        int[] k$iv4;
        Object[] v$iv4;
        boolean changed3 = false;
        boolean hasInsets2 = false;
        IntObjectMap this_$iv3 = WindowInsetsRulers_androidKt.WindowInsetsTypeMap;
        int $i$f$forEach3 = 0;
        int[] k$iv5 = this_$iv3.keys;
        Object[] v$iv5 = this_$iv3.values;
        long[] m$iv$iv = this_$iv3.metadata;
        int i2 = 2;
        int lastIndex$iv$iv = m$iv$iv.length - 2;
        int i$iv$iv = 0;
        if (0 <= lastIndex$iv$iv) {
            while (true) {
                long slot$iv$iv = m$iv$iv[i$iv$iv];
                i = i2;
                int i$iv$iv2 = i$iv$iv;
                z = true;
                long $this$maskEmptyOrDeleted$iv$iv$iv = ((~slot$iv$iv) << 7) & slot$iv$iv & (-9187201950435737472L);
                if ($this$maskEmptyOrDeleted$iv$iv$iv != -9187201950435737472L) {
                    int bitCount$iv$iv = 8 - ((~(i$iv$iv2 - lastIndex$iv$iv)) >>> 31);
                    int j$iv$iv2 = 0;
                    while (j$iv$iv2 < bitCount$iv$iv) {
                        long value$iv$iv$iv = slot$iv$iv & 255;
                        int $i$f$isFull = value$iv$iv$iv < 128 ? 1 : 0;
                        if ($i$f$isFull != 0) {
                            int index$iv$iv = (i$iv$iv2 << 3) + j$iv$iv2;
                            int type = k$iv5[index$iv$iv];
                            boolean changed4 = changed3;
                            WindowInsetsRulers rulers = (WindowInsetsRulers) v$iv5[index$iv$iv];
                            boolean hasInsets3 = hasInsets2;
                            this_$iv2 = this_$iv3;
                            Insets insets$iv = insets.getInsets(type);
                            $i$f$forEach2 = $i$f$forEach3;
                            k$iv4 = k$iv5;
                            long insetsValue = ValueInsets.m5611constructorimpl(insets$iv.bottom | (insets$iv.left << 48) | (insets$iv.top << 32) | (insets$iv.right << 16));
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = this.insetsValues.get(rulers);
                            Intrinsics.checkNotNull(windowWindowInsetsAnimationValues);
                            WindowWindowInsetsAnimationValues values = windowWindowInsetsAnimationValues;
                            v$iv4 = v$iv5;
                            if (!ValueInsets.m5613equalsimpl0(insetsValue, values.getCurrent())) {
                                values.m5627setCurrentYnlvx88(insetsValue);
                                changed4 = true;
                                if (!ValueInsets.m5613equalsimpl0(insetsValue, ValueInsets_androidKt.getZeroValueInsets())) {
                                    hasInsets3 = true;
                                }
                            }
                            changed3 = changed4;
                            hasInsets2 = hasInsets3;
                        } else {
                            this_$iv2 = this_$iv3;
                            $i$f$forEach2 = $i$f$forEach3;
                            k$iv4 = k$iv5;
                            v$iv4 = v$iv5;
                        }
                        slot$iv$iv >>= 8;
                        j$iv$iv2++;
                        this_$iv3 = this_$iv2;
                        v$iv5 = v$iv4;
                        $i$f$forEach3 = $i$f$forEach2;
                        k$iv5 = k$iv4;
                    }
                    boolean changed5 = changed3;
                    boolean hasInsets4 = hasInsets2;
                    this_$iv = this_$iv3;
                    $i$f$forEach = $i$f$forEach3;
                    k$iv3 = k$iv5;
                    v$iv3 = v$iv5;
                    if (bitCount$iv$iv != 8) {
                        changed3 = changed5;
                        hasInsets2 = hasInsets4;
                        break;
                    } else {
                        changed3 = changed5;
                        hasInsets2 = hasInsets4;
                    }
                } else {
                    this_$iv = this_$iv3;
                    $i$f$forEach = $i$f$forEach3;
                    k$iv3 = k$iv5;
                    v$iv3 = v$iv5;
                }
                if (i$iv$iv2 == lastIndex$iv$iv) {
                    break;
                }
                i$iv$iv = i$iv$iv2 + 1;
                i2 = i;
                this_$iv3 = this_$iv;
                v$iv5 = v$iv3;
                $i$f$forEach3 = $i$f$forEach;
                k$iv5 = k$iv3;
            }
        } else {
            i = 2;
            z = true;
        }
        IntObjectMap this_$iv4 = WindowInsetsRulers_androidKt.AnimatableRulers;
        int $i$f$forEach4 = 0;
        int[] k$iv6 = this_$iv4.keys;
        Object[] v$iv6 = this_$iv4.values;
        IntObjectMap this_$iv$iv3 = this_$iv4;
        int $i$f$forEachIndexed3 = 0;
        long[] m$iv$iv2 = this_$iv$iv3.metadata;
        int lastIndex$iv$iv2 = m$iv$iv2.length - 2;
        int i$iv$iv3 = 0;
        if (0 <= lastIndex$iv$iv2) {
            while (true) {
                long slot$iv$iv2 = m$iv$iv2[i$iv$iv3];
                changed = changed3;
                hasInsets = hasInsets2;
                IntObjectMap this_$iv5 = this_$iv4;
                int $i$f$forEach5 = $i$f$forEach4;
                long $this$maskEmptyOrDeleted$iv$iv$iv2 = ((~slot$iv$iv2) << 7) & slot$iv$iv2 & (-9187201950435737472L);
                if ($this$maskEmptyOrDeleted$iv$iv$iv2 != -9187201950435737472L) {
                    int bitCount$iv$iv2 = 8 - ((~(i$iv$iv3 - lastIndex$iv$iv2)) >>> 31);
                    int j$iv$iv3 = 0;
                    while (j$iv$iv3 < bitCount$iv$iv2) {
                        long value$iv$iv$iv2 = slot$iv$iv2 & 255;
                        if (value$iv$iv$iv2 < 128 ? z : false) {
                            int index$iv$iv2 = (i$iv$iv3 << 3) + j$iv$iv3;
                            int type2 = k$iv6[index$iv$iv2];
                            j$iv$iv = j$iv$iv3;
                            WindowInsetsRulers rulers2 = (WindowInsetsRulers) v$iv6[index$iv$iv2];
                            WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues2 = this.insetsValues.get(rulers2);
                            Intrinsics.checkNotNull(windowWindowInsetsAnimationValues2);
                            WindowWindowInsetsAnimationValues values2 = windowWindowInsetsAnimationValues2;
                            if (type2 != WindowInsetsCompat.Type.ime()) {
                                Insets insets$iv2 = insets.getInsetsIgnoringVisibility(type2);
                                k$iv2 = k$iv6;
                                v$iv2 = v$iv6;
                                long insetsValue2 = ValueInsets.m5611constructorimpl((insets$iv2.left << 48) | (insets$iv2.top << 32) | (insets$iv2.right << 16) | insets$iv2.bottom);
                                this_$iv$iv2 = this_$iv$iv3;
                                $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                                if (!ValueInsets.m5613equalsimpl0(values2.getMaximum(), insetsValue2)) {
                                    values2.m5628setMaximumYnlvx88(insetsValue2);
                                    changed = true;
                                    if (!ValueInsets.m5613equalsimpl0(insetsValue2, ValueInsets_androidKt.getZeroValueInsets())) {
                                        hasInsets = true;
                                    }
                                }
                            } else {
                                k$iv2 = k$iv6;
                                v$iv2 = v$iv6;
                                this_$iv$iv2 = this_$iv$iv3;
                                $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                            }
                            values2.setVisible(insets.isVisible(type2));
                        } else {
                            j$iv$iv = j$iv$iv3;
                            k$iv2 = k$iv6;
                            v$iv2 = v$iv6;
                            this_$iv$iv2 = this_$iv$iv3;
                            $i$f$forEachIndexed2 = $i$f$forEachIndexed3;
                        }
                        slot$iv$iv2 >>= 8;
                        j$iv$iv3 = j$iv$iv + 1;
                        this_$iv$iv3 = this_$iv$iv2;
                        k$iv6 = k$iv2;
                        v$iv6 = v$iv2;
                        $i$f$forEachIndexed3 = $i$f$forEachIndexed2;
                    }
                    k$iv = k$iv6;
                    v$iv = v$iv6;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    if (bitCount$iv$iv2 != 8) {
                        break;
                    } else {
                        changed3 = changed;
                    }
                } else {
                    k$iv = k$iv6;
                    v$iv = v$iv6;
                    this_$iv$iv = this_$iv$iv3;
                    $i$f$forEachIndexed = $i$f$forEachIndexed3;
                    changed3 = changed;
                }
                if (i$iv$iv3 == lastIndex$iv$iv2) {
                    hasInsets2 = hasInsets;
                    break;
                }
                i$iv$iv3++;
                this_$iv4 = this_$iv5;
                $i$f$forEach4 = $i$f$forEach5;
                hasInsets2 = hasInsets;
                this_$iv$iv3 = this_$iv$iv;
                k$iv6 = k$iv;
                v$iv6 = v$iv;
                $i$f$forEachIndexed3 = $i$f$forEachIndexed;
            }
        }
        changed = changed3;
        hasInsets = hasInsets2;
        DisplayCutoutCompat cutout2 = insets.getDisplayCutout();
        if (cutout2 == null) {
            waterfall = ValueInsets_androidKt.getZeroValueInsets();
        } else {
            Insets insets$iv3 = cutout2.getWaterfallInsets();
            waterfall = ValueInsets.m5611constructorimpl((insets$iv3.left << 48) | (insets$iv3.top << 32) | (insets$iv3.right << 16) | insets$iv3.bottom);
        }
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues3 = this.insetsValues.get(WindowInsetsRulers.INSTANCE.getWaterfall());
        Intrinsics.checkNotNull(windowWindowInsetsAnimationValues3);
        WindowWindowInsetsAnimationValues waterfallInsets = windowWindowInsetsAnimationValues3;
        if (!ValueInsets.m5613equalsimpl0(waterfallInsets.getCurrent(), waterfall)) {
            waterfallInsets.m5627setCurrentYnlvx88(waterfall);
            waterfallInsets.m5628setMaximumYnlvx88(waterfall);
            changed = true;
            if (!ValueInsets.m5613equalsimpl0(waterfall, ValueInsets_androidKt.getZeroValueInsets())) {
                hasInsets = true;
            }
        }
        if (cutout2 == null) {
            cutoutInsets = ValueInsets_androidKt.getZeroValueInsets();
            cutout = cutout2;
        } else {
            int left$iv = cutout2.getSafeInsetLeft();
            int top$iv = cutout2.getSafeInsetTop();
            int right$iv = cutout2.getSafeInsetRight();
            int bottom$iv = cutout2.getSafeInsetBottom();
            cutout = cutout2;
            cutoutInsets = ValueInsets.m5611constructorimpl((top$iv << 32) | (left$iv << 48) | (right$iv << 16) | bottom$iv);
        }
        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues4 = this.insetsValues.get(WindowInsetsRulers.INSTANCE.getDisplayCutout());
        Intrinsics.checkNotNull(windowWindowInsetsAnimationValues4);
        WindowWindowInsetsAnimationValues displayCutoutInsets = windowWindowInsetsAnimationValues4;
        if (!ValueInsets.m5613equalsimpl0(cutoutInsets, displayCutoutInsets.getCurrent())) {
            displayCutoutInsets.m5627setCurrentYnlvx88(cutoutInsets);
            displayCutoutInsets.m5628setMaximumYnlvx88(cutoutInsets);
            changed = true;
            if (!ValueInsets.m5613equalsimpl0(cutoutInsets, ValueInsets_androidKt.getZeroValueInsets())) {
                hasInsets = true;
            }
        }
        if (cutout != null) {
            List boundingRects = cutout.getBoundingRects();
            if (boundingRects.size() < this.displayCutouts.getSize()) {
                this.displayCutouts.removeRange(boundingRects.size(), this.displayCutouts.getSize());
                this.displayCutoutRulers.removeRange(boundingRects.size(), this.displayCutoutRulers.size());
                changed2 = true;
            } else {
                int size = boundingRects.size() - this.displayCutouts.getSize();
                int i3 = 0;
                while (i3 < size) {
                    this.displayCutouts.add(SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(boundingRects.get(this.displayCutouts.getSize()), null, i, null));
                    this.displayCutoutRulers.add(RectRulersKt.RectRulers("display cutout rect " + this.displayCutouts.getSize()));
                    changed = true;
                    i3++;
                    displayCutoutInsets = displayCutoutInsets;
                }
                changed2 = changed;
            }
            List $this$fastForEachIndexed$iv = boundingRects;
            int index$iv = 0;
            int size2 = $this$fastForEachIndexed$iv.size();
            changed = changed2;
            while (index$iv < size2) {
                Object item$iv = $this$fastForEachIndexed$iv.get(index$iv);
                Rect rect = (Rect) item$iv;
                int index = index$iv;
                List $this$fastForEachIndexed$iv2 = $this$fastForEachIndexed$iv;
                MutableState cutout3 = this.displayCutouts.get(index);
                List boundingRects2 = boundingRects;
                if (!Intrinsics.areEqual(cutout3.getValue(), rect)) {
                    cutout3.setValue(rect);
                    changed = true;
                }
                index$iv++;
                $this$fastForEachIndexed$iv = $this$fastForEachIndexed$iv2;
                boundingRects = boundingRects2;
            }
            if (!boundingRects.isEmpty()) {
                hasInsets = true;
            }
        } else if (this.displayCutouts.getSize() > 0) {
            this.displayCutouts.clear();
            this.displayCutoutRulers.clear();
            changed = true;
        }
        if ((hasInsets || this.generation.getIntValue() != 0) && changed) {
            MutableIntState mutableIntState = this.generation;
            mutableIntState.setIntValue(mutableIntState.getIntValue() + 1);
            Snapshot.INSTANCE.sendApplyNotifications();
        }
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        if (this.prepared) {
            this.runningAnimationMask = 0;
            this.prepared = false;
            WindowInsetsCompat it = this.savedInsets;
            if (it != null) {
                updateInsets(it);
                this.savedInsets = null;
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View listenerView = parent instanceof View ? (View) parent : null;
        if (listenerView == null) {
            listenerView = view;
        }
        ViewCompat.setOnApplyWindowInsetsListener(listenerView, this);
        ViewCompat.setWindowInsetsAnimationCallback(listenerView, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View listenerView = parent instanceof View ? (View) parent : null;
        if (listenerView == null) {
            listenerView = view;
        }
        ViewCompat.setOnApplyWindowInsetsListener(listenerView, null);
        ViewCompat.setWindowInsetsAnimationCallback(listenerView, null);
    }
}
