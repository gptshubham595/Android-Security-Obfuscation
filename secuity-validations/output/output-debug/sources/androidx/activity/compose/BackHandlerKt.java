package androidx.activity.compose;

import androidx.activity.ActivityFlags;
import androidx.activity.OnBackPressedDispatcherOwner;
import androidx.activity.compose.internal.BackHandlerDispatcherCompat;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecycleStartStopEffectScope;
import androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult;
import androidx.navigationevent.NavigationEventDispatcherOwner;
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: BackHandler.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"BackHandler", "", "enabled", "", "onBack", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "activity-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BackHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackHandler$lambda$8(boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        BackHandler(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void BackHandler(boolean enabled, final Function0<Unit> function0, Composer $composer, final int $changed, final int i) {
        boolean z;
        final boolean enabled2;
        Composer $composer2 = $composer.startRestartGroup(-361453782);
        ComposerKt.sourceInformation($composer2, "C(BackHandler)N(enabled,onBack)107@4975L7,108@5056L7,116@5463L422,125@5910L27,127@5964L115:BackHandler.kt#q1dkbc");
        int $dirty = $changed;
        int i2 = i & 1;
        if (i2 != 0) {
            $dirty |= 6;
            z = enabled;
        } else if (($changed & 6) == 0) {
            z = enabled;
            $dirty |= $composer2.changed(z) ? 4 : 2;
        } else {
            z = enabled;
        }
        if (($changed & 48) == 0) {
            $dirty |= $composer2.changedInstance(function0) ? 32 : 16;
        }
        int $dirty2 = $dirty;
        if ($composer2.shouldExecute(($dirty2 & 19) != 18, $dirty2 & 1)) {
            enabled2 = i2 != 0 ? true : z;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-361453782, $dirty2, -1, "androidx.activity.compose.BackHandler (BackHandler.kt:106)");
            }
            NavigationEventDispatcherOwner navigationEventDispatcherOwner = LocalNavigationEventDispatcherOwner.INSTANCE.getCurrent($composer2, LocalNavigationEventDispatcherOwner.$stable);
            OnBackPressedDispatcherOwner current = LocalOnBackPressedDispatcherOwner.INSTANCE.getCurrent($composer2, 6);
            Object owner = navigationEventDispatcherOwner == null ? current : navigationEventDispatcherOwner;
            if (owner == null) {
                throw new IllegalArgumentException("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.".toString());
            }
            ComposerKt.sourceInformationMarkerStart($composer2, 535286992, "CC(remember):BackHandler.kt#9igjgp");
            Object it$iv = $composer2.rememberedValue();
            if (it$iv == Composer.INSTANCE.getEmpty()) {
                Object value$iv = new BackHandlerDispatcherCompat(navigationEventDispatcherOwner != null ? navigationEventDispatcherOwner.getNavigationEventDispatcher() : null, current != null ? current.getOnBackPressedDispatcher() : null);
                $composer2.updateRememberedValue(value$iv);
                it$iv = value$iv;
            }
            final BackHandlerDispatcherCompat dispatcher = (BackHandlerDispatcherCompat) it$iv;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            long compositeKey = ComposablesKt.getCurrentCompositeKeyHashCode($composer2, 0);
            ComposerKt.sourceInformationMarkerStart($composer2, 535302717, "CC(remember):BackHandler.kt#9igjgp");
            boolean invalid$iv = $composer2.changed(dispatcher) | $composer2.changed(compositeKey);
            Object it$iv2 = $composer2.rememberedValue();
            if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
                Object value$iv2 = new ComposeBackHandler(new BackHandlerInfo(owner, compositeKey));
                $composer2.updateRememberedValue(value$iv2);
                it$iv2 = value$iv2;
            }
            final ComposeBackHandler handler = (ComposeBackHandler) it$iv2;
            ComposerKt.sourceInformationMarkerEnd($composer2);
            if (ActivityFlags.isOnBackPressedLifecycleOrderMaintained) {
                $composer2.startReplaceGroup(-585289004);
                ComposerKt.sourceInformation($composer2, "133@6266L43,133@6255L54,137@6535L117,137@6496L156,142@6700L114,142@6662L152");
                ComposerKt.sourceInformationMarkerStart($composer2, 535312309, "CC(remember):BackHandler.kt#9igjgp");
                boolean invalid$iv2 = $composer2.changedInstance(handler) | (($dirty2 & 112) == 32);
                Object value$iv3 = $composer2.rememberedValue();
                if (invalid$iv2 || value$iv3 == Composer.INSTANCE.getEmpty()) {
                    value$iv3 = new Function0() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackHandlerKt.BackHandler$lambda$3$0(handler, function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv3);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.SideEffect((Function0) value$iv3, $composer2, 0);
                Boolean boolValueOf = Boolean.valueOf(enabled2);
                ComposerKt.sourceInformationMarkerStart($composer2, 535320991, "CC(remember):BackHandler.kt#9igjgp");
                boolean invalid$iv3 = $composer2.changedInstance(handler) | (($dirty2 & 14) == 4);
                Object value$iv4 = $composer2.rememberedValue();
                if (invalid$iv3 || value$iv4 == Composer.INSTANCE.getEmpty()) {
                    value$iv4 = new Function1() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackHandlerKt.BackHandler$lambda$4$0(handler, enabled2, (LifecycleStartStopEffectScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv4);
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                LifecycleEffectKt.LifecycleStartEffect(boolValueOf, handler, null, (Function1) value$iv4, $composer2, $dirty2 & 14, 4);
                ComposerKt.sourceInformationMarkerStart($composer2, 535326268, "CC(remember):BackHandler.kt#9igjgp");
                boolean invalid$iv4 = $composer2.changedInstance(dispatcher) | $composer2.changedInstance(handler);
                Object it$iv3 = $composer2.rememberedValue();
                if (invalid$iv4 || it$iv3 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv5 = new Function1() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackHandlerKt.BackHandler$lambda$5$0(dispatcher, handler, (DisposableEffectScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv5);
                    it$iv3 = value$iv5;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.DisposableEffect(dispatcher, handler, (Function1) it$iv3, $composer2, 0);
                $composer2.endReplaceGroup();
            } else {
                $composer2.startReplaceGroup(-584615312);
                ComposerKt.sourceInformation($composer2, "148@6948L107,148@6937L118,155@7284L120,155@7242L162");
                ComposerKt.sourceInformationMarkerStart($composer2, 535334197, "CC(remember):BackHandler.kt#9igjgp");
                boolean invalid$iv5 = $composer2.changedInstance(handler) | (($dirty2 & 14) == 4) | (($dirty2 & 112) == 32);
                Object it$iv4 = $composer2.rememberedValue();
                if (invalid$iv5 || it$iv4 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv6 = new Function0() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return BackHandlerKt.BackHandler$lambda$6$0(handler, enabled2, function0);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv6);
                    it$iv4 = value$iv6;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                EffectsKt.SideEffect((Function0) it$iv4, $composer2, 0);
                ComposerKt.sourceInformationMarkerStart($composer2, 535344962, "CC(remember):BackHandler.kt#9igjgp");
                boolean invalid$iv6 = $composer2.changedInstance(dispatcher) | $composer2.changedInstance(handler);
                Object it$iv5 = $composer2.rememberedValue();
                if (invalid$iv6 || it$iv5 == Composer.INSTANCE.getEmpty()) {
                    Object value$iv7 = new Function1() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return BackHandlerKt.BackHandler$lambda$7$0(dispatcher, handler, (LifecycleStartStopEffectScope) obj);
                        }
                    };
                    $composer2.updateRememberedValue(value$iv7);
                    it$iv5 = value$iv7;
                }
                ComposerKt.sourceInformationMarkerEnd($composer2);
                LifecycleEffectKt.LifecycleStartEffect(dispatcher, handler, null, (Function1) it$iv5, $composer2, 0, 4);
                $composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            $composer2.skipToGroupEnd();
            enabled2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = $composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.activity.compose.BackHandlerKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BackHandlerKt.BackHandler$lambda$8(enabled2, function0, $changed, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackHandler$lambda$3$0(ComposeBackHandler $handler, Function0 $onBack) {
        $handler.setCurrentOnBackCompleted($onBack);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleStopOrDisposeEffectResult BackHandler$lambda$4$0(final ComposeBackHandler $handler, boolean $enabled, final LifecycleStartStopEffectScope $this$LifecycleStartEffect) {
        $handler.setBackEnabled($enabled);
        return new LifecycleStopOrDisposeEffectResult() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$lambda$4$0$$inlined$onStopOrDispose$1
            @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
            public void runStopOrDisposeEffect() {
                LifecycleStartStopEffectScope lifecycleStartStopEffectScope = $this$LifecycleStartEffect;
                $handler.setBackEnabled(false);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult BackHandler$lambda$5$0(final BackHandlerDispatcherCompat $dispatcher, final ComposeBackHandler $handler, DisposableEffectScope $this$DisposableEffect) {
        $dispatcher.addHandler($handler);
        return new DisposableEffectResult() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$lambda$5$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() throws Exception {
                $dispatcher.removeHandler($handler);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BackHandler$lambda$6$0(ComposeBackHandler $handler, boolean $enabled, Function0 $onBack) {
        $handler.setBackEnabled($enabled);
        $handler.setCurrentOnBackCompleted($onBack);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecycleStopOrDisposeEffectResult BackHandler$lambda$7$0(final BackHandlerDispatcherCompat $dispatcher, final ComposeBackHandler $handler, final LifecycleStartStopEffectScope $this$LifecycleStartEffect) {
        $dispatcher.addHandler($handler);
        return new LifecycleStopOrDisposeEffectResult() { // from class: androidx.activity.compose.BackHandlerKt$BackHandler$lambda$7$0$$inlined$onStopOrDispose$1
            @Override // androidx.lifecycle.compose.LifecycleStopOrDisposeEffectResult
            public void runStopOrDisposeEffect() throws Exception {
                LifecycleStartStopEffectScope lifecycleStartStopEffectScope = $this$LifecycleStartEffect;
                $dispatcher.removeHandler($handler);
            }
        };
    }
}
