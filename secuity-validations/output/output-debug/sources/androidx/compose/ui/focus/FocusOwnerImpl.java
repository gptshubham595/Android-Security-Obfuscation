package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.collection.MutableLongSet;
import androidx.collection.MutableObjectList;
import androidx.collection.ObjectList;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.ComposeUiFlags;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.indirect.IndirectTouchEvent;
import androidx.compose.ui.input.indirect.IndirectTouchInputModifierNode;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.SoftKeyboardInterceptionModifierNode;
import androidx.compose.ui.input.rotary.RotaryInputModifierNode;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.core.app.NotificationCompat;
import androidx.savedstate.serialization.ClassDiscriminatorModeKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: FocusOwnerImpl.kt */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0002\b\u001aJ!\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016J\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u0015H\u0016J/\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u001a\u0010#\u001a\u00020\u00152\b\b\u0002\u0010(\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0015H\u0002J\u0017\u0010)\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b*\u0010+J7\u0010,\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010-\u001a\u0004\u0018\u00010\u00192\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00150/H\u0016¢\u0006\u0004\b0\u00101J%\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001506H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00152\u0006\u00103\u001a\u000204H\u0016¢\u0006\u0004\b:\u0010;J\u001e\u0010<\u001a\u00020\u00152\u0006\u0010=\u001a\u00020>2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001506H\u0016J\u001e\u0010?\u001a\u00020\u00152\u0006\u0010=\u001a\u00020@2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u001506H\u0016J\u0010\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020\tH\u0016J\u0010\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020CH\u0016J\b\u0010D\u001a\u00020!H\u0016Jd\u0010E\u001a\u00020!\"\n\b\u0000\u0010F\u0018\u0001*\u00020G*\u00020G2\f\u0010H\u001a\b\u0012\u0004\u0012\u0002HF0I2\u0012\u0010J\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u00020!0/2\f\u0010K\u001a\b\u0012\u0004\u0012\u00020!062\u0012\u0010L\u001a\u000e\u0012\u0004\u0012\u0002HF\u0012\u0004\u0012\u00020!0/H\u0082\b¢\u0006\u0004\bM\u0010NJ0\u0010O\u001a\u0004\u0018\u0001HF\"\n\b\u0000\u0010F\u0018\u0001*\u00020P*\u00020G2\f\u0010H\u001a\b\u0012\u0004\u0012\u0002HF0IH\u0082\b¢\u0006\u0004\bQ\u0010RJ\n\u0010S\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010T\u001a\u0004\u0018\u00010\tH\u0002J\u000e\u0010f\u001a\u0004\u0018\u00010g*\u00020GH\u0002J\u0017\u0010h\u001a\u00020\u00152\u0006\u00103\u001a\u000204H\u0002¢\u0006\u0004\bi\u0010;R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010U\u001a\u00020V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020[0ZX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010]R(\u0010_\u001a\u0004\u0018\u00010\t2\b\u0010^\u001a\u0004\u0018\u00010\t@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u000b\"\u0004\ba\u0010\rR$\u0010b\u001a\u00020\u00152\u0006\u0010^\u001a\u00020\u0015@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010c\"\u0004\bd\u0010e¨\u0006j"}, d2 = {"Landroidx/compose/ui/focus/FocusOwnerImpl;", "Landroidx/compose/ui/focus/FocusOwner;", "platformFocusOwner", "Landroidx/compose/ui/focus/PlatformFocusOwner;", "owner", "Landroidx/compose/ui/node/Owner;", "<init>", "(Landroidx/compose/ui/focus/PlatformFocusOwner;Landroidx/compose/ui/node/Owner;)V", "rootFocusNode", "Landroidx/compose/ui/focus/FocusTargetNode;", "getRootFocusNode$ui_release", "()Landroidx/compose/ui/focus/FocusTargetNode;", "setRootFocusNode$ui_release", "(Landroidx/compose/ui/focus/FocusTargetNode;)V", "focusInvalidationManager", "Landroidx/compose/ui/focus/FocusInvalidationManager;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "requestOwnerFocus", "", "focusDirection", "Landroidx/compose/ui/focus/FocusDirection;", "previouslyFocusedRect", "Landroidx/compose/ui/geometry/Rect;", "requestOwnerFocus-7o62pno", "keysCurrentlyDown", "Landroidx/collection/MutableLongSet;", "takeFocus", "takeFocus-aToIllA", "(ILandroidx/compose/ui/geometry/Rect;)Z", "releaseFocus", "", "clearOwnerFocus", "clearFocus", "force", "refreshFocusEvents", "clearFocus-I7lrPNg", "(ZZZI)Z", "forced", "moveFocus", "moveFocus-3ESFkO8", "(I)Z", "focusSearch", "focusedRect", "onFound", "Lkotlin/Function1;", "focusSearch-ULY8qGw", "(ILandroidx/compose/ui/geometry/Rect;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;", "dispatchKeyEvent", "keyEvent", "Landroidx/compose/ui/input/key/KeyEvent;", "onFocusedItem", "Lkotlin/Function0;", "dispatchKeyEvent-YhN2O0w", "(Landroid/view/KeyEvent;Lkotlin/jvm/functions/Function0;)Z", "dispatchInterceptedSoftKeyboardEvent", "dispatchInterceptedSoftKeyboardEvent-ZmokQxo", "(Landroid/view/KeyEvent;)Z", "dispatchRotaryEvent", NotificationCompat.CATEGORY_EVENT, "Landroidx/compose/ui/input/rotary/RotaryScrollEvent;", "dispatchIndirectTouchEvent", "Landroidx/compose/ui/input/indirect/IndirectTouchEvent;", "scheduleInvalidation", "node", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "scheduleInvalidationForOwner", "traverseAncestorsIncludingSelf", "T", "Landroidx/compose/ui/node/DelegatableNode;", ClassDiscriminatorModeKt.CLASS_DISCRIMINATOR_KEY, "Landroidx/compose/ui/node/NodeKind;", "onPreVisit", "onVisit", "onPostVisit", "traverseAncestorsIncludingSelf-QFhIj7k", "(Landroidx/compose/ui/node/DelegatableNode;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "nearestAncestorIncludingSelf", "", "nearestAncestorIncludingSelf-64DMado", "(Landroidx/compose/ui/node/DelegatableNode;I)Ljava/lang/Object;", "getFocusRect", "findFocusTargetNode", "rootState", "Landroidx/compose/ui/focus/FocusState;", "getRootState", "()Landroidx/compose/ui/focus/FocusState;", "listeners", "Landroidx/collection/MutableObjectList;", "Landroidx/compose/ui/focus/FocusListener;", "getListeners", "()Landroidx/collection/MutableObjectList;", "value", "activeFocusTargetNode", "getActiveFocusTargetNode", "setActiveFocusTargetNode", "isFocusCaptured", "()Z", "setFocusCaptured", "(Z)V", "lastLocalKeyInputNode", "Landroidx/compose/ui/Modifier$Node;", "validateKeyEvent", "validateKeyEvent-ZmokQxo", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class FocusOwnerImpl implements FocusOwner {
    public static final int $stable = 8;
    private FocusTargetNode activeFocusTargetNode;
    private final FocusInvalidationManager focusInvalidationManager;
    private boolean isFocusCaptured;
    private MutableLongSet keysCurrentlyDown;
    private final Owner owner;
    private final PlatformFocusOwner platformFocusOwner;
    private FocusTargetNode rootFocusNode = new FocusTargetNode(Focusability.INSTANCE.m3775getNeverLCbbffg(), null, null, 6, null);
    private final Modifier modifier = new ModifierNodeElement<FocusTargetNode>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // androidx.compose.ui.node.ModifierNodeElement
        /* renamed from: create */
        public FocusTargetNode getNode() {
            return this.this$0.getRootFocusNode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void update(FocusTargetNode node) {
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public void inspectableProperties(InspectorInfo $this$inspectableProperties) {
            $this$inspectableProperties.setName("RootFocusTarget");
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public int hashCode() {
            return this.this$0.getRootFocusNode().hashCode();
        }

        @Override // androidx.compose.ui.node.ModifierNodeElement
        public boolean equals(Object other) {
            return other == this;
        }
    };
    private final MutableObjectList<FocusListener> listeners = new MutableObjectList<>(1);

    /* compiled from: FocusOwnerImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CustomDestinationResult.values().length];
            try {
                iArr[CustomDestinationResult.Redirected.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                iArr[CustomDestinationResult.Cancelled.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                iArr[CustomDestinationResult.RedirectCancelled.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                iArr[CustomDestinationResult.None.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FocusOwnerImpl(PlatformFocusOwner platformFocusOwner, Owner owner) {
        this.platformFocusOwner = platformFocusOwner;
        this.owner = owner;
        this.focusInvalidationManager = new FocusInvalidationManager(this, this.owner);
    }

    /* renamed from: getRootFocusNode$ui_release, reason: from getter */
    public final FocusTargetNode getRootFocusNode() {
        return this.rootFocusNode;
    }

    public final void setRootFocusNode$ui_release(FocusTargetNode focusTargetNode) {
        this.rootFocusNode = focusTargetNode;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public Modifier getModifier() {
        return this.modifier;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: requestOwnerFocus-7o62pno */
    public boolean mo3739requestOwnerFocus7o62pno(FocusDirection focusDirection, Rect previouslyFocusedRect) {
        return this.platformFocusOwner.mo3782requestOwnerFocus7o62pno(focusDirection, previouslyFocusedRect);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: takeFocus-aToIllA */
    public boolean mo3740takeFocusaToIllA(final int focusDirection, Rect previouslyFocusedRect) {
        Boolean boolMo3738focusSearchULY8qGw = mo3738focusSearchULY8qGw(focusDirection, previouslyFocusedRect, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$takeFocus$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FocusTargetNode it) {
                return Boolean.valueOf(it.mo3751requestFocus3ESFkO8(focusDirection));
            }
        });
        if (boolMo3738focusSearchULY8qGw != null) {
            return boolMo3738focusSearchULY8qGw.booleanValue();
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void releaseFocus() {
        FocusTransactionsKt.clearFocus(this.rootFocusNode, true, true);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void clearOwnerFocus() {
        this.platformFocusOwner.clearOwnerFocus();
    }

    @Override // androidx.compose.ui.focus.FocusManager
    public void clearFocus(boolean force) {
        mo3735clearFocusI7lrPNg(force, true, true, FocusDirection.INSTANCE.m3725getExitdhqQ8s());
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: clearFocus-I7lrPNg */
    public boolean mo3735clearFocusI7lrPNg(boolean force, boolean refreshFocusEvents, boolean clearOwnerFocus, int focusDirection) {
        boolean clearedFocusSuccessfully;
        if (!force) {
            switch (WhenMappings.$EnumSwitchMapping$0[FocusTransactionsKt.m3758performCustomClearFocusMxy_nc0(this.rootFocusNode, focusDirection).ordinal()]) {
                case 1:
                case 2:
                case 3:
                    clearedFocusSuccessfully = false;
                    break;
                case 4:
                    clearedFocusSuccessfully = clearFocus(force, refreshFocusEvents);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } else {
            clearedFocusSuccessfully = clearFocus(force, refreshFocusEvents);
        }
        if (clearedFocusSuccessfully && clearOwnerFocus) {
            clearOwnerFocus();
        }
        return clearedFocusSuccessfully;
    }

    static /* synthetic */ boolean clearFocus$default(FocusOwnerImpl focusOwnerImpl, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return focusOwnerImpl.clearFocus(z, z2);
    }

    private final boolean clearFocus(boolean forced, boolean refreshFocusEvents) {
        FocusTargetNode previousActiveFocusTargetNode;
        Object obj;
        NodeChain nodes;
        FocusTargetNode previousActiveFocusTargetNode2;
        FocusTargetNode previousActiveFocusTargetNode3;
        Object node$iv$iv;
        DelegatingNode this_$iv$iv$iv;
        int $i$f$forEachImmediateDelegate$ui_release;
        Modifier.Node node;
        int count$iv$iv;
        MutableVector mutableVector;
        if (getActiveFocusTargetNode() == null) {
            return true;
        }
        Object obj2 = null;
        if (getIsFocusCaptured() && !forced) {
            return false;
        }
        FocusTargetNode previousActiveFocusTargetNode4 = getActiveFocusTargetNode();
        setActiveFocusTargetNode(null);
        if (!refreshFocusEvents || previousActiveFocusTargetNode4 == null) {
            return true;
        }
        previousActiveFocusTargetNode4.dispatchFocusCallbacks$ui_release(getIsFocusCaptured() ? FocusStateImpl.Captured : FocusStateImpl.Active, FocusStateImpl.Inactive);
        FocusTargetNode $this$visitAncestors_u2dY_u2dYKmho_u24default$iv = previousActiveFocusTargetNode4;
        int iM5794constructorimpl = NodeKind.m5794constructorimpl(1024);
        boolean value$iv$iv$iv = $this$visitAncestors_u2dY_u2dYKmho_u24default$iv.getNode().getIsAttached();
        if (!value$iv$iv$iv) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node$iv$iv2 = $this$visitAncestors_u2dY_u2dYKmho_u24default$iv.getNode().getParent();
        LayoutNode layout$iv$iv = DelegatableNodeKt.requireLayoutNode($this$visitAncestors_u2dY_u2dYKmho_u24default$iv);
        while (layout$iv$iv != null) {
            Modifier.Node head$iv$iv = layout$iv$iv.getNodes().getHead();
            if ((head$iv$iv.getAggregateChildKindSet() & iM5794constructorimpl) != 0) {
                while (node$iv$iv2 != null) {
                    if ((node$iv$iv2.getKindSet() & iM5794constructorimpl) != 0) {
                        Modifier.Node it$iv = node$iv$iv2;
                        MutableVector mutableVector2 = null;
                        Modifier.Node this_$iv$iv$iv2 = it$iv;
                        while (this_$iv$iv$iv2 != null) {
                            if (this_$iv$iv$iv2 instanceof FocusTargetNode) {
                                FocusTargetNode it = (FocusTargetNode) this_$iv$iv$iv2;
                                previousActiveFocusTargetNode3 = previousActiveFocusTargetNode4;
                                it.dispatchFocusCallbacks$ui_release(FocusStateImpl.ActiveParent, FocusStateImpl.Inactive);
                                node$iv$iv = null;
                            } else {
                                previousActiveFocusTargetNode3 = previousActiveFocusTargetNode4;
                                if (((this_$iv$iv$iv2.getKindSet() & iM5794constructorimpl) != 0) && (this_$iv$iv$iv2 instanceof DelegatingNode)) {
                                    int count$iv$iv2 = 0;
                                    DelegatingNode this_$iv$iv$iv3 = (DelegatingNode) this_$iv$iv$iv2;
                                    int $i$f$forEachImmediateDelegate$ui_release2 = 0;
                                    Modifier.Node node$iv$iv$iv = this_$iv$iv$iv3.getDelegate();
                                    while (node$iv$iv$iv != null) {
                                        Modifier.Node next$iv$iv = node$iv$iv$iv;
                                        if ((next$iv$iv.getKindSet() & iM5794constructorimpl) != 0) {
                                            count$iv$iv2++;
                                            this_$iv$iv$iv = this_$iv$iv$iv3;
                                            if (count$iv$iv2 == 1) {
                                                $i$f$forEachImmediateDelegate$ui_release = $i$f$forEachImmediateDelegate$ui_release2;
                                                node = next$iv$iv;
                                            } else {
                                                if (mutableVector2 == null) {
                                                    count$iv$iv = count$iv$iv2;
                                                    $i$f$forEachImmediateDelegate$ui_release = $i$f$forEachImmediateDelegate$ui_release2;
                                                    node = this_$iv$iv$iv2;
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                } else {
                                                    count$iv$iv = count$iv$iv2;
                                                    $i$f$forEachImmediateDelegate$ui_release = $i$f$forEachImmediateDelegate$ui_release2;
                                                    node = this_$iv$iv$iv2;
                                                    mutableVector = mutableVector2;
                                                }
                                                Modifier.Node theNode$iv$iv = node;
                                                if (theNode$iv$iv != null) {
                                                    if (mutableVector != null) {
                                                        mutableVector.add(theNode$iv$iv);
                                                    }
                                                    node = null;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.add(next$iv$iv);
                                                }
                                                mutableVector2 = mutableVector;
                                                count$iv$iv2 = count$iv$iv;
                                            }
                                        } else {
                                            this_$iv$iv$iv = this_$iv$iv$iv3;
                                            $i$f$forEachImmediateDelegate$ui_release = $i$f$forEachImmediateDelegate$ui_release2;
                                            node = this_$iv$iv$iv2;
                                        }
                                        node$iv$iv$iv = node$iv$iv$iv.getChild();
                                        this_$iv$iv$iv3 = this_$iv$iv$iv;
                                        $i$f$forEachImmediateDelegate$ui_release2 = $i$f$forEachImmediateDelegate$ui_release;
                                        this_$iv$iv$iv2 = node;
                                    }
                                    Modifier.Node node2 = this_$iv$iv$iv2;
                                    node$iv$iv = null;
                                    if (count$iv$iv2 == 1) {
                                        obj2 = null;
                                        previousActiveFocusTargetNode4 = previousActiveFocusTargetNode3;
                                        this_$iv$iv$iv2 = node2;
                                    }
                                } else {
                                    node$iv$iv = null;
                                }
                            }
                            obj2 = node$iv$iv;
                            this_$iv$iv$iv2 = DelegatableNodeKt.pop(mutableVector2);
                            previousActiveFocusTargetNode4 = previousActiveFocusTargetNode3;
                        }
                        previousActiveFocusTargetNode2 = previousActiveFocusTargetNode4;
                    } else {
                        previousActiveFocusTargetNode2 = previousActiveFocusTargetNode4;
                    }
                    node$iv$iv2 = node$iv$iv2.getParent();
                    obj2 = obj2;
                    previousActiveFocusTargetNode4 = previousActiveFocusTargetNode2;
                }
                previousActiveFocusTargetNode = previousActiveFocusTargetNode4;
                obj = obj2;
            } else {
                previousActiveFocusTargetNode = previousActiveFocusTargetNode4;
                obj = obj2;
            }
            layout$iv$iv = layout$iv$iv.getParent$ui_release();
            node$iv$iv2 = (layout$iv$iv == null || (nodes = layout$iv$iv.getNodes()) == null) ? null : nodes.getTail();
            obj2 = obj;
            previousActiveFocusTargetNode4 = previousActiveFocusTargetNode;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.Boolean] */
    @Override // androidx.compose.ui.focus.FocusManager
    /* renamed from: moveFocus-3ESFkO8 */
    public boolean mo3733moveFocus3ESFkO8(final int focusDirection) {
        if (ComposeUiFlags.isViewFocusFixEnabled && this.platformFocusOwner.mo3781moveFocusInChildren3ESFkO8(focusDirection)) {
            return true;
        }
        final Ref.ObjectRef requestFocusSuccess = new Ref.ObjectRef();
        requestFocusSuccess.element = false;
        FocusTargetNode activeNodeBefore = getActiveFocusTargetNode();
        Boolean focusSearchSuccess = mo3738focusSearchULY8qGw(focusDirection, this.platformFocusOwner.getEmbeddedViewFocusRect(), new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$moveFocus$focusSearchSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r1v2, types: [T, java.lang.Boolean] */
            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FocusTargetNode it) {
                requestFocusSuccess.element = Boolean.valueOf(it.mo3751requestFocus3ESFkO8(focusDirection));
                return requestFocusSuccess.element;
            }
        });
        if (Intrinsics.areEqual((Object) focusSearchSuccess, (Object) true) && activeNodeBefore != getActiveFocusTargetNode()) {
            return true;
        }
        if (focusSearchSuccess == null || requestFocusSuccess.element == 0) {
            return false;
        }
        if (focusSearchSuccess.booleanValue() && ((Boolean) requestFocusSuccess.element).booleanValue()) {
            return true;
        }
        if (FocusOwnerImplKt.m3744is1dFocusSearch3ESFkO8(focusDirection)) {
            boolean clearFocus = mo3735clearFocusI7lrPNg(false, true, false, focusDirection);
            return clearFocus && mo3740takeFocusaToIllA(focusDirection, null);
        }
        boolean clearFocus2 = ComposeUiFlags.isViewFocusFixEnabled;
        return !clearFocus2 && this.platformFocusOwner.mo3781moveFocusInChildren3ESFkO8(focusDirection);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: focusSearch-ULY8qGw */
    public Boolean mo3738focusSearchULY8qGw(int focusDirection, Rect focusedRect, final Function1<? super FocusTargetNode, Boolean> onFound) {
        final FocusTargetNode source = findFocusTargetNode();
        if (source != null) {
            FocusRequester customDest = FocusTraversalKt.m3764customFocusSearchOMvw8(source, focusDirection, this.owner.getLayoutDirection());
            if (Intrinsics.areEqual(customDest, FocusRequester.INSTANCE.getCancel())) {
                return null;
            }
            if (Intrinsics.areEqual(customDest, FocusRequester.INSTANCE.getRedirect$ui_release())) {
                FocusTargetNode focusTargetNodeFindFocusTargetNode = findFocusTargetNode();
                if (focusTargetNodeFindFocusTargetNode != null) {
                    return onFound.invoke(focusTargetNodeFindFocusTargetNode);
                }
                return null;
            }
            if (!Intrinsics.areEqual(customDest, FocusRequester.INSTANCE.getDefault())) {
                return Boolean.valueOf(customDest.findFocusTargetNode$ui_release(onFound));
            }
        } else {
            source = null;
        }
        return FocusTraversalKt.m3765focusSearch0X8WOeE(this.rootFocusNode, focusDirection, this.owner.getLayoutDirection(), focusedRect, new Function1<FocusTargetNode, Boolean>() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$focusSearch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(FocusTargetNode it) {
                boolean zBooleanValue;
                if (Intrinsics.areEqual(it, source)) {
                    zBooleanValue = false;
                } else {
                    if (Intrinsics.areEqual(it, this.getRootFocusNode())) {
                        throw new IllegalStateException("Focus search landed at the root.".toString());
                    }
                    zBooleanValue = onFound.invoke(it).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x0632, code lost:
    
        if (r45.invoke().booleanValue() == false) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0636, code lost:
    
        r0 = r25.getNode();
        r1 = 0;
        r3 = new kotlin.jvm.internal.Ref.ObjectRef();
        r4 = new kotlin.jvm.internal.Ref.ObjectRef();
        r4.element = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x064a, code lost:
    
        if (r4.element == null) goto L436;
     */
    /* JADX WARN: Code restructure failed: missing block: B:326:0x0650, code lost:
    
        if ((r4.element instanceof androidx.compose.ui.input.key.KeyInputModifierNode) == false) goto L331;
     */
    /* JADX WARN: Code restructure failed: missing block: B:328:0x065b, code lost:
    
        if (((androidx.compose.ui.input.key.KeyInputModifierNode) r4.element).mo219onKeyEventZmokQxo(r44) == false) goto L330;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x065f, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0673, code lost:
    
        if ((((androidx.compose.ui.Modifier.Node) r4.element).getKindSet() & r37) == 0) goto L334;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0675, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x0677, code lost:
    
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:0x0678, code lost:
    
        if (r7 == false) goto L440;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x067e, code lost:
    
        if ((r4.element instanceof androidx.compose.ui.node.DelegatingNode) == false) goto L441;
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0680, code lost:
    
        r7 = 0;
        r12 = ((androidx.compose.ui.node.DelegatingNode) r4.element).getDelegate();
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x068a, code lost:
    
        if (r12 == null) goto L446;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x068c, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x0697, code lost:
    
        if ((r13.getKindSet() & r37) == 0) goto L343;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x0699, code lost:
    
        r15 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x069b, code lost:
    
        r15 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x069c, code lost:
    
        if (r15 == false) goto L363;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x069e, code lost:
    
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:346:0x06a1, code lost:
    
        if (r7 != 1) goto L348;
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x06a3, code lost:
    
        r4.element = r13;
        r15 = kotlin.Unit.INSTANCE;
        r16 = r0;
        r18 = r1;
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x06af, code lost:
    
        r15 = (androidx.compose.runtime.collection.MutableVector) r3.element;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x06b3, code lost:
    
        if (r15 != null) goto L351;
     */
    /* JADX WARN: Code restructure failed: missing block: B:350:0x06b5, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
        r15 = new androidx.compose.runtime.collection.MutableVector(new androidx.compose.ui.Modifier.Node[16], 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x06cd, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
        r15 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x06d3, code lost:
    
        r3.element = r15;
        r0 = (androidx.compose.ui.Modifier.Node) r4.element;
     */
    /* JADX WARN: Code restructure failed: missing block: B:353:0x06d9, code lost:
    
        if (r0 == null) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x06db, code lost:
    
        r1 = (androidx.compose.runtime.collection.MutableVector) r3.element;
     */
    /* JADX WARN: Code restructure failed: missing block: B:355:0x06df, code lost:
    
        if (r1 == null) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x06e1, code lost:
    
        java.lang.Boolean.valueOf(r1.add(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x06e8, code lost:
    
        r4.element = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x06ed, code lost:
    
        r5 = (androidx.compose.runtime.collection.MutableVector) r3.element;
     */
    /* JADX WARN: Code restructure failed: missing block: B:360:0x06f1, code lost:
    
        if (r5 == null) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x06f3, code lost:
    
        java.lang.Boolean.valueOf(r5.add(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:363:0x06fb, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x0702, code lost:
    
        r12 = r12.getChild();
        r0 = r16;
        r1 = r18;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x0711, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:366:0x0719, code lost:
    
        if (r7 != 1) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x071b, code lost:
    
        r0 = r16;
        r1 = r18;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x0723, code lost:
    
        r16 = r0;
        r18 = r1;
        r19 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x072a, code lost:
    
        r4.element = androidx.compose.ui.node.DelegatableNodeKt.pop((androidx.compose.runtime.collection.MutableVector) r3.element);
        r0 = r16;
        r1 = r18;
        r5 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x0742, code lost:
    
        if (r10 == null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x0744, code lost:
    
        r0 = r10;
        r3 = 0;
        r4 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x074e, code lost:
    
        if (r3 >= r4) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:375:0x075c, code lost:
    
        if (((androidx.compose.ui.input.key.KeyInputModifierNode) r0.get(r3)).mo219onKeyEventZmokQxo(r44) == false) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:377:0x0760, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0766, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0769, code lost:
    
        r0 = kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v105 */
    /* JADX WARN: Type inference failed for: r0v136 */
    /* JADX WARN: Type inference failed for: r0v63, types: [T, androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v66, types: [T, androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v67 */
    /* JADX WARN: Type inference failed for: r0v73, types: [T, androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v89, types: [T, androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v99, types: [T] */
    /* JADX WARN: Type inference failed for: r13v3, types: [T, androidx.compose.ui.Modifier$Node, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v11, types: [T, androidx.compose.ui.Modifier$Node, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v12, types: [T] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r15v17 */
    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchKeyEvent-YhN2O0w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo3737dispatchKeyEventYhN2O0w(android.view.KeyEvent r44, kotlin.jvm.functions.Function0<java.lang.Boolean> r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1927
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.mo3737dispatchKeyEventYhN2O0w(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$Node] */
    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo */
    public boolean mo3736dispatchInterceptedSoftKeyboardEventZmokQxo(KeyEvent keyEvent) {
        int i;
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode;
        Modifier.Node node;
        int i2;
        Modifier.Node node2;
        int i3;
        MutableVector mutableVector;
        Modifier.Node node3;
        int i4;
        Modifier.Node node4;
        int i5;
        MutableVector mutableVector2;
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode2;
        int i6;
        NodeChain nodes;
        int i7;
        int i8;
        Modifier.Node node5;
        int i9;
        Modifier.Node node6;
        MutableVector mutableVector3;
        Modifier.Node node7;
        Modifier.Node node8;
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode3;
        FocusTargetNode focusTargetNode;
        int i10;
        NodeChain nodes2;
        FocusTargetNode focusTargetNode2;
        FocusTargetNode focusTargetNode3;
        FocusTargetNode focusTargetNode4;
        MutableVector mutableVector4;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.rootFocusNode);
        int i11 = 131072;
        int i12 = 1;
        if (focusTargetNodeFindActiveFocusNode != null) {
            FocusTargetNode focusTargetNode5 = focusTargetNodeFindActiveFocusNode;
            int iM5794constructorimpl = NodeKind.m5794constructorimpl(131072);
            if (!focusTargetNode5.getNode().getIsAttached()) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node9 = focusTargetNode5.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode5);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    i = i11;
                    softKeyboardInterceptionModifierNode3 = null;
                    break;
                }
                if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl) != 0) {
                    while (node9 != null) {
                        if ((node9.getKindSet() & iM5794constructorimpl) != 0) {
                            MutableVector mutableVector5 = null;
                            i = i11;
                            Modifier.Node nodePop = node9;
                            while (nodePop != 0) {
                                if (nodePop instanceof SoftKeyboardInterceptionModifierNode) {
                                    softKeyboardInterceptionModifierNode3 = nodePop;
                                    break loop0;
                                }
                                if (((nodePop.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) == 0 || !(nodePop instanceof DelegatingNode)) {
                                    focusTargetNode3 = focusTargetNode5;
                                    nodePop = DelegatableNodeKt.pop(mutableVector5);
                                    focusTargetNode5 = focusTargetNode3;
                                    i12 = 1;
                                } else {
                                    int i13 = 0;
                                    Modifier.Node delegate = nodePop.getDelegate();
                                    nodePop = nodePop;
                                    while (delegate != null) {
                                        Modifier.Node node10 = delegate;
                                        if (((node10.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) != 0) {
                                            i13++;
                                            if (i13 == i12) {
                                                nodePop = node10;
                                                focusTargetNode4 = focusTargetNode5;
                                            } else {
                                                if (mutableVector5 == null) {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                                } else {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = mutableVector5;
                                                }
                                                Object obj = nodePop;
                                                nodePop = nodePop;
                                                if (obj != null) {
                                                    if (mutableVector4 != null) {
                                                        mutableVector4.add(obj);
                                                    }
                                                    nodePop = 0;
                                                }
                                                if (mutableVector4 != null) {
                                                    mutableVector4.add(node10);
                                                }
                                                mutableVector5 = mutableVector4;
                                            }
                                        } else {
                                            focusTargetNode4 = focusTargetNode5;
                                        }
                                        delegate = delegate.getChild();
                                        focusTargetNode5 = focusTargetNode4;
                                        i12 = 1;
                                        nodePop = nodePop;
                                    }
                                    focusTargetNode3 = focusTargetNode5;
                                    if (i13 == 1) {
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    } else {
                                        nodePop = DelegatableNodeKt.pop(mutableVector5);
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    }
                                }
                            }
                            focusTargetNode2 = focusTargetNode5;
                        } else {
                            focusTargetNode2 = focusTargetNode5;
                            i = i11;
                        }
                        node9 = node9.getParent();
                        i12 = 1;
                        i11 = i;
                        focusTargetNode5 = focusTargetNode2;
                    }
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                } else {
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                node9 = (layoutNodeRequireLayoutNode == null || (nodes2 = layoutNodeRequireLayoutNode.getNodes()) == null) ? null : nodes2.getTail();
                i12 = 1;
                i11 = i10;
                focusTargetNode5 = focusTargetNode;
            }
            softKeyboardInterceptionModifierNode = softKeyboardInterceptionModifierNode3;
        } else {
            i = 131072;
            softKeyboardInterceptionModifierNode = null;
        }
        if (softKeyboardInterceptionModifierNode == null) {
            return false;
        }
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode4 = softKeyboardInterceptionModifierNode;
        int iM5794constructorimpl2 = NodeKind.m5794constructorimpl(i);
        ArrayList arrayList = null;
        if (!softKeyboardInterceptionModifierNode4.getNode().getIsAttached()) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = softKeyboardInterceptionModifierNode4.getNode().getParent();
        LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(softKeyboardInterceptionModifierNode4);
        while (layoutNodeRequireLayoutNode2 != null) {
            if ((layoutNodeRequireLayoutNode2.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl2) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM5794constructorimpl2) != 0) {
                        MutableVector mutableVector6 = null;
                        Modifier.Node nodePop2 = parent;
                        while (nodePop2 != null) {
                            SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode5 = softKeyboardInterceptionModifierNode4;
                            if (nodePop2 instanceof SoftKeyboardInterceptionModifierNode) {
                                Modifier.Node node11 = nodePop2;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(node11);
                                i7 = iM5794constructorimpl2;
                            } else if (((nodePop2.getKindSet() & iM5794constructorimpl2) != 0) && (nodePop2 instanceof DelegatingNode)) {
                                int i14 = 0;
                                Modifier.Node delegate2 = ((DelegatingNode) nodePop2).getDelegate();
                                while (delegate2 != null) {
                                    Modifier.Node node12 = delegate2;
                                    if ((node12.getKindSet() & iM5794constructorimpl2) != 0) {
                                        i14++;
                                        i8 = iM5794constructorimpl2;
                                        if (i14 == 1) {
                                            node5 = node12;
                                        } else {
                                            if (mutableVector6 == null) {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            } else {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = mutableVector6;
                                            }
                                            Modifier.Node node13 = node6;
                                            if (node13 != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.add(node13);
                                                }
                                                node7 = null;
                                            } else {
                                                node7 = node6;
                                            }
                                            if (mutableVector3 != null) {
                                                node8 = node7;
                                                mutableVector3.add(node12);
                                            } else {
                                                node8 = node7;
                                            }
                                            node5 = node8;
                                            i14 = i9;
                                            mutableVector6 = mutableVector3;
                                        }
                                    } else {
                                        i8 = iM5794constructorimpl2;
                                        node5 = nodePop2;
                                    }
                                    delegate2 = delegate2.getChild();
                                    iM5794constructorimpl2 = i8;
                                    nodePop2 = node5;
                                }
                                i7 = iM5794constructorimpl2;
                                Modifier.Node node14 = nodePop2;
                                if (i14 == 1) {
                                    softKeyboardInterceptionModifierNode4 = softKeyboardInterceptionModifierNode5;
                                    iM5794constructorimpl2 = i7;
                                    nodePop2 = node14;
                                }
                            } else {
                                i7 = iM5794constructorimpl2;
                            }
                            nodePop2 = DelegatableNodeKt.pop(mutableVector6);
                            softKeyboardInterceptionModifierNode4 = softKeyboardInterceptionModifierNode5;
                            iM5794constructorimpl2 = i7;
                        }
                    }
                    parent = parent.getParent();
                    softKeyboardInterceptionModifierNode4 = softKeyboardInterceptionModifierNode4;
                    iM5794constructorimpl2 = iM5794constructorimpl2;
                }
                softKeyboardInterceptionModifierNode2 = softKeyboardInterceptionModifierNode4;
                i6 = iM5794constructorimpl2;
            } else {
                softKeyboardInterceptionModifierNode2 = softKeyboardInterceptionModifierNode4;
                i6 = iM5794constructorimpl2;
            }
            layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui_release();
            parent = (layoutNodeRequireLayoutNode2 == null || (nodes = layoutNodeRequireLayoutNode2.getNodes()) == null) ? null : nodes.getTail();
            softKeyboardInterceptionModifierNode4 = softKeyboardInterceptionModifierNode2;
            iM5794constructorimpl2 = i6;
        }
        SoftKeyboardInterceptionModifierNode softKeyboardInterceptionModifierNode6 = softKeyboardInterceptionModifierNode4;
        int i15 = iM5794constructorimpl2;
        if (arrayList != null) {
            List list = arrayList;
            int size = list.size() - 1;
            if (size >= 0) {
                do {
                    int i16 = size;
                    size--;
                    if (((SoftKeyboardInterceptionModifierNode) list.get(i16)).mo4918onPreInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                        return true;
                    }
                } while (size >= 0);
            }
        }
        Modifier.Node node15 = softKeyboardInterceptionModifierNode6.getNode();
        int i17 = 0;
        MutableVector mutableVector7 = null;
        Modifier.Node nodePop3 = node15;
        while (nodePop3 != null) {
            if (nodePop3 instanceof SoftKeyboardInterceptionModifierNode) {
                if (((SoftKeyboardInterceptionModifierNode) nodePop3).mo4918onPreInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                    return true;
                }
                node3 = node15;
                i4 = i17;
            } else if (((nodePop3.getKindSet() & i15) != 0) && (nodePop3 instanceof DelegatingNode)) {
                int i18 = 0;
                Modifier.Node delegate3 = ((DelegatingNode) nodePop3).getDelegate();
                while (delegate3 != null) {
                    Modifier.Node node16 = delegate3;
                    if ((node16.getKindSet() & i15) != 0) {
                        i18++;
                        if (i18 == 1) {
                            nodePop3 = node16;
                            node4 = node15;
                            i5 = i17;
                        } else {
                            if (mutableVector7 == null) {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = mutableVector7;
                            }
                            mutableVector7 = mutableVector2;
                            Modifier.Node node17 = nodePop3;
                            if (node17 != null) {
                                if (mutableVector7 != null) {
                                    mutableVector7.add(node17);
                                }
                                nodePop3 = null;
                            }
                            if (mutableVector7 != null) {
                                mutableVector7.add(node16);
                            }
                        }
                    } else {
                        node4 = node15;
                        i5 = i17;
                    }
                    delegate3 = delegate3.getChild();
                    node15 = node4;
                    i17 = i5;
                }
                node3 = node15;
                i4 = i17;
                MutableVector mutableVector8 = mutableVector7;
                if (i18 == 1) {
                    node15 = node3;
                    i17 = i4;
                    mutableVector7 = mutableVector8;
                } else {
                    mutableVector7 = mutableVector8;
                }
            } else {
                node3 = node15;
                i4 = i17;
            }
            nodePop3 = DelegatableNodeKt.pop(mutableVector7);
            node15 = node3;
            i17 = i4;
        }
        Modifier.Node node18 = softKeyboardInterceptionModifierNode6.getNode();
        int i19 = 0;
        MutableVector mutableVector9 = null;
        Modifier.Node nodePop4 = node18;
        while (nodePop4 != null) {
            if (nodePop4 instanceof SoftKeyboardInterceptionModifierNode) {
                if (((SoftKeyboardInterceptionModifierNode) nodePop4).mo4917onInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                    return true;
                }
                node = node18;
                i2 = i19;
            } else if (((nodePop4.getKindSet() & i15) != 0) && (nodePop4 instanceof DelegatingNode)) {
                int i20 = 0;
                Modifier.Node delegate4 = ((DelegatingNode) nodePop4).getDelegate();
                while (delegate4 != null) {
                    Modifier.Node node19 = delegate4;
                    if ((node19.getKindSet() & i15) != 0) {
                        i20++;
                        if (i20 == 1) {
                            nodePop4 = node19;
                            node2 = node18;
                            i3 = i19;
                        } else {
                            if (mutableVector9 == null) {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = mutableVector9;
                            }
                            mutableVector9 = mutableVector;
                            Modifier.Node node20 = nodePop4;
                            if (node20 != null) {
                                if (mutableVector9 != null) {
                                    mutableVector9.add(node20);
                                }
                                nodePop4 = null;
                            }
                            if (mutableVector9 != null) {
                                mutableVector9.add(node19);
                            }
                        }
                    } else {
                        node2 = node18;
                        i3 = i19;
                    }
                    delegate4 = delegate4.getChild();
                    node18 = node2;
                    i19 = i3;
                }
                node = node18;
                i2 = i19;
                MutableVector mutableVector10 = mutableVector9;
                if (i20 == 1) {
                    node18 = node;
                    i19 = i2;
                    mutableVector9 = mutableVector10;
                } else {
                    mutableVector9 = mutableVector10;
                }
            } else {
                node = node18;
                i2 = i19;
            }
            nodePop4 = DelegatableNodeKt.pop(mutableVector9);
            node18 = node;
            i19 = i2;
        }
        if (arrayList == null) {
            return false;
        }
        List list2 = arrayList;
        int size2 = list2.size();
        for (int i21 = 0; i21 < size2; i21++) {
            if (((SoftKeyboardInterceptionModifierNode) list2.get(i21)).mo4917onInterceptKeyBeforeSoftKeyboardZmokQxo(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$Node] */
    @Override // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchRotaryEvent(RotaryScrollEvent event, Function0<Boolean> onFocusedItem) {
        int i;
        RotaryInputModifierNode rotaryInputModifierNode;
        Modifier.Node node;
        int i2;
        Modifier.Node node2;
        int i3;
        MutableVector mutableVector;
        Modifier.Node node3;
        int i4;
        Modifier.Node node4;
        int i5;
        MutableVector mutableVector2;
        RotaryInputModifierNode rotaryInputModifierNode2;
        int i6;
        NodeChain nodes;
        int i7;
        int i8;
        Modifier.Node node5;
        int i9;
        Modifier.Node node6;
        MutableVector mutableVector3;
        Modifier.Node node7;
        Modifier.Node node8;
        RotaryInputModifierNode rotaryInputModifierNode3;
        FocusTargetNode focusTargetNode;
        int i10;
        NodeChain nodes2;
        FocusTargetNode focusTargetNode2;
        FocusTargetNode focusTargetNode3;
        FocusTargetNode focusTargetNode4;
        MutableVector mutableVector4;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeFindFocusTargetNode = findFocusTargetNode();
        int i11 = 16384;
        int i12 = 1;
        if (focusTargetNodeFindFocusTargetNode != null) {
            FocusTargetNode focusTargetNode5 = focusTargetNodeFindFocusTargetNode;
            int iM5794constructorimpl = NodeKind.m5794constructorimpl(16384);
            if (!focusTargetNode5.getNode().getIsAttached()) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node9 = focusTargetNode5.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode5);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    i = i11;
                    rotaryInputModifierNode3 = null;
                    break;
                }
                if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl) != 0) {
                    while (node9 != null) {
                        if ((node9.getKindSet() & iM5794constructorimpl) != 0) {
                            MutableVector mutableVector5 = null;
                            i = i11;
                            Modifier.Node nodePop = node9;
                            while (nodePop != 0) {
                                if (nodePop instanceof RotaryInputModifierNode) {
                                    rotaryInputModifierNode3 = nodePop;
                                    break loop0;
                                }
                                if (((nodePop.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) == 0 || !(nodePop instanceof DelegatingNode)) {
                                    focusTargetNode3 = focusTargetNode5;
                                    nodePop = DelegatableNodeKt.pop(mutableVector5);
                                    focusTargetNode5 = focusTargetNode3;
                                    i12 = 1;
                                } else {
                                    int i13 = 0;
                                    Modifier.Node delegate = nodePop.getDelegate();
                                    nodePop = nodePop;
                                    while (delegate != null) {
                                        Modifier.Node node10 = delegate;
                                        if (((node10.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) != 0) {
                                            i13++;
                                            if (i13 == i12) {
                                                nodePop = node10;
                                                focusTargetNode4 = focusTargetNode5;
                                            } else {
                                                if (mutableVector5 == null) {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                                } else {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = mutableVector5;
                                                }
                                                Object obj = nodePop;
                                                nodePop = nodePop;
                                                if (obj != null) {
                                                    if (mutableVector4 != null) {
                                                        mutableVector4.add(obj);
                                                    }
                                                    nodePop = 0;
                                                }
                                                if (mutableVector4 != null) {
                                                    mutableVector4.add(node10);
                                                }
                                                mutableVector5 = mutableVector4;
                                            }
                                        } else {
                                            focusTargetNode4 = focusTargetNode5;
                                        }
                                        delegate = delegate.getChild();
                                        focusTargetNode5 = focusTargetNode4;
                                        i12 = 1;
                                        nodePop = nodePop;
                                    }
                                    focusTargetNode3 = focusTargetNode5;
                                    if (i13 == 1) {
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    } else {
                                        nodePop = DelegatableNodeKt.pop(mutableVector5);
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    }
                                }
                            }
                            focusTargetNode2 = focusTargetNode5;
                        } else {
                            focusTargetNode2 = focusTargetNode5;
                            i = i11;
                        }
                        node9 = node9.getParent();
                        i12 = 1;
                        i11 = i;
                        focusTargetNode5 = focusTargetNode2;
                    }
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                } else {
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                node9 = (layoutNodeRequireLayoutNode == null || (nodes2 = layoutNodeRequireLayoutNode.getNodes()) == null) ? null : nodes2.getTail();
                i12 = 1;
                i11 = i10;
                focusTargetNode5 = focusTargetNode;
            }
            rotaryInputModifierNode = rotaryInputModifierNode3;
        } else {
            i = 16384;
            rotaryInputModifierNode = null;
        }
        if (rotaryInputModifierNode == null) {
            return false;
        }
        RotaryInputModifierNode rotaryInputModifierNode4 = rotaryInputModifierNode;
        int iM5794constructorimpl2 = NodeKind.m5794constructorimpl(i);
        ArrayList arrayList = null;
        if (!rotaryInputModifierNode4.getNode().getIsAttached()) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = rotaryInputModifierNode4.getNode().getParent();
        LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(rotaryInputModifierNode4);
        while (layoutNodeRequireLayoutNode2 != null) {
            if ((layoutNodeRequireLayoutNode2.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl2) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM5794constructorimpl2) != 0) {
                        MutableVector mutableVector6 = null;
                        Modifier.Node nodePop2 = parent;
                        while (nodePop2 != null) {
                            RotaryInputModifierNode rotaryInputModifierNode5 = rotaryInputModifierNode4;
                            if (nodePop2 instanceof RotaryInputModifierNode) {
                                Modifier.Node node11 = nodePop2;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(node11);
                                i7 = iM5794constructorimpl2;
                            } else if (((nodePop2.getKindSet() & iM5794constructorimpl2) != 0) && (nodePop2 instanceof DelegatingNode)) {
                                int i14 = 0;
                                Modifier.Node delegate2 = ((DelegatingNode) nodePop2).getDelegate();
                                while (delegate2 != null) {
                                    Modifier.Node node12 = delegate2;
                                    if ((node12.getKindSet() & iM5794constructorimpl2) != 0) {
                                        i14++;
                                        i8 = iM5794constructorimpl2;
                                        if (i14 == 1) {
                                            node5 = node12;
                                        } else {
                                            if (mutableVector6 == null) {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            } else {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = mutableVector6;
                                            }
                                            Modifier.Node node13 = node6;
                                            if (node13 != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.add(node13);
                                                }
                                                node7 = null;
                                            } else {
                                                node7 = node6;
                                            }
                                            if (mutableVector3 != null) {
                                                node8 = node7;
                                                mutableVector3.add(node12);
                                            } else {
                                                node8 = node7;
                                            }
                                            node5 = node8;
                                            i14 = i9;
                                            mutableVector6 = mutableVector3;
                                        }
                                    } else {
                                        i8 = iM5794constructorimpl2;
                                        node5 = nodePop2;
                                    }
                                    delegate2 = delegate2.getChild();
                                    iM5794constructorimpl2 = i8;
                                    nodePop2 = node5;
                                }
                                i7 = iM5794constructorimpl2;
                                Modifier.Node node14 = nodePop2;
                                if (i14 == 1) {
                                    rotaryInputModifierNode4 = rotaryInputModifierNode5;
                                    iM5794constructorimpl2 = i7;
                                    nodePop2 = node14;
                                }
                            } else {
                                i7 = iM5794constructorimpl2;
                            }
                            nodePop2 = DelegatableNodeKt.pop(mutableVector6);
                            rotaryInputModifierNode4 = rotaryInputModifierNode5;
                            iM5794constructorimpl2 = i7;
                        }
                    }
                    parent = parent.getParent();
                    rotaryInputModifierNode4 = rotaryInputModifierNode4;
                    iM5794constructorimpl2 = iM5794constructorimpl2;
                }
                rotaryInputModifierNode2 = rotaryInputModifierNode4;
                i6 = iM5794constructorimpl2;
            } else {
                rotaryInputModifierNode2 = rotaryInputModifierNode4;
                i6 = iM5794constructorimpl2;
            }
            layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui_release();
            parent = (layoutNodeRequireLayoutNode2 == null || (nodes = layoutNodeRequireLayoutNode2.getNodes()) == null) ? null : nodes.getTail();
            rotaryInputModifierNode4 = rotaryInputModifierNode2;
            iM5794constructorimpl2 = i6;
        }
        RotaryInputModifierNode rotaryInputModifierNode6 = rotaryInputModifierNode4;
        int i15 = iM5794constructorimpl2;
        if (arrayList != null) {
            List list = arrayList;
            int size = list.size() - 1;
            if (size >= 0) {
                do {
                    int i16 = size;
                    size--;
                    if (((RotaryInputModifierNode) list.get(i16)).onPreRotaryScrollEvent(event)) {
                        return true;
                    }
                } while (size >= 0);
            }
        }
        Modifier.Node node15 = rotaryInputModifierNode6.getNode();
        int i17 = 0;
        MutableVector mutableVector7 = null;
        Modifier.Node nodePop3 = node15;
        while (nodePop3 != null) {
            if (nodePop3 instanceof RotaryInputModifierNode) {
                if (((RotaryInputModifierNode) nodePop3).onPreRotaryScrollEvent(event)) {
                    return true;
                }
                node3 = node15;
                i4 = i17;
            } else if (((nodePop3.getKindSet() & i15) != 0) && (nodePop3 instanceof DelegatingNode)) {
                int i18 = 0;
                Modifier.Node delegate3 = ((DelegatingNode) nodePop3).getDelegate();
                while (delegate3 != null) {
                    Modifier.Node node16 = delegate3;
                    if ((node16.getKindSet() & i15) != 0) {
                        i18++;
                        if (i18 == 1) {
                            nodePop3 = node16;
                            node4 = node15;
                            i5 = i17;
                        } else {
                            if (mutableVector7 == null) {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = mutableVector7;
                            }
                            mutableVector7 = mutableVector2;
                            Modifier.Node node17 = nodePop3;
                            if (node17 != null) {
                                if (mutableVector7 != null) {
                                    mutableVector7.add(node17);
                                }
                                nodePop3 = null;
                            }
                            if (mutableVector7 != null) {
                                mutableVector7.add(node16);
                            }
                        }
                    } else {
                        node4 = node15;
                        i5 = i17;
                    }
                    delegate3 = delegate3.getChild();
                    node15 = node4;
                    i17 = i5;
                }
                node3 = node15;
                i4 = i17;
                MutableVector mutableVector8 = mutableVector7;
                if (i18 == 1) {
                    node15 = node3;
                    i17 = i4;
                    mutableVector7 = mutableVector8;
                } else {
                    mutableVector7 = mutableVector8;
                }
            } else {
                node3 = node15;
                i4 = i17;
            }
            nodePop3 = DelegatableNodeKt.pop(mutableVector7);
            node15 = node3;
            i17 = i4;
        }
        if (onFocusedItem.invoke().booleanValue()) {
            return true;
        }
        Modifier.Node node18 = rotaryInputModifierNode6.getNode();
        int i19 = 0;
        MutableVector mutableVector9 = null;
        Modifier.Node nodePop4 = node18;
        while (nodePop4 != null) {
            if (nodePop4 instanceof RotaryInputModifierNode) {
                if (((RotaryInputModifierNode) nodePop4).onRotaryScrollEvent(event)) {
                    return true;
                }
                node = node18;
                i2 = i19;
            } else if (((nodePop4.getKindSet() & i15) != 0) && (nodePop4 instanceof DelegatingNode)) {
                int i20 = 0;
                Modifier.Node delegate4 = ((DelegatingNode) nodePop4).getDelegate();
                while (delegate4 != null) {
                    Modifier.Node node19 = delegate4;
                    if ((node19.getKindSet() & i15) != 0) {
                        i20++;
                        if (i20 == 1) {
                            nodePop4 = node19;
                            node2 = node18;
                            i3 = i19;
                        } else {
                            if (mutableVector9 == null) {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = mutableVector9;
                            }
                            mutableVector9 = mutableVector;
                            Modifier.Node node20 = nodePop4;
                            if (node20 != null) {
                                if (mutableVector9 != null) {
                                    mutableVector9.add(node20);
                                }
                                nodePop4 = null;
                            }
                            if (mutableVector9 != null) {
                                mutableVector9.add(node19);
                            }
                        }
                    } else {
                        node2 = node18;
                        i3 = i19;
                    }
                    delegate4 = delegate4.getChild();
                    node18 = node2;
                    i19 = i3;
                }
                node = node18;
                i2 = i19;
                MutableVector mutableVector10 = mutableVector9;
                if (i20 == 1) {
                    node18 = node;
                    i19 = i2;
                    mutableVector9 = mutableVector10;
                } else {
                    mutableVector9 = mutableVector10;
                }
            } else {
                node = node18;
                i2 = i19;
            }
            nodePop4 = DelegatableNodeKt.pop(mutableVector9);
            node18 = node;
            i19 = i2;
        }
        if (arrayList == null) {
            return false;
        }
        List list2 = arrayList;
        int size2 = list2.size();
        for (int i21 = 0; i21 < size2; i21++) {
            if (((RotaryInputModifierNode) list2.get(i21)).onRotaryScrollEvent(event)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [androidx.compose.ui.Modifier$Node] */
    @Override // androidx.compose.ui.focus.FocusOwner
    public boolean dispatchIndirectTouchEvent(IndirectTouchEvent event, Function0<Boolean> onFocusedItem) {
        int i;
        IndirectTouchInputModifierNode indirectTouchInputModifierNode;
        Modifier.Node node;
        int i2;
        Modifier.Node node2;
        int i3;
        MutableVector mutableVector;
        Modifier.Node node3;
        int i4;
        Modifier.Node node4;
        int i5;
        MutableVector mutableVector2;
        IndirectTouchInputModifierNode indirectTouchInputModifierNode2;
        int i6;
        NodeChain nodes;
        int i7;
        int i8;
        Modifier.Node node5;
        int i9;
        Modifier.Node node6;
        MutableVector mutableVector3;
        Modifier.Node node7;
        Modifier.Node node8;
        IndirectTouchInputModifierNode indirectTouchInputModifierNode3;
        FocusTargetNode focusTargetNode;
        int i10;
        NodeChain nodes2;
        FocusTargetNode focusTargetNode2;
        FocusTargetNode focusTargetNode3;
        FocusTargetNode focusTargetNode4;
        MutableVector mutableVector4;
        if (this.focusInvalidationManager.getIsInvalidationScheduled()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
            return false;
        }
        FocusTargetNode focusTargetNodeFindFocusTargetNode = findFocusTargetNode();
        int i11 = 2097152;
        int i12 = 1;
        if (focusTargetNodeFindFocusTargetNode != null) {
            FocusTargetNode focusTargetNode5 = focusTargetNodeFindFocusTargetNode;
            int iM5794constructorimpl = NodeKind.m5794constructorimpl(2097152);
            if (!focusTargetNode5.getNode().getIsAttached()) {
                InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
            }
            Modifier.Node node9 = focusTargetNode5.getNode();
            LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNode5);
            loop0: while (true) {
                if (layoutNodeRequireLayoutNode == null) {
                    i = i11;
                    indirectTouchInputModifierNode3 = null;
                    break;
                }
                if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl) != 0) {
                    while (node9 != null) {
                        if ((node9.getKindSet() & iM5794constructorimpl) != 0) {
                            MutableVector mutableVector5 = null;
                            i = i11;
                            Modifier.Node nodePop = node9;
                            while (nodePop != 0) {
                                if (nodePop instanceof IndirectTouchInputModifierNode) {
                                    indirectTouchInputModifierNode3 = nodePop;
                                    break loop0;
                                }
                                if (((nodePop.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) == 0 || !(nodePop instanceof DelegatingNode)) {
                                    focusTargetNode3 = focusTargetNode5;
                                    nodePop = DelegatableNodeKt.pop(mutableVector5);
                                    focusTargetNode5 = focusTargetNode3;
                                    i12 = 1;
                                } else {
                                    int i13 = 0;
                                    Modifier.Node delegate = nodePop.getDelegate();
                                    nodePop = nodePop;
                                    while (delegate != null) {
                                        Modifier.Node node10 = delegate;
                                        if (((node10.getKindSet() & iM5794constructorimpl) != 0 ? i12 : 0) != 0) {
                                            i13++;
                                            if (i13 == i12) {
                                                nodePop = node10;
                                                focusTargetNode4 = focusTargetNode5;
                                            } else {
                                                if (mutableVector5 == null) {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                                } else {
                                                    focusTargetNode4 = focusTargetNode5;
                                                    mutableVector4 = mutableVector5;
                                                }
                                                Object obj = nodePop;
                                                nodePop = nodePop;
                                                if (obj != null) {
                                                    if (mutableVector4 != null) {
                                                        mutableVector4.add(obj);
                                                    }
                                                    nodePop = 0;
                                                }
                                                if (mutableVector4 != null) {
                                                    mutableVector4.add(node10);
                                                }
                                                mutableVector5 = mutableVector4;
                                            }
                                        } else {
                                            focusTargetNode4 = focusTargetNode5;
                                        }
                                        delegate = delegate.getChild();
                                        focusTargetNode5 = focusTargetNode4;
                                        i12 = 1;
                                        nodePop = nodePop;
                                    }
                                    focusTargetNode3 = focusTargetNode5;
                                    if (i13 == 1) {
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    } else {
                                        nodePop = DelegatableNodeKt.pop(mutableVector5);
                                        focusTargetNode5 = focusTargetNode3;
                                        i12 = 1;
                                    }
                                }
                            }
                            focusTargetNode2 = focusTargetNode5;
                        } else {
                            focusTargetNode2 = focusTargetNode5;
                            i = i11;
                        }
                        node9 = node9.getParent();
                        i12 = 1;
                        i11 = i;
                        focusTargetNode5 = focusTargetNode2;
                    }
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                } else {
                    focusTargetNode = focusTargetNode5;
                    i10 = i11;
                }
                layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                node9 = (layoutNodeRequireLayoutNode == null || (nodes2 = layoutNodeRequireLayoutNode.getNodes()) == null) ? null : nodes2.getTail();
                i12 = 1;
                i11 = i10;
                focusTargetNode5 = focusTargetNode;
            }
            indirectTouchInputModifierNode = indirectTouchInputModifierNode3;
        } else {
            i = 2097152;
            indirectTouchInputModifierNode = null;
        }
        if (indirectTouchInputModifierNode == null) {
            return false;
        }
        IndirectTouchInputModifierNode indirectTouchInputModifierNode4 = indirectTouchInputModifierNode;
        int iM5794constructorimpl2 = NodeKind.m5794constructorimpl(i);
        ArrayList arrayList = null;
        if (!indirectTouchInputModifierNode4.getNode().getIsAttached()) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node parent = indirectTouchInputModifierNode4.getNode().getParent();
        LayoutNode layoutNodeRequireLayoutNode2 = DelegatableNodeKt.requireLayoutNode(indirectTouchInputModifierNode4);
        while (layoutNodeRequireLayoutNode2 != null) {
            if ((layoutNodeRequireLayoutNode2.getNodes().getHead().getAggregateChildKindSet() & iM5794constructorimpl2) != 0) {
                while (parent != null) {
                    if ((parent.getKindSet() & iM5794constructorimpl2) != 0) {
                        MutableVector mutableVector6 = null;
                        Modifier.Node nodePop2 = parent;
                        while (nodePop2 != null) {
                            IndirectTouchInputModifierNode indirectTouchInputModifierNode5 = indirectTouchInputModifierNode4;
                            if (nodePop2 instanceof IndirectTouchInputModifierNode) {
                                Modifier.Node node11 = nodePop2;
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(node11);
                                i7 = iM5794constructorimpl2;
                            } else if (((nodePop2.getKindSet() & iM5794constructorimpl2) != 0) && (nodePop2 instanceof DelegatingNode)) {
                                int i14 = 0;
                                Modifier.Node delegate2 = ((DelegatingNode) nodePop2).getDelegate();
                                while (delegate2 != null) {
                                    Modifier.Node node12 = delegate2;
                                    if ((node12.getKindSet() & iM5794constructorimpl2) != 0) {
                                        i14++;
                                        i8 = iM5794constructorimpl2;
                                        if (i14 == 1) {
                                            node5 = node12;
                                        } else {
                                            if (mutableVector6 == null) {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = new MutableVector(new Modifier.Node[16], 0);
                                            } else {
                                                i9 = i14;
                                                node6 = nodePop2;
                                                mutableVector3 = mutableVector6;
                                            }
                                            Modifier.Node node13 = node6;
                                            if (node13 != null) {
                                                if (mutableVector3 != null) {
                                                    mutableVector3.add(node13);
                                                }
                                                node7 = null;
                                            } else {
                                                node7 = node6;
                                            }
                                            if (mutableVector3 != null) {
                                                node8 = node7;
                                                mutableVector3.add(node12);
                                            } else {
                                                node8 = node7;
                                            }
                                            node5 = node8;
                                            i14 = i9;
                                            mutableVector6 = mutableVector3;
                                        }
                                    } else {
                                        i8 = iM5794constructorimpl2;
                                        node5 = nodePop2;
                                    }
                                    delegate2 = delegate2.getChild();
                                    iM5794constructorimpl2 = i8;
                                    nodePop2 = node5;
                                }
                                i7 = iM5794constructorimpl2;
                                Modifier.Node node14 = nodePop2;
                                if (i14 == 1) {
                                    indirectTouchInputModifierNode4 = indirectTouchInputModifierNode5;
                                    iM5794constructorimpl2 = i7;
                                    nodePop2 = node14;
                                }
                            } else {
                                i7 = iM5794constructorimpl2;
                            }
                            nodePop2 = DelegatableNodeKt.pop(mutableVector6);
                            indirectTouchInputModifierNode4 = indirectTouchInputModifierNode5;
                            iM5794constructorimpl2 = i7;
                        }
                    }
                    parent = parent.getParent();
                    indirectTouchInputModifierNode4 = indirectTouchInputModifierNode4;
                    iM5794constructorimpl2 = iM5794constructorimpl2;
                }
                indirectTouchInputModifierNode2 = indirectTouchInputModifierNode4;
                i6 = iM5794constructorimpl2;
            } else {
                indirectTouchInputModifierNode2 = indirectTouchInputModifierNode4;
                i6 = iM5794constructorimpl2;
            }
            layoutNodeRequireLayoutNode2 = layoutNodeRequireLayoutNode2.getParent$ui_release();
            parent = (layoutNodeRequireLayoutNode2 == null || (nodes = layoutNodeRequireLayoutNode2.getNodes()) == null) ? null : nodes.getTail();
            indirectTouchInputModifierNode4 = indirectTouchInputModifierNode2;
            iM5794constructorimpl2 = i6;
        }
        IndirectTouchInputModifierNode indirectTouchInputModifierNode6 = indirectTouchInputModifierNode4;
        int i15 = iM5794constructorimpl2;
        if (arrayList != null) {
            List list = arrayList;
            int size = list.size() - 1;
            if (size >= 0) {
                do {
                    int i16 = size;
                    size--;
                    if (((IndirectTouchInputModifierNode) list.get(i16)).onPreIndirectTouchEvent(event)) {
                        return true;
                    }
                } while (size >= 0);
            }
        }
        Modifier.Node node15 = indirectTouchInputModifierNode6.getNode();
        int i17 = 0;
        MutableVector mutableVector7 = null;
        Modifier.Node nodePop3 = node15;
        while (nodePop3 != null) {
            if (nodePop3 instanceof IndirectTouchInputModifierNode) {
                if (((IndirectTouchInputModifierNode) nodePop3).onPreIndirectTouchEvent(event)) {
                    return true;
                }
                node3 = node15;
                i4 = i17;
            } else if (((nodePop3.getKindSet() & i15) != 0) && (nodePop3 instanceof DelegatingNode)) {
                int i18 = 0;
                Modifier.Node delegate3 = ((DelegatingNode) nodePop3).getDelegate();
                while (delegate3 != null) {
                    Modifier.Node node16 = delegate3;
                    if ((node16.getKindSet() & i15) != 0) {
                        i18++;
                        if (i18 == 1) {
                            nodePop3 = node16;
                            node4 = node15;
                            i5 = i17;
                        } else {
                            if (mutableVector7 == null) {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node4 = node15;
                                i5 = i17;
                                mutableVector2 = mutableVector7;
                            }
                            mutableVector7 = mutableVector2;
                            Modifier.Node node17 = nodePop3;
                            if (node17 != null) {
                                if (mutableVector7 != null) {
                                    mutableVector7.add(node17);
                                }
                                nodePop3 = null;
                            }
                            if (mutableVector7 != null) {
                                mutableVector7.add(node16);
                            }
                        }
                    } else {
                        node4 = node15;
                        i5 = i17;
                    }
                    delegate3 = delegate3.getChild();
                    node15 = node4;
                    i17 = i5;
                }
                node3 = node15;
                i4 = i17;
                MutableVector mutableVector8 = mutableVector7;
                if (i18 == 1) {
                    node15 = node3;
                    i17 = i4;
                    mutableVector7 = mutableVector8;
                } else {
                    mutableVector7 = mutableVector8;
                }
            } else {
                node3 = node15;
                i4 = i17;
            }
            nodePop3 = DelegatableNodeKt.pop(mutableVector7);
            node15 = node3;
            i17 = i4;
        }
        if (onFocusedItem.invoke().booleanValue()) {
            return true;
        }
        Modifier.Node node18 = indirectTouchInputModifierNode6.getNode();
        int i19 = 0;
        MutableVector mutableVector9 = null;
        Modifier.Node nodePop4 = node18;
        while (nodePop4 != null) {
            if (nodePop4 instanceof IndirectTouchInputModifierNode) {
                if (((IndirectTouchInputModifierNode) nodePop4).onIndirectTouchEvent(event)) {
                    return true;
                }
                node = node18;
                i2 = i19;
            } else if (((nodePop4.getKindSet() & i15) != 0) && (nodePop4 instanceof DelegatingNode)) {
                int i20 = 0;
                Modifier.Node delegate4 = ((DelegatingNode) nodePop4).getDelegate();
                while (delegate4 != null) {
                    Modifier.Node node19 = delegate4;
                    if ((node19.getKindSet() & i15) != 0) {
                        i20++;
                        if (i20 == 1) {
                            nodePop4 = node19;
                            node2 = node18;
                            i3 = i19;
                        } else {
                            if (mutableVector9 == null) {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                            } else {
                                node2 = node18;
                                i3 = i19;
                                mutableVector = mutableVector9;
                            }
                            mutableVector9 = mutableVector;
                            Modifier.Node node20 = nodePop4;
                            if (node20 != null) {
                                if (mutableVector9 != null) {
                                    mutableVector9.add(node20);
                                }
                                nodePop4 = null;
                            }
                            if (mutableVector9 != null) {
                                mutableVector9.add(node19);
                            }
                        }
                    } else {
                        node2 = node18;
                        i3 = i19;
                    }
                    delegate4 = delegate4.getChild();
                    node18 = node2;
                    i19 = i3;
                }
                node = node18;
                i2 = i19;
                MutableVector mutableVector10 = mutableVector9;
                if (i20 == 1) {
                    node18 = node;
                    i19 = i2;
                    mutableVector9 = mutableVector10;
                } else {
                    mutableVector9 = mutableVector10;
                }
            } else {
                node = node18;
                i2 = i19;
            }
            nodePop4 = DelegatableNodeKt.pop(mutableVector9);
            node18 = node;
            i19 = i2;
        }
        if (arrayList == null) {
            return false;
        }
        List list2 = arrayList;
        int size2 = list2.size();
        for (int i21 = 0; i21 < size2; i21++) {
            if (((IndirectTouchInputModifierNode) list2.get(i21)).onIndirectTouchEvent(event)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(FocusTargetNode node) {
        this.focusInvalidationManager.scheduleInvalidation(node);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidation(FocusEventModifierNode node) {
        this.focusInvalidationManager.scheduleInvalidation(node);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void scheduleInvalidationForOwner() {
        this.focusInvalidationManager.scheduleInvalidation();
    }

    /* renamed from: traverseAncestorsIncludingSelf-QFhIj7k, reason: not valid java name */
    private final /* synthetic */ <T extends DelegatableNode> void m3742traverseAncestorsIncludingSelfQFhIj7k(DelegatableNode $this$traverseAncestorsIncludingSelf_u2dQFhIj7k, int type, Function1<? super T, Unit> function1, Function0<Unit> function0, Function1<? super T, Unit> function12) {
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv;
        int i;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv2;
        int i2;
        List ancestors;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv3;
        List ancestors2;
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv4;
        int size;
        int i3;
        DelegatableNode $this$ancestors_u2d64DMado$iv;
        int i4;
        NodeChain nodes;
        int i5;
        DelegatableNode $this$ancestors_u2d64DMado$iv2;
        int i6;
        DelegatableNode $this$ancestors_u2d64DMado$iv3;
        int i7;
        int i8;
        Object result$iv;
        int count$iv$iv$iv;
        Function1<? super T, Unit> function13 = function1;
        int count$iv$iv$iv2 = 0;
        DelegatableNode $this$ancestors_u2d64DMado$iv4 = $this$traverseAncestorsIncludingSelf_u2dQFhIj7k;
        int i9 = 0;
        Object result$iv2 = null;
        boolean value$iv$iv$iv$iv = $this$ancestors_u2d64DMado$iv4.getNode().getIsAttached();
        if (!value$iv$iv$iv$iv) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node$iv$iv$iv = $this$ancestors_u2d64DMado$iv4.getNode().getParent();
        LayoutNode layout$iv$iv$iv = DelegatableNodeKt.requireLayoutNode($this$ancestors_u2d64DMado$iv4);
        while (layout$iv$iv$iv != null) {
            Modifier.Node head$iv$iv$iv = layout$iv$iv$iv.getNodes().getHead();
            if ((head$iv$iv$iv.getAggregateChildKindSet() & type) != 0) {
                while (node$iv$iv$iv != null) {
                    if ((node$iv$iv$iv.getKindSet() & type) != 0) {
                        Modifier.Node it$iv$iv = node$iv$iv$iv;
                        Object stack$iv$iv$iv = null;
                        Modifier.Node this_$iv$iv$iv$iv = it$iv$iv;
                        while (this_$iv$iv$iv$iv != null) {
                            int i10 = count$iv$iv$iv2;
                            Intrinsics.reifiedOperationMarker(3, "T");
                            if (this_$iv$iv$iv$iv instanceof Object) {
                                Modifier.Node node = this_$iv$iv$iv$iv;
                                if (result$iv2 == null) {
                                    Object result$iv3 = new ArrayList();
                                    result$iv2 = (List) result$iv3;
                                }
                                $this$ancestors_u2d64DMado$iv3 = $this$ancestors_u2d64DMado$iv4;
                                ((List) result$iv2).add(node);
                                i7 = i9;
                            } else {
                                $this$ancestors_u2d64DMado$iv3 = $this$ancestors_u2d64DMado$iv4;
                                if (((this_$iv$iv$iv$iv.getKindSet() & type) != 0) && (this_$iv$iv$iv$iv instanceof DelegatingNode)) {
                                    int count$iv$iv$iv3 = 0;
                                    DelegatingNode this_$iv$iv$iv$iv2 = (DelegatingNode) this_$iv$iv$iv$iv;
                                    Modifier.Node node$iv$iv$iv$iv = this_$iv$iv$iv$iv2.getDelegate();
                                    while (node$iv$iv$iv$iv != null) {
                                        DelegatingNode this_$iv$iv$iv$iv3 = this_$iv$iv$iv$iv2;
                                        Modifier.Node next$iv$iv$iv = node$iv$iv$iv$iv;
                                        if ((next$iv$iv$iv.getKindSet() & type) != 0) {
                                            count$iv$iv$iv3++;
                                            i8 = i9;
                                            if (count$iv$iv$iv3 == 1) {
                                                this_$iv$iv$iv$iv = next$iv$iv$iv;
                                                result$iv = result$iv2;
                                            } else {
                                                Object mutableVector = (MutableVector) stack$iv$iv$iv;
                                                if (mutableVector == null) {
                                                    count$iv$iv$iv = count$iv$iv$iv3;
                                                    result$iv = result$iv2;
                                                    mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                                } else {
                                                    count$iv$iv$iv = count$iv$iv$iv3;
                                                    result$iv = result$iv2;
                                                }
                                                stack$iv$iv$iv = mutableVector;
                                                Modifier.Node theNode$iv$iv$iv = this_$iv$iv$iv$iv;
                                                if (theNode$iv$iv$iv != null) {
                                                    MutableVector mutableVector2 = (MutableVector) stack$iv$iv$iv;
                                                    if (mutableVector2 != null) {
                                                        mutableVector2.add(theNode$iv$iv$iv);
                                                    }
                                                    this_$iv$iv$iv$iv = null;
                                                }
                                                MutableVector mutableVector3 = (MutableVector) stack$iv$iv$iv;
                                                if (mutableVector3 != null) {
                                                    mutableVector3.add(next$iv$iv$iv);
                                                }
                                                count$iv$iv$iv3 = count$iv$iv$iv;
                                            }
                                        } else {
                                            i8 = i9;
                                            result$iv = result$iv2;
                                        }
                                        node$iv$iv$iv$iv = node$iv$iv$iv$iv.getChild();
                                        this_$iv$iv$iv$iv2 = this_$iv$iv$iv$iv3;
                                        i9 = i8;
                                        result$iv2 = result$iv;
                                    }
                                    i7 = i9;
                                    Object result$iv4 = result$iv2;
                                    if (count$iv$iv$iv3 == 1) {
                                        count$iv$iv$iv2 = i10;
                                        $this$ancestors_u2d64DMado$iv4 = $this$ancestors_u2d64DMado$iv3;
                                        i9 = i7;
                                        result$iv2 = result$iv4;
                                    } else {
                                        result$iv2 = result$iv4;
                                    }
                                } else {
                                    i7 = i9;
                                    result$iv2 = result$iv2;
                                }
                            }
                            this_$iv$iv$iv$iv = DelegatableNodeKt.pop((MutableVector) stack$iv$iv$iv);
                            count$iv$iv$iv2 = i10;
                            $this$ancestors_u2d64DMado$iv4 = $this$ancestors_u2d64DMado$iv3;
                            i9 = i7;
                        }
                        i5 = count$iv$iv$iv2;
                        $this$ancestors_u2d64DMado$iv2 = $this$ancestors_u2d64DMado$iv4;
                        i6 = i9;
                    } else {
                        i5 = count$iv$iv$iv2;
                        $this$ancestors_u2d64DMado$iv2 = $this$ancestors_u2d64DMado$iv4;
                        i6 = i9;
                    }
                    node$iv$iv$iv = node$iv$iv$iv.getParent();
                    count$iv$iv$iv2 = i5;
                    $this$ancestors_u2d64DMado$iv4 = $this$ancestors_u2d64DMado$iv2;
                    i9 = i6;
                }
                i3 = count$iv$iv$iv2;
                $this$ancestors_u2d64DMado$iv = $this$ancestors_u2d64DMado$iv4;
                i4 = i9;
            } else {
                i3 = count$iv$iv$iv2;
                $this$ancestors_u2d64DMado$iv = $this$ancestors_u2d64DMado$iv4;
                i4 = i9;
            }
            layout$iv$iv$iv = layout$iv$iv$iv.getParent$ui_release();
            node$iv$iv$iv = (layout$iv$iv$iv == null || (nodes = layout$iv$iv$iv.getNodes()) == null) ? null : nodes.getTail();
            count$iv$iv$iv2 = i3;
            $this$ancestors_u2d64DMado$iv4 = $this$ancestors_u2d64DMado$iv;
            i9 = i4;
        }
        List ancestors3 = (List) result$iv2;
        if (ancestors3 != null && ancestors3.size() - 1 >= 0) {
            do {
                int index$iv = size;
                size--;
                Object item$iv = ancestors3.get(index$iv);
                function13.invoke(item$iv);
            } while (size >= 0);
        }
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv5 = $this$traverseAncestorsIncludingSelf_u2dQFhIj7k.getNode();
        Object stack$iv = null;
        Modifier.Node node$iv = $this$dispatchForKind_u2d6rFNWt0$iv5;
        while (node$iv != null) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (node$iv instanceof Object) {
                function13.invoke(node$iv);
                ancestors = ancestors3;
                $this$dispatchForKind_u2d6rFNWt0$iv3 = $this$dispatchForKind_u2d6rFNWt0$iv5;
            } else {
                Modifier.Node this_$iv$iv = node$iv;
                if (((this_$iv$iv.getKindSet() & type) != 0) && (node$iv instanceof DelegatingNode)) {
                    int count$iv = 0;
                    DelegatingNode this_$iv$iv2 = (DelegatingNode) node$iv;
                    Modifier.Node node$iv$iv = this_$iv$iv2.getDelegate();
                    while (node$iv$iv != null) {
                        Modifier.Node next$iv = node$iv$iv;
                        if ((next$iv.getKindSet() & type) != 0) {
                            count$iv++;
                            if (count$iv == 1) {
                                node$iv = next$iv;
                                ancestors2 = ancestors3;
                                $this$dispatchForKind_u2d6rFNWt0$iv4 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                            } else {
                                Object obj = (MutableVector) stack$iv;
                                if (obj == null) {
                                    ancestors2 = ancestors3;
                                    $this$dispatchForKind_u2d6rFNWt0$iv4 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                                    Object mutableVector4 = new MutableVector(new Modifier.Node[16], 0);
                                    obj = mutableVector4;
                                } else {
                                    ancestors2 = ancestors3;
                                    $this$dispatchForKind_u2d6rFNWt0$iv4 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                                }
                                stack$iv = obj;
                                Modifier.Node theNode$iv = node$iv;
                                if (theNode$iv != null) {
                                    MutableVector mutableVector5 = (MutableVector) stack$iv;
                                    if (mutableVector5 != null) {
                                        mutableVector5.add(theNode$iv);
                                    }
                                    node$iv = null;
                                }
                                MutableVector mutableVector6 = (MutableVector) stack$iv;
                                if (mutableVector6 != null) {
                                    mutableVector6.add(next$iv);
                                }
                            }
                        } else {
                            ancestors2 = ancestors3;
                            $this$dispatchForKind_u2d6rFNWt0$iv4 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                        }
                        node$iv$iv = node$iv$iv.getChild();
                        ancestors3 = ancestors2;
                        $this$dispatchForKind_u2d6rFNWt0$iv5 = $this$dispatchForKind_u2d6rFNWt0$iv4;
                    }
                    ancestors = ancestors3;
                    $this$dispatchForKind_u2d6rFNWt0$iv3 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                    if (count$iv == 1) {
                        function13 = function1;
                        ancestors3 = ancestors;
                        $this$dispatchForKind_u2d6rFNWt0$iv5 = $this$dispatchForKind_u2d6rFNWt0$iv3;
                    }
                } else {
                    ancestors = ancestors3;
                    $this$dispatchForKind_u2d6rFNWt0$iv3 = $this$dispatchForKind_u2d6rFNWt0$iv5;
                }
            }
            node$iv = DelegatableNodeKt.pop((MutableVector) stack$iv);
            function13 = function1;
            ancestors3 = ancestors;
            $this$dispatchForKind_u2d6rFNWt0$iv5 = $this$dispatchForKind_u2d6rFNWt0$iv3;
        }
        List ancestors4 = ancestors3;
        function0.invoke();
        Modifier.Node $this$dispatchForKind_u2d6rFNWt0$iv6 = $this$traverseAncestorsIncludingSelf_u2dQFhIj7k.getNode();
        int i11 = 0;
        Object stack$iv2 = null;
        Modifier.Node node$iv2 = $this$dispatchForKind_u2d6rFNWt0$iv6;
        while (node$iv2 != null) {
            Intrinsics.reifiedOperationMarker(3, "T");
            if (node$iv2 instanceof Object) {
                function12.invoke(node$iv2);
                $this$dispatchForKind_u2d6rFNWt0$iv = $this$dispatchForKind_u2d6rFNWt0$iv6;
                i = i11;
            } else {
                Modifier.Node this_$iv$iv3 = node$iv2;
                if (((this_$iv$iv3.getKindSet() & type) != 0) && (node$iv2 instanceof DelegatingNode)) {
                    int count$iv2 = 0;
                    DelegatingNode this_$iv$iv4 = (DelegatingNode) node$iv2;
                    Modifier.Node node$iv$iv2 = this_$iv$iv4.getDelegate();
                    while (node$iv$iv2 != null) {
                        Modifier.Node next$iv2 = node$iv$iv2;
                        if ((next$iv2.getKindSet() & type) != 0) {
                            count$iv2++;
                            if (count$iv2 == 1) {
                                node$iv2 = next$iv2;
                                $this$dispatchForKind_u2d6rFNWt0$iv2 = $this$dispatchForKind_u2d6rFNWt0$iv6;
                                i2 = i11;
                            } else {
                                Object obj2 = (MutableVector) stack$iv2;
                                if (obj2 == null) {
                                    $this$dispatchForKind_u2d6rFNWt0$iv2 = $this$dispatchForKind_u2d6rFNWt0$iv6;
                                    i2 = i11;
                                    Object mutableVector7 = new MutableVector(new Modifier.Node[16], 0);
                                    obj2 = mutableVector7;
                                } else {
                                    $this$dispatchForKind_u2d6rFNWt0$iv2 = $this$dispatchForKind_u2d6rFNWt0$iv6;
                                    i2 = i11;
                                }
                                stack$iv2 = obj2;
                                Modifier.Node theNode$iv2 = node$iv2;
                                if (theNode$iv2 != null) {
                                    MutableVector mutableVector8 = (MutableVector) stack$iv2;
                                    if (mutableVector8 != null) {
                                        mutableVector8.add(theNode$iv2);
                                    }
                                    node$iv2 = null;
                                }
                                MutableVector mutableVector9 = (MutableVector) stack$iv2;
                                if (mutableVector9 != null) {
                                    mutableVector9.add(next$iv2);
                                }
                            }
                        } else {
                            $this$dispatchForKind_u2d6rFNWt0$iv2 = $this$dispatchForKind_u2d6rFNWt0$iv6;
                            i2 = i11;
                        }
                        node$iv$iv2 = node$iv$iv2.getChild();
                        $this$dispatchForKind_u2d6rFNWt0$iv6 = $this$dispatchForKind_u2d6rFNWt0$iv2;
                        i11 = i2;
                    }
                    $this$dispatchForKind_u2d6rFNWt0$iv = $this$dispatchForKind_u2d6rFNWt0$iv6;
                    i = i11;
                    if (count$iv2 == 1) {
                        $this$dispatchForKind_u2d6rFNWt0$iv6 = $this$dispatchForKind_u2d6rFNWt0$iv;
                        i11 = i;
                    }
                } else {
                    $this$dispatchForKind_u2d6rFNWt0$iv = $this$dispatchForKind_u2d6rFNWt0$iv6;
                    i = i11;
                }
            }
            node$iv2 = DelegatableNodeKt.pop((MutableVector) stack$iv2);
            $this$dispatchForKind_u2d6rFNWt0$iv6 = $this$dispatchForKind_u2d6rFNWt0$iv;
            i11 = i;
        }
        if (ancestors4 != null) {
            int size2 = ancestors4.size();
            for (int index$iv2 = 0; index$iv2 < size2; index$iv2++) {
                Object item$iv2 = ancestors4.get(index$iv2);
                function12.invoke(item$iv2);
            }
        }
    }

    /* renamed from: nearestAncestorIncludingSelf-64DMado, reason: not valid java name */
    private final /* synthetic */ <T> T m3741nearestAncestorIncludingSelf64DMado(DelegatableNode delegatableNode, int i) {
        int i2;
        boolean z;
        DelegatableNode delegatableNode2;
        int i3;
        int i4;
        Modifier.Node node;
        NodeChain nodes;
        int i5;
        boolean z2;
        DelegatableNode delegatableNode3;
        int i6;
        int i7;
        DelegatableNode delegatableNode4;
        int i8;
        int i9;
        DelegatableNode delegatableNode5;
        int i10;
        int i11;
        int i12;
        int i13 = 0;
        boolean z3 = true;
        DelegatableNode delegatableNode6 = delegatableNode;
        int i14 = 0;
        int i15 = i;
        if (!delegatableNode6.getNode().getIsAttached()) {
            InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
        }
        Modifier.Node node2 = delegatableNode6.getNode();
        LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(delegatableNode6);
        while (layoutNodeRequireLayoutNode != null) {
            if ((layoutNodeRequireLayoutNode.getNodes().getHead().getAggregateChildKindSet() & i15) != 0) {
                while (node2 != null) {
                    if ((node2.getKindSet() & i15) != 0) {
                        Object obj = null;
                        Modifier.Node nodePop = node2;
                        while (nodePop != null) {
                            int i16 = i13;
                            boolean z4 = z3;
                            Intrinsics.reifiedOperationMarker(3, "T");
                            if (nodePop instanceof Object) {
                                return (T) nodePop;
                            }
                            if (((nodePop.getKindSet() & i) != 0 ? 1 : 0) == 0 || !(nodePop instanceof DelegatingNode)) {
                                delegatableNode4 = delegatableNode6;
                                i8 = i14;
                                i9 = i15;
                                nodePop = DelegatableNodeKt.pop((MutableVector) obj);
                                i13 = i16;
                                z3 = z4;
                                delegatableNode6 = delegatableNode4;
                                i14 = i8;
                                i15 = i9;
                            } else {
                                int i17 = 0;
                                Modifier.Node delegate = ((DelegatingNode) nodePop).getDelegate();
                                while (delegate != null) {
                                    Modifier.Node node3 = delegate;
                                    if ((node3.getKindSet() & i) != 0) {
                                        i17++;
                                        delegatableNode5 = delegatableNode6;
                                        if (i17 == 1) {
                                            nodePop = node3;
                                            i10 = i14;
                                            i11 = i15;
                                        } else {
                                            MutableVector mutableVector = (MutableVector) obj;
                                            if (mutableVector == null) {
                                                i12 = i17;
                                                i10 = i14;
                                                i11 = i15;
                                                mutableVector = new MutableVector(new Modifier.Node[16], 0);
                                            } else {
                                                i12 = i17;
                                                i10 = i14;
                                                i11 = i15;
                                            }
                                            obj = mutableVector;
                                            Modifier.Node node4 = nodePop;
                                            if (node4 != null) {
                                                MutableVector mutableVector2 = (MutableVector) obj;
                                                if (mutableVector2 != null) {
                                                    mutableVector2.add(node4);
                                                }
                                                nodePop = null;
                                            }
                                            MutableVector mutableVector3 = (MutableVector) obj;
                                            if (mutableVector3 != null) {
                                                mutableVector3.add(node3);
                                            }
                                            i17 = i12;
                                        }
                                    } else {
                                        delegatableNode5 = delegatableNode6;
                                        i10 = i14;
                                        i11 = i15;
                                    }
                                    delegate = delegate.getChild();
                                    delegatableNode6 = delegatableNode5;
                                    i14 = i10;
                                    i15 = i11;
                                }
                                delegatableNode4 = delegatableNode6;
                                i8 = i14;
                                i9 = i15;
                                if (i17 == 1) {
                                    i13 = i16;
                                    z3 = z4;
                                    delegatableNode6 = delegatableNode4;
                                    i14 = i8;
                                    i15 = i9;
                                } else {
                                    nodePop = DelegatableNodeKt.pop((MutableVector) obj);
                                    i13 = i16;
                                    z3 = z4;
                                    delegatableNode6 = delegatableNode4;
                                    i14 = i8;
                                    i15 = i9;
                                }
                            }
                        }
                        i5 = i13;
                        z2 = z3;
                        delegatableNode3 = delegatableNode6;
                        i6 = i14;
                        i7 = i15;
                    } else {
                        i5 = i13;
                        z2 = z3;
                        delegatableNode3 = delegatableNode6;
                        i6 = i14;
                        i7 = i15;
                    }
                    node2 = node2.getParent();
                    i13 = i5;
                    z3 = z2;
                    delegatableNode6 = delegatableNode3;
                    i14 = i6;
                    i15 = i7;
                }
                i2 = i13;
                z = z3;
                delegatableNode2 = delegatableNode6;
                i3 = i14;
                i4 = i15;
                node = null;
            } else {
                i2 = i13;
                z = z3;
                delegatableNode2 = delegatableNode6;
                i3 = i14;
                i4 = i15;
                node = null;
            }
            layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
            node2 = (layoutNodeRequireLayoutNode == null || (nodes = layoutNodeRequireLayoutNode.getNodes()) == null) ? node : nodes.getTail();
            i13 = i2;
            z3 = z;
            delegatableNode6 = delegatableNode2;
            i14 = i3;
            i15 = i4;
        }
        return null;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public Rect getFocusRect() {
        FocusTargetNode focusTargetNodeFindFocusTargetNode = findFocusTargetNode();
        if (focusTargetNodeFindFocusTargetNode != null) {
            return FocusTraversalKt.focusRect(focusTargetNodeFindFocusTargetNode);
        }
        return null;
    }

    private final FocusTargetNode findFocusTargetNode() {
        return FocusTraversalKt.findActiveFocusNode(this.rootFocusNode);
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public FocusState getRootState() {
        return this.rootFocusNode.getFocusState();
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public MutableObjectList<FocusListener> getListeners() {
        return this.listeners;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public FocusTargetNode getActiveFocusTargetNode() {
        return this.activeFocusTargetNode;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void setActiveFocusTargetNode(FocusTargetNode value) {
        FocusTargetNode previousValue = this.activeFocusTargetNode;
        this.activeFocusTargetNode = value;
        if (value == null || previousValue != value) {
            setFocusCaptured(false);
        }
        if (ComposeUiFlags.isSemanticAutofillEnabled) {
            ObjectList this_$iv = getListeners();
            Object[] content$iv = this_$iv.content;
            int i = this_$iv._size;
            for (int i$iv = 0; i$iv < i; i$iv++) {
                FocusListener it = (FocusListener) content$iv[i$iv];
                it.onFocusChanged(previousValue, value);
            }
        }
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    /* renamed from: isFocusCaptured, reason: from getter */
    public boolean getIsFocusCaptured() {
        return this.isFocusCaptured;
    }

    @Override // androidx.compose.ui.focus.FocusOwner
    public void setFocusCaptured(boolean value) {
        boolean value$iv = (value && getActiveFocusTargetNode() == null) ? false : true;
        if (!value$iv) {
            InlineClassHelperKt.throwIllegalArgumentException("Cannot capture focus when the active focus target node is unset");
        }
        this.isFocusCaptured = value;
    }

    private final Modifier.Node lastLocalKeyInputNode(DelegatableNode $this$lastLocalKeyInputNode) {
        Modifier.Node node = null;
        int mask$iv = NodeKind.m5794constructorimpl(1024) | NodeKind.m5794constructorimpl(8192);
        boolean value$iv$iv$iv = $this$lastLocalKeyInputNode.getNode().getIsAttached();
        if (!value$iv$iv$iv) {
            InlineClassHelperKt.throwIllegalStateException("visitLocalDescendants called on an unattached node");
        }
        Modifier.Node self$iv$iv = $this$lastLocalKeyInputNode.getNode();
        if ((self$iv$iv.getAggregateChildKindSet() & mask$iv) != 0) {
            for (Modifier.Node next$iv$iv = self$iv$iv.getChild(); next$iv$iv != null; next$iv$iv = next$iv$iv.getChild()) {
                if ((next$iv$iv.getKindSet() & mask$iv) != 0) {
                    Modifier.Node modifierNode = next$iv$iv;
                    if ((modifierNode.getKindSet() & NodeKind.m5794constructorimpl(1024)) != 0) {
                        return node;
                    }
                    node = modifierNode;
                }
            }
        }
        return node;
    }

    /* renamed from: validateKeyEvent-ZmokQxo, reason: not valid java name */
    private final boolean m3743validateKeyEventZmokQxo(KeyEvent keyEvent) {
        long keyCode = KeyEvent_androidKt.m5230getKeyZmokQxo(keyEvent);
        int iM5231getTypeZmokQxo = KeyEvent_androidKt.m5231getTypeZmokQxo(keyEvent);
        if (KeyEventType.m5223equalsimpl0(iM5231getTypeZmokQxo, KeyEventType.INSTANCE.m5227getKeyDownCS__XNY())) {
            MutableLongSet it = this.keysCurrentlyDown;
            if (it == null) {
                it = new MutableLongSet(3);
                this.keysCurrentlyDown = it;
            }
            it.plusAssign(keyCode);
        } else if (KeyEventType.m5223equalsimpl0(iM5231getTypeZmokQxo, KeyEventType.INSTANCE.m5228getKeyUpCS__XNY())) {
            MutableLongSet mutableLongSet = this.keysCurrentlyDown;
            if (!(mutableLongSet != null && mutableLongSet.contains(keyCode))) {
                return false;
            }
            MutableLongSet mutableLongSet2 = this.keysCurrentlyDown;
            if (mutableLongSet2 != null) {
                mutableLongSet2.remove(keyCode);
            }
        }
        return true;
    }
}
