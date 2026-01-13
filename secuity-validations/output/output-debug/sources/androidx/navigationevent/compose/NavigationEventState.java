package androidx.navigationevent.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.navigationevent.NavigationEventHandler;
import androidx.navigationevent.NavigationEventInfo;
import androidx.navigationevent.NavigationEventTransitionState;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: NavigationEventState.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B1\b\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u000b8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R7\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R+\u0010\u0004\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u0016R$\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0002\u0018\u00010!X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Landroidx/navigationevent/compose/NavigationEventState;", "T", "Landroidx/navigationevent/NavigationEventInfo;", "", "currentInfo", "backInfo", "", "forwardInfo", "<init>", "(Landroidx/navigationevent/NavigationEventInfo;Ljava/util/List;Ljava/util/List;)V", "<set-?>", "Landroidx/navigationevent/NavigationEventTransitionState;", "transitionState", "getTransitionState", "()Landroidx/navigationevent/NavigationEventTransitionState;", "setTransitionState$navigationevent_compose", "(Landroidx/navigationevent/NavigationEventTransitionState;)V", "transitionState$delegate", "Landroidx/compose/runtime/MutableState;", "getBackInfo", "()Ljava/util/List;", "setBackInfo$navigationevent_compose", "(Ljava/util/List;)V", "backInfo$delegate", "getCurrentInfo", "()Landroidx/navigationevent/NavigationEventInfo;", "setCurrentInfo$navigationevent_compose", "(Landroidx/navigationevent/NavigationEventInfo;)V", "currentInfo$delegate", "getForwardInfo", "setForwardInfo$navigationevent_compose", "forwardInfo$delegate", "sourceHandler", "Landroidx/navigationevent/NavigationEventHandler;", "getSourceHandler$navigationevent_compose", "()Landroidx/navigationevent/NavigationEventHandler;", "setSourceHandler$navigationevent_compose", "(Landroidx/navigationevent/NavigationEventHandler;)V", "navigationevent-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NavigationEventState<T extends NavigationEventInfo> {
    public static final int $stable = 0;

    /* renamed from: backInfo$delegate, reason: from kotlin metadata */
    private final MutableState backInfo;

    /* renamed from: currentInfo$delegate, reason: from kotlin metadata */
    private final MutableState currentInfo;

    /* renamed from: forwardInfo$delegate, reason: from kotlin metadata */
    private final MutableState forwardInfo;
    private NavigationEventHandler<? extends NavigationEventInfo> sourceHandler;

    /* renamed from: transitionState$delegate, reason: from kotlin metadata */
    private final MutableState transitionState;

    public NavigationEventState(T t, List<? extends T> list, List<? extends T> list2) {
        this.transitionState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(NavigationEventTransitionState.Idle.INSTANCE, null, 2, null);
        this.backInfo = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list, null, 2, null);
        this.currentInfo = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(t, null, 2, null);
        this.forwardInfo = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(list2, null, 2, null);
    }

    public /* synthetic */ NavigationEventState(NavigationEventInfo navigationEventInfo, List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(navigationEventInfo, (i & 2) != 0 ? CollectionsKt.emptyList() : list, (i & 4) != 0 ? CollectionsKt.emptyList() : list2);
    }

    public final NavigationEventTransitionState getTransitionState() {
        State $this$getValue$iv = this.transitionState;
        return (NavigationEventTransitionState) $this$getValue$iv.getValue();
    }

    public final void setTransitionState$navigationevent_compose(NavigationEventTransitionState navigationEventTransitionState) {
        MutableState $this$setValue$iv = this.transitionState;
        $this$setValue$iv.setValue(navigationEventTransitionState);
    }

    public final List<T> getBackInfo() {
        State $this$getValue$iv = this.backInfo;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setBackInfo$navigationevent_compose(List<? extends T> list) {
        MutableState $this$setValue$iv = this.backInfo;
        $this$setValue$iv.setValue(list);
    }

    public final T getCurrentInfo() {
        MutableState $this$getValue$iv = this.currentInfo;
        return (T) $this$getValue$iv.getValue();
    }

    public final void setCurrentInfo$navigationevent_compose(T t) {
        MutableState $this$setValue$iv = this.currentInfo;
        $this$setValue$iv.setValue(t);
    }

    public final List<T> getForwardInfo() {
        State $this$getValue$iv = this.forwardInfo;
        return (List) $this$getValue$iv.getValue();
    }

    public final void setForwardInfo$navigationevent_compose(List<? extends T> list) {
        MutableState $this$setValue$iv = this.forwardInfo;
        $this$setValue$iv.setValue(list);
    }

    public final NavigationEventHandler<? extends NavigationEventInfo> getSourceHandler$navigationevent_compose() {
        return this.sourceHandler;
    }

    public final void setSourceHandler$navigationevent_compose(NavigationEventHandler<? extends NavigationEventInfo> navigationEventHandler) {
        this.sourceHandler = navigationEventHandler;
    }
}
