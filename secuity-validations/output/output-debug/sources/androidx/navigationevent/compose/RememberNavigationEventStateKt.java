package androidx.navigationevent.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.navigationevent.NavigationEventInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: RememberNavigationEventState.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001aE\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"rememberNavigationEventState", "Landroidx/navigationevent/compose/NavigationEventState;", "T", "Landroidx/navigationevent/NavigationEventInfo;", "currentInfo", "backInfo", "", "forwardInfo", "(Landroidx/navigationevent/NavigationEventInfo;Ljava/util/List;Ljava/util/List;Landroidx/compose/runtime/Composer;II)Landroidx/navigationevent/compose/NavigationEventState;", "navigationevent-compose"}, k = 2, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class RememberNavigationEventStateKt {
    public static final <T extends NavigationEventInfo> NavigationEventState<T> rememberNavigationEventState(final T t, final List<? extends T> list, final List<? extends T> list2, Composer $composer, int $changed, int i) {
        ComposerKt.sourceInformationMarkerStart($composer, 116613162, "C(rememberNavigationEventState)N(currentInfo,backInfo,forwardInfo)45@1902L69,46@1987L121,46@1976L132:RememberNavigationEventState.kt#wc8b4r");
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(116613162, $changed, -1, "androidx.navigationevent.compose.rememberNavigationEventState (RememberNavigationEventState.kt:44)");
        }
        ComposerKt.sourceInformationMarkerStart($composer, 396106127, "CC(remember):RememberNavigationEventState.kt#9igjgp");
        Object it$iv = $composer.rememberedValue();
        if (it$iv == Composer.INSTANCE.getEmpty()) {
            Object value$iv = new NavigationEventState(t, list, list2);
            $composer.updateRememberedValue(value$iv);
            it$iv = value$iv;
        }
        final NavigationEventState state = (NavigationEventState) it$iv;
        ComposerKt.sourceInformationMarkerEnd($composer);
        ComposerKt.sourceInformationMarkerStart($composer, 396108899, "CC(remember):RememberNavigationEventState.kt#9igjgp");
        boolean invalid$iv = (((($changed & 14) ^ 6) > 4 && $composer.changedInstance(t)) || ($changed & 6) == 4) | $composer.changedInstance(list) | $composer.changedInstance(list2);
        Object it$iv2 = $composer.rememberedValue();
        if (invalid$iv || it$iv2 == Composer.INSTANCE.getEmpty()) {
            Object value$iv2 = new Function0() { // from class: androidx.navigationevent.compose.RememberNavigationEventStateKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return RememberNavigationEventStateKt.rememberNavigationEventState$lambda$2$lambda$1(state, t, list, list2);
                }
            };
            $composer.updateRememberedValue(value$iv2);
            it$iv2 = value$iv2;
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        EffectsKt.SideEffect((Function0) it$iv2, $composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd($composer);
        return state;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit rememberNavigationEventState$lambda$2$lambda$1(NavigationEventState $state, NavigationEventInfo $currentInfo, List $backInfo, List $forwardInfo) {
        $state.setCurrentInfo$navigationevent_compose($currentInfo);
        $state.setBackInfo$navigationevent_compose($backInfo);
        $state.setForwardInfo$navigationevent_compose($forwardInfo);
        return Unit.INSTANCE;
    }
}
