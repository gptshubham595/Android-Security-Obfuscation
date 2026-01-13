package d1;

import androidx.compose.ui.layout.l;
import androidx.compose.ui.platform.b3;
import androidx.compose.ui.platform.f3;
import androidx.compose.ui.platform.u2;
import androidx.compose.ui.platform.w2;
import q1.h;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface k1 extends x0.g0 {

    /* renamed from: e, reason: collision with root package name */
    public static final a f1697e = a.f1698a;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f1698a = new a();

        /* renamed from: b, reason: collision with root package name */
        private static boolean f1699b;

        private a() {
        }

        public final boolean a() {
            return f1699b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public interface b {
        void d();
    }

    static /* synthetic */ void D(k1 k1Var, g0 g0Var, boolean z4, boolean z5, boolean z6, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestMeasure");
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        if ((i5 & 8) != 0) {
            z6 = true;
        }
        k1Var.k(g0Var, z4, z5, z6);
    }

    static /* synthetic */ void E(k1 k1Var, g0 g0Var, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: forceMeasureTheSubtree");
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        k1Var.m(g0Var, z4);
    }

    static /* synthetic */ void F(k1 k1Var, g0 g0Var, boolean z4, boolean z5, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onRequestRelayout");
        }
        if ((i5 & 2) != 0) {
            z4 = false;
        }
        if ((i5 & 4) != 0) {
            z5 = false;
        }
        k1Var.A(g0Var, z4, z5);
    }

    static /* synthetic */ void J(k1 k1Var, boolean z4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: measureAndLayout");
        }
        if ((i5 & 1) != 0) {
            z4 = true;
        }
        k1Var.c(z4);
    }

    static /* synthetic */ j1 j(k1 k1Var, u3.p pVar, u3.a aVar, s0.c cVar, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLayer");
        }
        if ((i5 & 4) != 0) {
            cVar = null;
        }
        return k1Var.o(pVar, aVar, cVar);
    }

    void A(g0 g0Var, boolean z4, boolean z5);

    void B(g0 g0Var);

    void G(g0 g0Var);

    void I(g0 g0Var);

    void c(boolean z4);

    androidx.compose.ui.platform.i getAccessibilityManager();

    j0.k getAutofill();

    j0.g0 getAutofillManager();

    j0.h0 getAutofillTree();

    androidx.compose.ui.platform.l1 getClipboard();

    androidx.compose.ui.platform.m1 getClipboardManager();

    m3.g getCoroutineContext();

    y1.d getDensity();

    l0.c getDragAndDropManager();

    n0.j getFocusOwner();

    h.b getFontFamilyResolver();

    q1.g getFontLoader();

    p0.d1 getGraphicsContext();

    t0.a getHapticFeedBack();

    u0.b getInputModeManager();

    y1.s getLayoutDirection();

    i1 getOutOfFrameExecutor();

    l.a getPlacementScope();

    x0.t getPointerIconService();

    l1.b getRectManager();

    g0 getRoot();

    k1.u getSemanticsOwner();

    i0 getSharedDrawScope();

    boolean getShowLayoutBounds();

    m1 getSnapshotObserver();

    u2 getSoftwareKeyboardController();

    r1.i0 getTextInputService();

    w2 getTextToolbar();

    b3 getViewConfiguration();

    f3 getWindowInfo();

    void h(g0 g0Var);

    void k(g0 g0Var, boolean z4, boolean z5, boolean z6);

    void l(u3.a aVar);

    void m(g0 g0Var, boolean z4);

    j1 o(u3.p pVar, u3.a aVar, s0.c cVar);

    void p(g0 g0Var);

    long r(long j5);

    void s();

    void setShowLayoutBounds(boolean z4);

    void t();

    void v(g0 g0Var, int i5);

    void w(g0 g0Var);

    void x(g0 g0Var, int i5);

    void y(float f5);
}
