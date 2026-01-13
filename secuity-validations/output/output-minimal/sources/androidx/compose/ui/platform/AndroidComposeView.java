package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.b;
import androidx.compose.ui.layout.l;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import d1.g0;
import d1.s1;
import i0.k;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import o0.f;
import q1.h;
import u0.a;
import v.k4;
import v.n4;
import v.t4;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements d1.k1, n0.q, d3, x0.e, androidx.lifecycle.e, d1.i1 {

    /* renamed from: d1, reason: collision with root package name */
    private static Class f464d1;

    /* renamed from: e1, reason: collision with root package name */
    private static Method f465e1;

    /* renamed from: f1, reason: collision with root package name */
    private static Method f466f1;

    /* renamed from: h1, reason: collision with root package name */
    private static Runnable f468h1;
    private final i0.k A;
    private final r1.j0 A0;
    private final i0.k B;
    private final r1.i0 B0;
    private final p0.r0 C;
    private final AtomicReference C0;
    private final b3 D;
    private final u2 D0;
    private final androidx.compose.ui.layout.f E;
    private final q1.g E0;
    private final d1.g0 F;
    private final v.v1 F0;
    private final i.d0 G;
    private int G0;
    private final l1.b H;
    private final v.v1 H0;
    private final d1.s1 I;
    private final t0.a I0;
    private final k1.u J;
    private final u0.c J0;
    private final x K;
    private final c1.f K0;
    private k0.b L;
    private final w2 L0;
    private final androidx.compose.ui.platform.j M;
    private MotionEvent M0;
    private final p0.d1 N;
    private long N0;
    private final j0.h0 O;
    private final e3 O0;
    private final List P;
    private final i.j0 P0;
    private List Q;
    private float Q0;
    private boolean R;
    private float R0;
    private boolean S;
    private final s S0;
    private final x0.f T;
    private final Runnable T0;
    private final x0.a0 U;
    private boolean U0;
    private u3.l V;
    private final u3.a V0;
    private final j0.d W;
    private final h1 W0;
    private boolean X0;
    private final j1.k Y0;
    private View Z0;

    /* renamed from: a0, reason: collision with root package name */
    private final j0.f f469a0;

    /* renamed from: a1, reason: collision with root package name */
    private final x0.t f470a1;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f471b0;

    /* renamed from: c0, reason: collision with root package name */
    private final androidx.compose.ui.platform.l f472c0;

    /* renamed from: d0, reason: collision with root package name */
    private final androidx.compose.ui.platform.k f473d0;

    /* renamed from: e0, reason: collision with root package name */
    private final d1.m1 f474e0;

    /* renamed from: f0, reason: collision with root package name */
    private boolean f475f0;

    /* renamed from: g0, reason: collision with root package name */
    private v0 f476g0;

    /* renamed from: h0, reason: collision with root package name */
    private v1 f477h0;

    /* renamed from: i0, reason: collision with root package name */
    private y1.b f478i0;

    /* renamed from: j0, reason: collision with root package name */
    private boolean f479j0;

    /* renamed from: k0, reason: collision with root package name */
    private final d1.s0 f480k0;

    /* renamed from: l0, reason: collision with root package name */
    private long f481l0;

    /* renamed from: m, reason: collision with root package name */
    private long f482m;

    /* renamed from: m0, reason: collision with root package name */
    private final int[] f483m0;

    /* renamed from: n, reason: collision with root package name */
    private boolean f484n;

    /* renamed from: n0, reason: collision with root package name */
    private final float[] f485n0;

    /* renamed from: o, reason: collision with root package name */
    private final d1.i0 f486o;

    /* renamed from: o0, reason: collision with root package name */
    private final float[] f487o0;

    /* renamed from: p, reason: collision with root package name */
    private final v.v1 f488p;

    /* renamed from: p0, reason: collision with root package name */
    private final float[] f489p0;

    /* renamed from: q, reason: collision with root package name */
    private View f490q;

    /* renamed from: q0, reason: collision with root package name */
    private long f491q0;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f492r;

    /* renamed from: r0, reason: collision with root package name */
    private boolean f493r0;

    /* renamed from: s, reason: collision with root package name */
    private final k1.c f494s;

    /* renamed from: s0, reason: collision with root package name */
    private long f495s0;

    /* renamed from: t, reason: collision with root package name */
    private final EmptySemanticsElement f496t;

    /* renamed from: t0, reason: collision with root package name */
    private boolean f497t0;

    /* renamed from: u, reason: collision with root package name */
    private final AndroidComposeView$bringIntoViewNode$1 f498u;

    /* renamed from: u0, reason: collision with root package name */
    private final v.v1 f499u0;

    /* renamed from: v, reason: collision with root package name */
    private final n0.j f500v;

    /* renamed from: v0, reason: collision with root package name */
    private final t4 f501v0;

    /* renamed from: w, reason: collision with root package name */
    private m3.g f502w;

    /* renamed from: w0, reason: collision with root package name */
    private u3.l f503w0;

    /* renamed from: x, reason: collision with root package name */
    private final AndroidDragAndDropManager f504x;

    /* renamed from: x0, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalLayoutListener f505x0;

    /* renamed from: y, reason: collision with root package name */
    private final l2 f506y;

    /* renamed from: y0, reason: collision with root package name */
    private final ViewTreeObserver.OnScrollChangedListener f507y0;

    /* renamed from: z, reason: collision with root package name */
    private boolean f508z;

    /* renamed from: z0, reason: collision with root package name */
    private final ViewTreeObserver.OnTouchModeChangeListener f509z0;

    /* renamed from: b1, reason: collision with root package name */
    public static final a f462b1 = new a(null);

    /* renamed from: c1, reason: collision with root package name */
    public static final int f463c1 = 8;

    /* renamed from: g1, reason: collision with root package name */
    private static final i.j0 f467g1 = new i.j0(0, 1, null);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void e(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                if (AndroidComposeView.f468h1 == null) {
                    Runnable runnable = new Runnable() { // from class: androidx.compose.ui.platform.s
                        @Override // java.lang.Runnable
                        public final void run() {
                            AndroidComposeView.a.f();
                        }
                    };
                    AndroidComposeView.f468h1 = runnable;
                    StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                    try {
                        try {
                            if (AndroidComposeView.f464d1 == null) {
                                AndroidComposeView.f464d1 = Class.forName("android.os.SystemProperties");
                            }
                            if (AndroidComposeView.f466f1 == null) {
                                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                                Class cls = AndroidComposeView.f464d1;
                                AndroidComposeView.f466f1 = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                            }
                            Method method = AndroidComposeView.f466f1;
                            if (method != null) {
                                method.invoke(null, runnable);
                            }
                        } catch (Throwable unused) {
                            i3.x xVar = i3.x.f2830a;
                        }
                    } finally {
                        StrictMode.setVmPolicy(vmPolicy);
                    }
                }
                synchronized (AndroidComposeView.f467g1) {
                    AndroidComposeView.f467g1.k(androidComposeView);
                    i3.x xVar2 = i3.x.f2830a;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f() {
            synchronized (AndroidComposeView.f467g1) {
                try {
                    int i5 = 0;
                    if (Build.VERSION.SDK_INT < 30) {
                        i.j0 j0Var = AndroidComposeView.f467g1;
                        Object[] objArr = j0Var.f2643a;
                        int i6 = j0Var.f2644b;
                        while (i5 < i6) {
                            AndroidComposeView androidComposeView = (AndroidComposeView) objArr[i5];
                            boolean showLayoutBounds = androidComposeView.getShowLayoutBounds();
                            androidComposeView.setShowLayoutBounds(AndroidComposeView.f462b1.g());
                            if (showLayoutBounds != androidComposeView.getShowLayoutBounds()) {
                                androidComposeView.w0();
                            }
                            i5++;
                        }
                    } else {
                        i.j0 j0Var2 = AndroidComposeView.f467g1;
                        Object[] objArr2 = j0Var2.f2643a;
                        int i7 = j0Var2.f2644b;
                        while (i5 < i7) {
                            ((AndroidComposeView) objArr2[i5]).w0();
                            i5++;
                        }
                    }
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean g() {
            try {
                if (AndroidComposeView.f464d1 == null) {
                    AndroidComposeView.f464d1 = Class.forName("android.os.SystemProperties");
                }
                if (AndroidComposeView.f465e1 == null) {
                    Class cls = AndroidComposeView.f464d1;
                    AndroidComposeView.f465e1 = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.f465e1;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                return v3.n.a(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
            } catch (Exception unused) {
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void h(AndroidComposeView androidComposeView) {
            if (Build.VERSION.SDK_INT > 28) {
                synchronized (AndroidComposeView.f467g1) {
                    AndroidComposeView.f467g1.q(androidComposeView);
                    i3.x xVar = i3.x.f2830a;
                }
            }
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.o f510a;

        /* renamed from: b, reason: collision with root package name */
        private final a3.i f511b;

        public b(androidx.lifecycle.o oVar, a3.i iVar) {
            this.f510a = oVar;
            this.f511b = iVar;
        }

        public final androidx.lifecycle.o a() {
            return this.f510a;
        }

        public final a3.i b() {
            return this.f511b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends v3.o implements u3.l {
        c() {
            super(1);
        }

        public final Boolean c(int i5) {
            a.C0087a c0087a = u0.a.f5088b;
            return Boolean.valueOf(u0.a.f(i5, c0087a.b()) ? AndroidComposeView.this.isInTouchMode() : u0.a.f(i5, c0087a.a()) ? AndroidComposeView.this.isInTouchMode() ? AndroidComposeView.this.requestFocusFromTouch() : true : false);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            return c(((u0.a) obj).i());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class e extends v3.l implements u3.a {
        e(Object obj) {
            super(0, obj, m0.class, "getContentCaptureSessionCompat", "getContentCaptureSessionCompat(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", 1);
        }

        @Override // u3.a
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final g1.d a() {
            return m0.g((View) this.f5604n);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class f extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ MotionEvent f516o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(MotionEvent motionEvent) {
            super(0);
            this.f516o = motionEvent;
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchGenericMotionEvent(this.f516o));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ KeyEvent f518o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(KeyEvent keyEvent) {
            super(0);
            this.f518o = keyEvent;
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(this.f518o));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class h extends v3.l implements u3.q {
        h(Object obj) {
            super(3, obj, AndroidComposeView.class, "startDrag", "startDrag-12SF9DM(Landroidx/compose/ui/draganddrop/DragAndDropTransferData;JLkotlin/jvm/functions/Function1;)Z", 0);
        }

        @Override // u3.q
        public /* bridge */ /* synthetic */ Object e(Object obj, Object obj2, Object obj3) {
            e.b.a(obj);
            return o(null, ((o0.k) obj2).k(), (u3.l) obj3);
        }

        public final Boolean o(l0.g gVar, long j5, u3.l lVar) {
            return Boolean.valueOf(((AndroidComposeView) this.f5604n).U0(gVar, j5, lVar));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class i extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v3.z f519n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(v3.z zVar) {
            super(1);
            this.f519n = zVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(androidx.compose.ui.focus.j jVar) {
            this.f519n.f5627m = jVar;
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class j extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final j f520n = new j();

        j() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(androidx.compose.ui.focus.j jVar) {
            return Boolean.TRUE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class k extends v3.o implements u3.a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ MotionEvent f522o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(MotionEvent motionEvent) {
            super(0);
            this.f522o = motionEvent;
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean a() {
            return Boolean.valueOf(AndroidComposeView.super.dispatchGenericMotionEvent(this.f522o));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class l extends v3.o implements u3.l {

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class a extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.b f524n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(androidx.compose.ui.focus.b bVar) {
                super(1);
                this.f524n = bVar;
            }

            @Override // u3.l
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Boolean i(androidx.compose.ui.focus.j jVar) {
                return Boolean.valueOf(jVar.G1(this.f524n.o()));
            }
        }

        /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
        static final class b extends v3.o implements u3.l {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.focus.b f525n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.focus.b bVar) {
                super(1);
                this.f525n = bVar;
            }

            @Override // u3.l
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final Boolean i(androidx.compose.ui.focus.j jVar) {
                return Boolean.valueOf(jVar.G1(this.f525n.o()));
            }
        }

        l() {
            super(1);
        }

        public final Boolean c(KeyEvent keyEvent) {
            androidx.compose.ui.focus.b bVarE = androidx.compose.ui.focus.d.e(keyEvent);
            if (bVarE == null || !w0.c.e(w0.d.b(keyEvent), w0.c.f5840a.a())) {
                return Boolean.FALSE;
            }
            Integer numC = androidx.compose.ui.focus.d.c(bVarE.o());
            if (i0.g.f2731d && AndroidComposeView.this.hasFocus() && numC != null && AndroidComposeView.this.E0(bVarE.o())) {
                return Boolean.TRUE;
            }
            o0.g embeddedViewFocusRect = AndroidComposeView.this.getEmbeddedViewFocusRect();
            Boolean boolM = AndroidComposeView.this.getFocusOwner().m(bVarE.o(), embeddedViewFocusRect, new b(bVarE));
            if (boolM != null ? boolM.booleanValue() : true) {
                return Boolean.TRUE;
            }
            if (!androidx.compose.ui.focus.e.a(bVarE.o())) {
                return Boolean.FALSE;
            }
            if (numC != null) {
                View viewP0 = AndroidComposeView.this.p0(numC.intValue());
                if (v3.n.a(viewP0, AndroidComposeView.this)) {
                    viewP0 = null;
                }
                if (viewP0 != null) {
                    Rect rectA = embeddedViewFocusRect != null ? p0.q1.a(embeddedViewFocusRect) : null;
                    if (rectA == null) {
                        throw new IllegalStateException("Invalid rect");
                    }
                    View rootView = AndroidComposeView.this.getRootView();
                    v3.n.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) rootView;
                    viewGroup.offsetDescendantRectToMyCoords(AndroidComposeView.this, rectA);
                    viewGroup.offsetRectIntoDescendantCoords(viewP0, rectA);
                    if (androidx.compose.ui.focus.d.b(viewP0, numC, rectA)) {
                        return Boolean.TRUE;
                    }
                }
            }
            if (!AndroidComposeView.this.getFocusOwner().s(false, true, false, bVarE.o())) {
                return Boolean.TRUE;
            }
            Boolean boolM2 = AndroidComposeView.this.getFocusOwner().m(bVarE.o(), null, new a(bVarE));
            return Boolean.valueOf(boolM2 != null ? boolM2.booleanValue() : true);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            return c(((w0.b) obj).f());
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class m extends v3.o implements u3.a {
        m() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            return y1.q.b(c());
        }

        public final long c() {
            return y0.d(AndroidComposeView.this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class n implements x0.t {

        /* renamed from: a, reason: collision with root package name */
        private x0.s f527a = x0.s.f5946a.a();

        /* renamed from: b, reason: collision with root package name */
        private x0.s f528b;

        n() {
        }

        @Override // x0.t
        public x0.s a() {
            return this.f528b;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class o extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f530n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i5) {
            super(1);
            this.f530n = i5;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(androidx.compose.ui.focus.j jVar) {
            return Boolean.valueOf(jVar.G1(this.f530n));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class p extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f531n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(int i5) {
            super(1);
            this.f531n = i5;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(androidx.compose.ui.focus.j jVar) {
            return Boolean.valueOf(jVar.G1(this.f531n));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class q extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ v3.w f532n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ int f533o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(v3.w wVar, int i5) {
            super(1);
            this.f532n = wVar;
            this.f533o = i5;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(androidx.compose.ui.focus.j jVar) {
            this.f532n.f5624m = true;
            return Boolean.valueOf(jVar.G1(this.f533o));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class r extends v3.o implements u3.a {
        r() {
            super(0);
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            MotionEvent motionEvent = AndroidComposeView.this.M0;
            if (motionEvent != null) {
                int actionMasked = motionEvent.getActionMasked();
                if (actionMasked == 7 || actionMasked == 9) {
                    AndroidComposeView.this.N0 = SystemClock.uptimeMillis();
                    AndroidComposeView androidComposeView = AndroidComposeView.this;
                    androidComposeView.post(androidComposeView.S0);
                }
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class s implements Runnable {
        s() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AndroidComposeView.this.removeCallbacks(this);
            MotionEvent motionEvent = AndroidComposeView.this.M0;
            if (motionEvent != null) {
                boolean z4 = motionEvent.getToolType(0) == 3;
                int actionMasked = motionEvent.getActionMasked();
                if (z4) {
                    if (actionMasked == 10 || actionMasked == 1) {
                        return;
                    }
                } else if (actionMasked == 1) {
                    return;
                }
                int i5 = 7;
                if (actionMasked != 7 && actionMasked != 9) {
                    i5 = 2;
                }
                AndroidComposeView androidComposeView = AndroidComposeView.this;
                androidComposeView.S0(motionEvent, i5, androidComposeView.N0, false);
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class t extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final t f536n = new t();

        t() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(z0.b bVar) {
            return Boolean.FALSE;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class u extends v3.o implements u3.l {
        u() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void g(u3.a aVar) {
            aVar.a();
        }

        public final void d(final u3.a aVar) {
            Handler handler = AndroidComposeView.this.getHandler();
            if ((handler != null ? handler.getLooper() : null) == Looper.myLooper()) {
                aVar.a();
                return;
            }
            Handler handler2 = AndroidComposeView.this.getHandler();
            if (handler2 != null) {
                handler2.post(new Runnable() { // from class: androidx.compose.ui.platform.t
                    @Override // java.lang.Runnable
                    public final void run() {
                        AndroidComposeView.u.g(aVar);
                    }
                });
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            d((u3.a) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class v extends v3.o implements u3.a {
        v() {
            super(0);
        }

        @Override // u3.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final b a() {
            return AndroidComposeView.this.get_viewTreeOwners();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1, i0.k] */
    public AndroidComposeView(Context context, m3.g gVar) {
        AndroidComposeView androidComposeView;
        j0.f fVar;
        super(context);
        f.a aVar = o0.f.f3816b;
        this.f482m = aVar.b();
        this.f484n = true;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        this.f486o = new d1.i0(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        this.f488p = k4.d(y1.a.a(context), k4.g());
        boolean z4 = false;
        Object[] objArr4 = 0;
        boolean z5 = i0.g.f2737j && Build.VERSION.SDK_INT >= 35;
        this.f492r = z5;
        k1.c cVar = new k1.c();
        this.f494s = cVar;
        EmptySemanticsElement emptySemanticsElement = new EmptySemanticsElement(cVar);
        this.f496t = emptySemanticsElement;
        ?? r7 = new d1.u0() { // from class: androidx.compose.ui.platform.AndroidComposeView$bringIntoViewNode$1
            public boolean equals(Object obj) {
                return obj == this;
            }

            @Override // d1.u0
            /* renamed from: h, reason: merged with bridge method [inline-methods] */
            public g1 f() {
                return new g1(this.f512b);
            }

            public int hashCode() {
                return this.f512b.hashCode();
            }

            @Override // d1.u0
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public void g(g1 g1Var) {
                g1Var.w1(this.f512b);
            }
        };
        this.f498u = r7;
        this.f500v = new FocusOwnerImpl(this, this);
        this.f502w = gVar;
        this.f504x = new AndroidDragAndDropManager(new h(this));
        this.f506y = new l2();
        i0.k kVar = i0.k.f2749a;
        i0.k kVarA = androidx.compose.ui.input.key.a.a(kVar, new l());
        this.A = kVarA;
        i0.k kVarA2 = androidx.compose.ui.input.rotary.a.a(kVar, t.f536n);
        this.B = kVarA2;
        this.C = new p0.r0();
        this.D = new u0(ViewConfiguration.get(context));
        androidx.compose.ui.layout.f fVar2 = new androidx.compose.ui.layout.f(this);
        this.E = fVar2;
        d1.g0 g0Var = new d1.g0(z4, objArr4 == true ? 1 : 0, 3, objArr3 == true ? 1 : 0);
        g0Var.m(androidx.compose.ui.layout.q.f413b);
        g0Var.b(getDensity());
        g0Var.e(getViewConfiguration());
        g0Var.f((i0.g.f2732e ? androidx.compose.ui.layout.a0.e(kVar, fVar2) : kVar).e(emptySemanticsElement).e(kVarA2).e(kVarA).e(getFocusOwner().f()).e(getDragAndDropManager().d()).e(r7));
        this.F = g0Var;
        this.G = i.n.c();
        this.H = new l1.b(m0getLayoutNodes());
        this.I = this;
        this.J = new k1.u(getRoot(), cVar, m0getLayoutNodes());
        x xVar = new x(this);
        this.K = xVar;
        this.L = new k0.b(this, new e(this));
        this.M = new androidx.compose.ui.platform.j(context);
        this.N = p0.i0.a(this);
        this.O = new j0.h0();
        this.P = new ArrayList();
        this.T = new x0.f();
        this.U = new x0.a0(getRoot());
        this.V = d.f514n;
        this.W = i0() ? new j0.d(this, getAutofillTree()) : null;
        if (i0()) {
            AutofillManager autofillManagerA = j0.b.a(context.getSystemService(j0.a.a()));
            if (autofillManagerA == null) {
                a1.a.c("Autofill service could not be located.");
                throw new i3.f();
            }
            androidComposeView = this;
            fVar = new j0.f(new j0.r0(autofillManagerA), getSemanticsOwner(), androidComposeView, getRectManager(), context.getPackageName());
        } else {
            androidComposeView = this;
            fVar = null;
        }
        androidComposeView.f469a0 = fVar;
        androidComposeView.f472c0 = new androidx.compose.ui.platform.l(context);
        androidComposeView.f473d0 = new androidx.compose.ui.platform.k(getClipboardManager());
        androidComposeView.f474e0 = new d1.m1(new u());
        androidComposeView.f480k0 = new d1.s0(getRoot());
        long j5 = Integer.MAX_VALUE;
        androidComposeView.f481l0 = y1.m.d((j5 & 4294967295L) | (j5 << 32));
        androidComposeView.f483m0 = new int[]{0, 0};
        float[] fArrC = p0.g1.c(null, 1, null);
        androidComposeView.f485n0 = fArrC;
        androidComposeView.f487o0 = p0.g1.c(null, 1, null);
        androidComposeView.f489p0 = p0.g1.c(null, 1, null);
        androidComposeView.f491q0 = -1L;
        androidComposeView.f495s0 = aVar.a();
        androidComposeView.f497t0 = true;
        androidComposeView.f499u0 = n4.c(null, null, 2, null);
        androidComposeView.f501v0 = k4.b(new v());
        androidComposeView.f505x0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.n
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                AndroidComposeView.s0(this.f708m);
            }
        };
        androidComposeView.f507y0 = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.o
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                AndroidComposeView.P0(this.f746a);
            }
        };
        androidComposeView.f509z0 = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.p
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z6) {
                AndroidComposeView.V0(this.f753a, z6);
            }
        };
        r1.j0 j0Var = new r1.j0(getView(), this);
        androidComposeView.A0 = j0Var;
        androidComposeView.B0 = new r1.i0((r1.z) m0.h().i(j0Var));
        androidComposeView.C0 = i0.p.a();
        androidComposeView.D0 = new r1(getTextInputService());
        androidComposeView.E0 = new o0(context);
        androidComposeView.F0 = k4.d(q1.m.a(context), k4.g());
        androidComposeView.G0 = r0(context.getResources().getConfiguration());
        y1.s sVarF = androidx.compose.ui.focus.d.f(context.getResources().getConfiguration().getLayoutDirection());
        androidComposeView.H0 = n4.c(sVarF == null ? y1.s.f6144m : sVarF, null, 2, null);
        androidComposeView.I0 = new t0.b(this);
        androidComposeView.J0 = new u0.c(isInTouchMode() ? u0.a.f5088b.b() : u0.a.f5088b.a(), new c(), objArr2 == true ? 1 : 0);
        androidComposeView.K0 = new c1.f(this);
        androidComposeView.L0 = new p0(this);
        androidComposeView.O0 = new e3();
        androidComposeView.P0 = new i.j0(0, 1, null);
        androidComposeView.S0 = new s();
        androidComposeView.T0 = new Runnable() { // from class: androidx.compose.ui.platform.q
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.Q0(this.f809m);
            }
        };
        androidComposeView.V0 = new r();
        int i5 = Build.VERSION.SDK_INT;
        androidComposeView.W0 = i5 < 29 ? new i1(fArrC, objArr == true ? 1 : 0) : new k1();
        addOnAttachStateChangeListener(androidComposeView.L);
        setWillNotDraw(false);
        setFocusable(true);
        if (i5 >= 26) {
            l0.f686a.a(this, 1, false);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        k2.k.o(this, xVar);
        u3.l lVarA = d3.f607a.a();
        if (lVarA != null) {
            lVarA.i(this);
        }
        setOnDragListener(getDragAndDropManager());
        getRoot().z(this);
        if (i5 >= 29) {
            b0.f552a.a(this);
        }
        if (z5) {
            View view = new View(context);
            view.setLayoutParams(new ViewGroup.LayoutParams(1, 1));
            view.setTag(i0.n.J, Boolean.TRUE);
            androidComposeView.f490q = view;
            addView(view);
        }
        androidComposeView.Y0 = i5 >= 31 ? new j1.k() : null;
        androidComposeView.f470a1 = new n();
    }

    private final boolean A0(MotionEvent motionEvent) {
        boolean z4 = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z4) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i5 = 1; i5 < pointerCount; i5++) {
                z4 = (Float.floatToRawIntBits(motionEvent.getX(i5)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i5)) & Integer.MAX_VALUE) >= 2139095040 || (Build.VERSION.SDK_INT >= 29 && !n2.f744a.a(motionEvent, i5));
                if (z4) {
                    break;
                }
            }
        }
        return z4;
    }

    private final boolean B0(MotionEvent motionEvent) {
        int actionMasked;
        return motionEvent.getButtonState() != 0 || (actionMasked = motionEvent.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6;
    }

    private final boolean C0(MotionEvent motionEvent) {
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        return 0.0f <= x4 && x4 <= ((float) getWidth()) && 0.0f <= y4 && y4 <= ((float) getHeight());
    }

    private final boolean D0(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.M0) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    private final long G0(int i5, int i6) {
        return i3.u.a(i3.u.a(i6) | i3.u.a(i3.u.a(i5) << 32));
    }

    private final void H0() {
        if (this.f493r0) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.f491q0) {
            this.f491q0 = jCurrentAnimationTimeMillis;
            J0();
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.f483m0);
            int[] iArr = this.f483m0;
            float f5 = iArr[0];
            float f6 = iArr[1];
            view.getLocationInWindow(iArr);
            float f7 = this.f483m0[0];
            float f8 = f6 - r0[1];
            this.f495s0 = o0.f.e((Float.floatToRawIntBits(f5 - f7) << 32) | (Float.floatToRawIntBits(f8) & 4294967295L));
        }
    }

    private final void I0(MotionEvent motionEvent) {
        this.f491q0 = AnimationUtils.currentAnimationTimeMillis();
        J0();
        float[] fArr = this.f487o0;
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        long jF = p0.g1.f(fArr, o0.f.e((Float.floatToRawIntBits(y4) & 4294967295L) | (Float.floatToRawIntBits(x4) << 32)));
        float rawX = motionEvent.getRawX() - Float.intBitsToFloat((int) (jF >> 32));
        float rawY = motionEvent.getRawY() - Float.intBitsToFloat((int) (jF & 4294967295L));
        this.f495s0 = o0.f.e((Float.floatToRawIntBits(rawX) << 32) | (Float.floatToRawIntBits(rawY) & 4294967295L));
    }

    private final void J0() {
        this.W0.a(this, this.f487o0);
        j2.a(this.f487o0, this.f489p0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void M0(u3.a aVar) {
        Trace.beginSection("AndroidOwner:outOfFrameExecutor");
        try {
            aVar.a();
        } finally {
            Trace.endSection();
        }
    }

    private final void N0(d1.g0 g0Var) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (g0Var != null) {
            while (g0Var != null && g0Var.n0() == g0.g.f1675m && l0(g0Var)) {
                g0Var = g0Var.x0();
            }
            if (g0Var == getRoot()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    static /* synthetic */ void O0(AndroidComposeView androidComposeView, d1.g0 g0Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            g0Var = null;
        }
        androidComposeView.N0(g0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(AndroidComposeView androidComposeView) {
        androidComposeView.W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(AndroidComposeView androidComposeView) {
        androidComposeView.U0 = false;
        MotionEvent motionEvent = androidComposeView.M0;
        v3.n.b(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
        androidComposeView.R0(motionEvent);
    }

    private final int R0(MotionEvent motionEvent) {
        Object obj;
        if (this.X0) {
            this.X0 = false;
            this.f506y.b(x0.e0.b(motionEvent.getMetaState()));
        }
        x0.y yVarC = this.T.c(motionEvent, this);
        if (yVarC == null) {
            this.U.c();
            return x0.b0.a(false, false, false);
        }
        List listB = yVarC.b();
        int size = listB.size() - 1;
        if (size >= 0) {
            while (true) {
                int i5 = size - 1;
                obj = listB.get(size);
                if (((x0.z) obj).b()) {
                    break;
                }
                if (i5 < 0) {
                    break;
                }
                size = i5;
            }
            obj = null;
        } else {
            obj = null;
        }
        x0.z zVar = (x0.z) obj;
        if (zVar != null) {
            this.f482m = zVar.f();
        }
        int iB = this.U.b(yVarC, this, C0(motionEvent));
        yVarC.c(null);
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iB & 1) != 0) {
            return iB;
        }
        this.T.e(motionEvent.getPointerId(motionEvent.getActionIndex()));
        return iB;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void S0(MotionEvent motionEvent, int i5, long j5, boolean z4) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i5 != 9 && i5 != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i6 = 0; i6 < pointerCount; i6++) {
            pointerPropertiesArr[i6] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i7 = 0; i7 < pointerCount; i7++) {
            pointerCoordsArr[i7] = new MotionEvent.PointerCoords();
        }
        int i8 = 0;
        while (i8 < pointerCount) {
            int i9 = ((actionIndex < 0 || i8 < actionIndex) ? 0 : 1) + i8;
            motionEvent.getPointerProperties(i9, pointerPropertiesArr[i8]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i8];
            motionEvent.getPointerCoords(i9, pointerCoords);
            float f5 = pointerCoords.x;
            long jD = d(o0.f.e((Float.floatToRawIntBits(pointerCoords.y) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32)));
            pointerCoords.x = Float.intBitsToFloat((int) (jD >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jD & 4294967295L));
            i8++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j5 : motionEvent.getDownTime(), j5, i5, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z4 ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        x0.y yVarC = this.T.c(motionEventObtain, this);
        v3.n.b(yVarC);
        this.U.b(yVarC, this, true);
        motionEventObtain.recycle();
    }

    static /* synthetic */ void T0(AndroidComposeView androidComposeView, MotionEvent motionEvent, int i5, long j5, boolean z4, int i6, Object obj) {
        if ((i6 & 8) != 0) {
            z4 = true;
        }
        androidComposeView.S0(motionEvent, i5, j5, z4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean U0(l0.g gVar, long j5, u3.l lVar) {
        Resources resources = getContext().getResources();
        return c0.f566a.a(this, gVar, new l0.a(y1.f.a(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j5, lVar, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V0(AndroidComposeView androidComposeView, boolean z4) {
        androidComposeView.J0.b(z4 ? u0.a.f5088b.b() : u0.a.f5088b.a());
    }

    private final void W0() {
        getLocationOnScreen(this.f483m0);
        long j5 = this.f481l0;
        int iG = y1.m.g(j5);
        int iH = y1.m.h(j5);
        int[] iArr = this.f483m0;
        boolean z4 = false;
        int i5 = iArr[0];
        if (iG != i5 || iH != iArr[1] || this.f491q0 < 0) {
            this.f481l0 = y1.m.d((i5 << 32) | (iArr[1] & 4294967295L));
            if (iG != Integer.MAX_VALUE && iH != Integer.MAX_VALUE) {
                getRoot().c0().v().v1();
                z4 = true;
            }
        }
        H0();
        View rootView = this.Z0;
        if (rootView == null) {
            rootView = getRootView();
            this.Z0 = rootView;
        }
        getRectManager().r(this.f481l0, y1.n.d(this.f495s0), this.f487o0, rootView.getWidth(), rootView.getHeight());
        this.f480k0.e(z4);
        if (i0.g.f2729b) {
            getRectManager().d();
        }
    }

    private final void X0() {
        v.v1 v1Var = this.f506y.f688b;
        if (v1Var != null) {
            v1Var.setValue(y1.q.b(y0.d(this)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b get_viewTreeOwners() {
        return (b) this.f499u0.getValue();
    }

    private final boolean i0() {
        return Build.VERSION.SDK_INT >= 26;
    }

    private final boolean l0(d1.g0 g0Var) {
        if (this.f479j0) {
            return true;
        }
        d1.g0 g0VarX0 = g0Var.x0();
        return (g0VarX0 == null || g0VarX0.V()) ? false : true;
    }

    private final void m0(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).s();
            } else if (childAt instanceof ViewGroup) {
                m0((ViewGroup) childAt);
            }
        }
    }

    private final long n0(int i5) {
        int mode = View.MeasureSpec.getMode(i5);
        int size = View.MeasureSpec.getSize(i5);
        if (mode == Integer.MIN_VALUE) {
            return G0(0, size);
        }
        if (mode == 0) {
            return G0(0, Integer.MAX_VALUE);
        }
        if (mode == 1073741824) {
            return G0(size, size);
        }
        throw new IllegalStateException();
    }

    private final void o0() {
        if (this.S) {
            getViewTreeObserver().dispatchOnGlobalLayout();
            this.S = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View p0(int i5) {
        x1 x1VarA = x1.f904f.a();
        View viewD = this;
        while (viewD != null) {
            View rootView = getRootView();
            v3.n.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
            viewD = x1VarA.d((ViewGroup) rootView, viewD, i5);
            if (viewD != null && !m0.e(this, viewD)) {
                return viewD;
            }
        }
        return null;
    }

    private final View q0(int i5, View view) throws NoSuchMethodException, SecurityException {
        if (Build.VERSION.SDK_INT < 29) {
            Method declaredMethod = View.class.getDeclaredMethod("getAccessibilityViewId", null);
            declaredMethod.setAccessible(true);
            if (v3.n.a(declaredMethod.invoke(view, null), Integer.valueOf(i5))) {
                return view;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View viewQ0 = q0(i5, viewGroup.getChildAt(i6));
                    if (viewQ0 != null) {
                        return viewQ0;
                    }
                }
            }
        }
        return null;
    }

    private final int r0(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            return configuration.fontWeightAdjustment;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(AndroidComposeView androidComposeView) {
        androidComposeView.W0();
    }

    private void setDensity(y1.d dVar) {
        this.f488p.setValue(dVar);
    }

    private void setFontFamilyResolver(h.b bVar) {
        this.F0.setValue(bVar);
    }

    private void setLayoutDirection(y1.s sVar) {
        this.H0.setValue(sVar);
    }

    private final void set_viewTreeOwners(b bVar) {
        this.f499u0.setValue(bVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int t0(android.view.MotionEvent r17) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.t0(android.view.MotionEvent):int");
    }

    private final boolean u0(MotionEvent motionEvent) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        float f5 = -motionEvent.getAxisValue(26);
        return getFocusOwner().p(new z0.b(k2.l.c(viewConfiguration, getContext()) * f5, f5 * k2.l.b(viewConfiguration, getContext()), motionEvent.getEventTime(), motionEvent.getDeviceId()), new k(motionEvent));
    }

    private final boolean v0(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return (motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true;
    }

    private final void x0(d1.g0 g0Var) {
        g0Var.M0();
        x.c cVarF0 = g0Var.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            x0((d1.g0) objArr[i5]);
        }
    }

    private final void y0(d1.g0 g0Var) {
        d1.s0.H(this.f480k0, g0Var, false, 2, null);
        x.c cVarF0 = g0Var.F0();
        Object[] objArr = cVarF0.f5856m;
        int iK = cVarF0.k();
        for (int i5 = 0; i5 < iK; i5++) {
            y0((d1.g0) objArr[i5]);
        }
    }

    @Override // d1.k1
    public void A(d1.g0 g0Var, boolean z4, boolean z5) {
        if (z4) {
            if (this.f480k0.C(g0Var, z5)) {
                O0(this, null, 1, null);
            }
        } else if (this.f480k0.F(g0Var, z5)) {
            O0(this, null, 1, null);
        }
    }

    @Override // d1.k1
    public void B(d1.g0 g0Var) {
        this.f480k0.E(g0Var);
        O0(this, null, 1, null);
    }

    @Override // x0.g0
    public long C(long j5) {
        H0();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32)) - Float.intBitsToFloat((int) (this.f495s0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j5 & 4294967295L)) - Float.intBitsToFloat((int) (this.f495s0 & 4294967295L));
        return p0.g1.f(this.f489p0, o0.f.e((Float.floatToRawIntBits(fIntBitsToFloat) << 32) | (4294967295L & Float.floatToRawIntBits(fIntBitsToFloat2))));
    }

    public boolean E0(int i5) {
        v0 v0Var;
        if (!i0.g.f2731d) {
            b.a aVar = androidx.compose.ui.focus.b.f174b;
            if (androidx.compose.ui.focus.b.l(i5, aVar.b()) || androidx.compose.ui.focus.b.l(i5, aVar.c())) {
                return false;
            }
            Integer numC = androidx.compose.ui.focus.d.c(i5);
            if (numC == null) {
                throw new IllegalStateException("Invalid focus direction");
            }
            int iIntValue = numC.intValue();
            o0.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
            rectA = embeddedViewFocusRect != null ? p0.q1.a(embeddedViewFocusRect) : null;
            x1 x1VarA = x1.f904f.a();
            View viewD = rectA == null ? x1VarA.d(this, findFocus(), iIntValue) : x1VarA.f(this, rectA, iIntValue);
            if (viewD != null) {
                return androidx.compose.ui.focus.d.b(viewD, Integer.valueOf(iIntValue), rectA);
            }
            return false;
        }
        b.a aVar2 = androidx.compose.ui.focus.b.f174b;
        if (androidx.compose.ui.focus.b.l(i5, aVar2.b()) || androidx.compose.ui.focus.b.l(i5, aVar2.c()) || !hasFocus() || (v0Var = this.f476g0) == null) {
            return false;
        }
        Integer numC2 = androidx.compose.ui.focus.d.c(i5);
        if (numC2 == null) {
            throw new IllegalStateException("Invalid focus direction");
        }
        int iIntValue2 = numC2.intValue();
        View rootView = getRootView();
        v3.n.c(rootView, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) rootView;
        View viewFindFocus = viewGroup.findFocus();
        if (viewFindFocus == null) {
            throw new IllegalStateException("view hasFocus but root can't find it");
        }
        View viewD2 = x1.f904f.a().d(viewGroup, viewFindFocus, iIntValue2);
        if (!androidx.compose.ui.focus.e.a(i5) || !v0Var.hasFocus()) {
            o0.g embeddedViewFocusRect2 = getEmbeddedViewFocusRect();
            rectA = embeddedViewFocusRect2 != null ? p0.q1.a(embeddedViewFocusRect2) : null;
            if (viewD2 != null && rectA != null) {
                viewGroup.offsetDescendantRectToMyCoords(this, rectA);
                viewGroup.offsetRectIntoDescendantCoords(viewD2, rectA);
            }
        }
        if (viewD2 == null || viewD2 == viewFindFocus) {
            return false;
        }
        View focusedChild = v0Var.getFocusedChild();
        ViewParent parent = viewD2.getParent();
        while (parent != null && parent != focusedChild) {
            parent = parent.getParent();
        }
        if (parent == null) {
            return false;
        }
        return androidx.compose.ui.focus.d.b(viewD2, Integer.valueOf(iIntValue2), rectA);
    }

    public final void F0(d1.j1 j1Var, boolean z4) {
        if (!z4) {
            if (this.R) {
                return;
            }
            this.P.remove(j1Var);
            List list = this.Q;
            if (list != null) {
                list.remove(j1Var);
                return;
            }
            return;
        }
        if (!this.R) {
            this.P.add(j1Var);
            return;
        }
        List arrayList = this.Q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.Q = arrayList;
        }
        arrayList.add(j1Var);
    }

    @Override // d1.k1
    public void G(d1.g0 g0Var) {
        j0.f fVar;
        if (i0.g.f2729b) {
            getRectManager().o(g0Var);
        }
        if (i0() && i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.g(g0Var);
        }
    }

    @Override // d1.k1
    public void I(d1.g0 g0Var) {
        m0getLayoutNodes().q(g0Var.y(), g0Var);
    }

    public final boolean K0(d1.j1 j1Var) {
        this.O0.c(j1Var);
        this.P.remove(j1Var);
        return true;
    }

    public final void L0() {
        this.f471b0 = true;
    }

    @Override // n0.q
    public void a() {
        if (isFocused() || (!i0.g.f2731d && hasFocus())) {
            super.clearFocus();
        } else if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            super.clearFocus();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public void autofill(SparseArray sparseArray) {
        j0.f fVar;
        if (i0()) {
            if (i0.g.f2730c && (fVar = this.f469a0) != null) {
                fVar.j(sparseArray);
            }
            j0.d dVar = this.W;
            if (dVar != null) {
                j0.h.a(dVar, sparseArray);
            }
        }
    }

    @Override // n0.q
    public boolean b(androidx.compose.ui.focus.b bVar, o0.g gVar) {
        Integer numC;
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus((bVar == null || (numC = androidx.compose.ui.focus.d.c(bVar.o())) == null) ? 130 : numC.intValue(), gVar != null ? p0.q1.a(gVar) : null);
    }

    @Override // d1.k1
    public void c(boolean z4) {
        u3.a aVar;
        if (this.f480k0.o() || this.f480k0.p()) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z4) {
                try {
                    aVar = this.V0;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                aVar = null;
            }
            if (this.f480k0.u(aVar)) {
                requestLayout();
            }
            d1.s0.f(this.f480k0, false, 1, null);
            o0();
            i3.x xVar = i3.x.f2830a;
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i5) {
        return this.K.O(false, i5, this.f482m);
    }

    @Override // android.view.View
    public boolean canScrollVertically(int i5) {
        return this.K.O(true, i5, this.f482m);
    }

    @Override // x0.g0
    public long d(long j5) {
        H0();
        long jF = p0.g1.f(this.f487o0, j5);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jF >> 32)) + Float.intBitsToFloat((int) (this.f495s0 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jF & 4294967295L)) + Float.intBitsToFloat((int) (this.f495s0 & 4294967295L));
        return o0.f.e((Float.floatToRawIntBits(fIntBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) throws Throwable {
        if (!isAttachedToWindow()) {
            x0(getRoot());
        }
        View view = null;
        d1.k1.J(this, false, 1, null);
        f0.l.f2063e.f();
        this.R = true;
        p0.r0 r0Var = this.C;
        Canvas canvasO = r0Var.a().o();
        r0Var.a().p(canvas);
        getRoot().H(r0Var.a(), null);
        r0Var.a().p(canvasO);
        if (!this.P.isEmpty()) {
            int size = this.P.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((d1.j1) this.P.get(i5)).g();
            }
        }
        if (c3.f577n.a()) {
            int iSave = canvas.save();
            canvas.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(iSave);
        }
        this.P.clear();
        this.R = false;
        List list = this.Q;
        if (list != null) {
            v3.n.b(list);
            this.P.addAll(list);
            list.clear();
        }
        if (this.f492r) {
            a1.a(this, this.Q0);
            View view2 = this.f490q;
            if (view2 == null) {
                v3.n.o("frameRateCategoryView");
                view2 = null;
            }
            a1.a(view2, this.R0);
            if (!Float.isNaN(this.R0)) {
                View view3 = this.f490q;
                if (view3 == null) {
                    v3.n.o("frameRateCategoryView");
                    view3 = null;
                }
                view3.invalidate();
                View view4 = this.f490q;
                if (view4 == null) {
                    v3.n.o("frameRateCategoryView");
                } else {
                    view = view4;
                }
                drawChild(canvas, view, getDrawingTime());
            }
            this.Q0 = Float.NaN;
            this.R0 = Float.NaN;
        }
        if (i0.g.f2729b) {
            getRectManager().d();
        }
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        if (this.U0) {
            removeCallbacks(this.T0);
            if (motionEvent.getActionMasked() == 8) {
                this.U0 = false;
            } else {
                this.T0.run();
            }
        }
        if (A0(motionEvent) || !isAttachedToWindow()) {
            return super.dispatchGenericMotionEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 8) {
            return motionEvent.isFromSource(4194304) ? u0(motionEvent) : (t0(motionEvent) & 1) != 0;
        }
        if (motionEvent.isFromSource(2)) {
            motionEvent2 = motionEvent;
        } else {
            motionEvent2 = motionEvent;
            if (getFocusOwner().q(new v0.a(o0.f.e((Float.floatToRawIntBits(motionEvent.getY()) & 4294967295L) | (Float.floatToRawIntBits(motionEvent.getX()) << 32)), motionEvent.getEventTime(), v0.b.a(motionEvent.getActionMasked()), motionEvent2, null), new f(motionEvent2))) {
                return true;
            }
        }
        return super.dispatchGenericMotionEvent(motionEvent2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.U0) {
            removeCallbacks(this.T0);
            this.T0.run();
        }
        if (!A0(motionEvent) && isAttachedToWindow()) {
            this.K.W(motionEvent);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 7) {
                if (actionMasked == 10 && C0(motionEvent)) {
                    if (motionEvent.getToolType(0) == 3 && motionEvent.getButtonState() != 0) {
                        return false;
                    }
                    MotionEvent motionEvent2 = this.M0;
                    if (motionEvent2 != null) {
                        motionEvent2.recycle();
                    }
                    this.M0 = MotionEvent.obtainNoHistory(motionEvent);
                    this.U0 = true;
                    postDelayed(this.T0, 8L);
                    return false;
                }
            } else if (!D0(motionEvent)) {
                return false;
            }
            if ((t0(motionEvent) & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!isFocused()) {
            return getFocusOwner().n(w0.b.b(keyEvent), new g(keyEvent));
        }
        this.f506y.b(x0.e0.b(keyEvent.getMetaState()));
        return n0.j.g(getFocusOwner(), w0.b.b(keyEvent), null, 2, null) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        return (isFocused() && getFocusOwner().i(w0.b.b(keyEvent))) || super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT < 28) {
            z.f929a.a(viewStructure, getView());
        } else {
            super.dispatchProvideStructure(viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.U0) {
            removeCallbacks(this.T0);
            MotionEvent motionEvent2 = this.M0;
            v3.n.b(motionEvent2);
            if (motionEvent.getActionMasked() != 0 || v0(motionEvent, motionEvent2)) {
                this.T0.run();
            } else {
                this.U0 = false;
            }
        }
        if (A0(motionEvent) || !isAttachedToWindow() || (motionEvent.getActionMasked() == 2 && !D0(motionEvent))) {
            return false;
        }
        int iT0 = t0(motionEvent);
        if ((iT0 & 2) != 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return (iT0 & 1) != 0;
    }

    @Override // x0.e
    public void e(float[] fArr) {
        H0();
        p0.g1.j(fArr, this.f487o0);
        m0.j(fArr, Float.intBitsToFloat((int) (this.f495s0 >> 32)), Float.intBitsToFloat((int) (this.f495s0 & 4294967295L)), this.f485n0);
    }

    @Override // androidx.lifecycle.e
    public void f(androidx.lifecycle.o oVar) {
        if (Build.VERSION.SDK_INT < 30) {
            setShowLayoutBounds(f462b1.g());
        }
    }

    public final View findViewByAccessibilityIdTraversal(int i5) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                return q0(i5, this);
            }
            Method declaredMethod = View.class.getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i5));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i5) {
        o0.g gVarA;
        if (view == null || this.f480k0.n()) {
            return super.focusSearch(view, i5);
        }
        View viewD = x1.f904f.a().d(this, view, i5);
        if (view != this || (gVarA = getFocusOwner().e()) == null) {
            gVarA = androidx.compose.ui.focus.d.a(view, this);
        }
        androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i5);
        int iO = bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f174b.a();
        v3.z zVar = new v3.z();
        if (getFocusOwner().m(iO, gVarA, new i(zVar)) != null) {
            if (zVar.f5627m != null) {
                if (viewD != null) {
                    if (androidx.compose.ui.focus.e.a(iO)) {
                        return super.focusSearch(view, i5);
                    }
                    if (androidx.compose.ui.focus.p.m(androidx.compose.ui.focus.l.d((androidx.compose.ui.focus.j) zVar.f5627m), androidx.compose.ui.focus.d.a(viewD, this), gVarA, iO)) {
                    }
                }
                return this;
            }
            if (viewD == null) {
            }
            return viewD;
        }
        return view;
    }

    public final v0 getAndroidViewsHandler$ui_release() {
        if (this.f476g0 == null) {
            v0 v0Var = new v0(getContext());
            this.f476g0 = v0Var;
            addView(v0Var);
            requestLayout();
        }
        v0 v0Var2 = this.f476g0;
        v3.n.b(v0Var2);
        return v0Var2;
    }

    @Override // d1.k1
    public j0.k getAutofill() {
        return this.W;
    }

    @Override // d1.k1
    public j0.g0 getAutofillManager() {
        return this.f469a0;
    }

    @Override // d1.k1
    public j0.h0 getAutofillTree() {
        return this.O;
    }

    public final u3.l getConfigurationChangeObserver() {
        return this.V;
    }

    public final k0.b getContentCaptureManager$ui_release() {
        return this.L;
    }

    @Override // d1.k1
    public m3.g getCoroutineContext() {
        return this.f502w;
    }

    @Override // d1.k1
    public y1.d getDensity() {
        return (y1.d) this.f488p.getValue();
    }

    public o0.g getEmbeddedViewFocusRect() {
        if (isFocused()) {
            return getFocusOwner().e();
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return androidx.compose.ui.focus.d.a(viewFindFocus, this);
        }
        return null;
    }

    @Override // d1.k1
    public n0.j getFocusOwner() {
        return this.f500v;
    }

    @Override // android.view.View
    public void getFocusedRect(Rect rect) {
        o0.g embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.e());
            rect.top = Math.round(embeddedViewFocusRect.h());
            rect.right = Math.round(embeddedViewFocusRect.f());
            rect.bottom = Math.round(embeddedViewFocusRect.c());
            return;
        }
        if (v3.n.a(getFocusOwner().m(androidx.compose.ui.focus.b.f174b.a(), null, j.f520n), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
    }

    @Override // d1.k1
    public h.b getFontFamilyResolver() {
        return (h.b) this.F0.getValue();
    }

    @Override // d1.k1
    public q1.g getFontLoader() {
        return this.E0;
    }

    @Override // d1.k1
    public p0.d1 getGraphicsContext() {
        return this.N;
    }

    @Override // d1.k1
    public t0.a getHapticFeedBack() {
        return this.I0;
    }

    public boolean getHasPendingMeasureOrLayout() {
        return this.f480k0.o();
    }

    @Override // android.view.View
    public int getImportantForAutofill() {
        return 1;
    }

    @Override // d1.k1
    public u0.b getInputModeManager() {
        return this.J0;
    }

    public final androidx.compose.ui.layout.f getInsetsListener() {
        return this.E;
    }

    public final long getLastMatrixRecalculationAnimationTime$ui_release() {
        return this.f491q0;
    }

    @Override // android.view.View, android.view.ViewParent, d1.k1
    public y1.s getLayoutDirection() {
        return (y1.s) this.H0.getValue();
    }

    public long getMeasureIteration() {
        return this.f480k0.r();
    }

    public c1.f getModifierLocalManager() {
        return this.K0;
    }

    @Override // d1.k1
    public l.a getPlacementScope() {
        return androidx.compose.ui.layout.m.b(this);
    }

    @Override // d1.k1
    public x0.t getPointerIconService() {
        return this.f470a1;
    }

    @Override // d1.k1
    public l1.b getRectManager() {
        return this.H;
    }

    @Override // d1.k1
    public d1.g0 getRoot() {
        return this.F;
    }

    public d1.s1 getRootForTest() {
        return this.I;
    }

    public final boolean getScrollCaptureInProgress$ui_release() {
        j1.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.Y0) == null) {
            return false;
        }
        return kVar.c();
    }

    @Override // d1.k1
    public k1.u getSemanticsOwner() {
        return this.J;
    }

    @Override // d1.k1
    public d1.i0 getSharedDrawScope() {
        return this.f486o;
    }

    @Override // d1.k1
    public boolean getShowLayoutBounds() {
        return Build.VERSION.SDK_INT >= 30 ? z0.f930a.a(this) : this.f475f0;
    }

    @Override // d1.k1
    public d1.m1 getSnapshotObserver() {
        return this.f474e0;
    }

    @Override // d1.k1
    public u2 getSoftwareKeyboardController() {
        return this.D0;
    }

    @Override // d1.k1
    public r1.i0 getTextInputService() {
        return this.B0;
    }

    @Override // d1.k1
    public w2 getTextToolbar() {
        return this.L0;
    }

    public final s1.a getUncaughtExceptionHandler$ui_release() {
        return null;
    }

    @Override // d1.k1
    public b3 getViewConfiguration() {
        return this.D;
    }

    public final b getViewTreeOwners() {
        return (b) this.f501v0.getValue();
    }

    @Override // d1.k1
    public f3 getWindowInfo() {
        return this.f506y;
    }

    public final j0.f get_autofillManager$ui_release() {
        return this.f469a0;
    }

    @Override // d1.k1
    public void h(d1.g0 g0Var) {
        j0.f fVar;
        if (i0() && i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.h(g0Var);
        }
    }

    public final Object j0(m3.d dVar) {
        Object objN = this.K.N(dVar);
        return objN == n3.b.e() ? objN : i3.x.f2830a;
    }

    @Override // d1.k1
    public void k(d1.g0 g0Var, boolean z4, boolean z5, boolean z6) {
        if (z4) {
            if (this.f480k0.D(g0Var, z5) && z6) {
                N0(g0Var);
                return;
            }
            return;
        }
        if (this.f480k0.G(g0Var, z5) && z6) {
            N0(g0Var);
        }
    }

    public final Object k0(m3.d dVar) {
        Object objD = this.L.d(dVar);
        return objD == n3.b.e() ? objD : i3.x.f2830a;
    }

    @Override // d1.k1
    public void l(u3.a aVar) {
        if (this.P0.a(aVar)) {
            return;
        }
        this.P0.k(aVar);
    }

    @Override // d1.k1
    public void m(d1.g0 g0Var, boolean z4) {
        this.f480k0.j(g0Var, z4);
    }

    @Override // d1.k1
    public d1.j1 o(u3.p pVar, u3.a aVar, s0.c cVar) {
        if (cVar != null) {
            return new d2(cVar, null, this, pVar, aVar);
        }
        d1.j1 j1Var = (d1.j1) this.O0.b();
        if (j1Var == null) {
            return new d2(getGraphicsContext().b(), getGraphicsContext(), this, pVar, aVar);
        }
        j1Var.a(pVar, aVar);
        return j1Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        androidx.lifecycle.o oVarA;
        androidx.lifecycle.k kVarF;
        androidx.lifecycle.o oVarA2;
        j0.d dVar;
        super.onAttachedToWindow();
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30) {
            setShowLayoutBounds(f462b1.g());
        }
        if (i0.g.f2732e) {
            this.E.onViewAttachedToWindow(this);
        }
        f462b1.e(this);
        this.f506y.d(hasWindowFocus());
        this.f506y.c(new m());
        X0();
        y0(getRoot());
        x0(getRoot());
        getSnapshotObserver().j();
        if (i0() && (dVar = this.W) != null) {
            j0.f0.f2853a.a(dVar);
        }
        androidx.lifecycle.o oVarA3 = androidx.lifecycle.o0.a(this);
        a3.i iVarA = a3.m.a(this);
        b viewTreeOwners = getViewTreeOwners();
        androidx.lifecycle.k kVarF2 = null;
        if (viewTreeOwners == null || (oVarA3 != null && iVarA != null && (oVarA3 != viewTreeOwners.a() || iVarA != viewTreeOwners.a()))) {
            if (oVarA3 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (iVarA == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (oVarA = viewTreeOwners.a()) != null && (kVarF = oVarA.f()) != null) {
                kVarF.c(this);
            }
            oVarA3.f().a(this);
            b bVar = new b(oVarA3, iVarA);
            set_viewTreeOwners(bVar);
            u3.l lVar = this.f503w0;
            if (lVar != null) {
                lVar.i(bVar);
            }
            this.f503w0 = null;
        }
        this.J0.b(isInTouchMode() ? u0.a.f5088b.b() : u0.a.f5088b.a());
        b viewTreeOwners2 = getViewTreeOwners();
        if (viewTreeOwners2 != null && (oVarA2 = viewTreeOwners2.a()) != null) {
            kVarF2 = oVarA2.f();
        }
        if (kVarF2 == null) {
            a1.a.c("No lifecycle owner exists");
            throw new i3.f();
        }
        kVarF2.a(this);
        kVarF2.a(this.L);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f505x0);
        getViewTreeObserver().addOnScrollChangedListener(this.f507y0);
        getViewTreeObserver().addOnTouchModeChangeListener(this.f509z0);
        if (i5 >= 31) {
            h0.f635a.b(this);
        }
        j0.f fVar = this.f469a0;
        if (fVar != null) {
            getFocusOwner().o().k(fVar);
            getSemanticsOwner().b().k(fVar);
        }
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        e.b.a(i0.p.c(this.C0));
        return this.A0.i();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        setDensity(y1.a.a(getContext()));
        X0();
        if (r0(configuration) != this.G0) {
            this.G0 = r0(configuration);
            setFontFamilyResolver(q1.m.a(getContext()));
        }
        this.V.i(configuration);
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        e.b.a(i0.p.c(this.C0));
        return this.A0.f(editorInfo);
    }

    @Override // android.view.View
    public void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        this.L.x(jArr, iArr, consumer);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        j0.d dVar;
        androidx.lifecycle.o oVarA;
        super.onDetachedFromWindow();
        if (i0.g.f2732e) {
            this.E.onViewDetachedFromWindow(this);
        }
        androidx.lifecycle.k kVarF = null;
        if (this.f492r) {
            View view = this.f490q;
            if (view == null) {
                v3.n.o("frameRateCategoryView");
                view = null;
            }
            removeView(view);
        }
        f462b1.h(this);
        getSnapshotObserver().k();
        this.f506y.c(null);
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null && (oVarA = viewTreeOwners.a()) != null) {
            kVarF = oVarA.f();
        }
        if (kVarF == null) {
            a1.a.c("No lifecycle owner exists");
            throw new i3.f();
        }
        kVarF.c(this.L);
        kVarF.c(this);
        if (i0() && (dVar = this.W) != null) {
            j0.f0.f2853a.b(dVar);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f505x0);
        getViewTreeObserver().removeOnScrollChangedListener(this.f507y0);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.f509z0);
        if (Build.VERSION.SDK_INT >= 31) {
            h0.f635a.a(this);
        }
        j0.f fVar = this.f469a0;
        if (fVar != null) {
            getSemanticsOwner().b().q(fVar);
            getFocusOwner().o().q(fVar);
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z4, int i5, Rect rect) {
        super.onFocusChanged(z4, i5, rect);
        if (z4 || hasFocus()) {
            return;
        }
        getFocusOwner().k();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        this.f491q0 = 0L;
        this.f480k0.u(this.V0);
        this.f478i0 = null;
        W0();
        if (this.f476g0 != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i7 - i5, i8 - i6);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                y0(getRoot());
            }
            long jN0 = n0(i5);
            int iA = (int) i3.u.a(jN0 >>> 32);
            int iA2 = (int) i3.u.a(jN0 & 4294967295L);
            long jN02 = n0(i6);
            long jA = y1.b.f6116b.a(iA, iA2, (int) i3.u.a(jN02 >>> 32), (int) i3.u.a(4294967295L & jN02));
            y1.b bVar = this.f478i0;
            boolean zF = false;
            if (bVar == null) {
                this.f478i0 = y1.b.a(jA);
                this.f479j0 = false;
            } else {
                if (bVar != null) {
                    zF = y1.b.f(bVar.q(), jA);
                }
                if (!zF) {
                    this.f479j0 = true;
                }
            }
            this.f480k0.J(jA);
            this.f480k0.v();
            setMeasuredDimension(getRoot().C0(), getRoot().W());
            if (this.f476g0 != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(getRoot().C0(), 1073741824), View.MeasureSpec.makeMeasureSpec(getRoot().W(), 1073741824));
            }
            i3.x xVar = i3.x.f2830a;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i5) {
        j0.f fVar;
        if (!i0() || viewStructure == null) {
            return;
        }
        if (i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.k(viewStructure);
        }
        j0.d dVar = this.W;
        if (dVar != null) {
            j0.h.b(dVar, viewStructure);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i5) {
        x0.s sVarA;
        int toolType = motionEvent.getToolType(i5);
        return (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || !(toolType == 2 || toolType == 4) || (sVarA = getPointerIconService().a()) == null) ? super.onResolvePointerIcon(motionEvent, i5) : i0.f636a.b(getContext(), sVarA);
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i5) {
        if (this.f484n) {
            y1.s sVarF = androidx.compose.ui.focus.d.f(i5);
            if (sVarF == null) {
                sVarF = y1.s.f6144m;
            }
            setLayoutDirection(sVarF);
        }
    }

    @Override // android.view.View
    public void onScrollCaptureSearch(Rect rect, Point point, Consumer consumer) {
        j1.k kVar;
        if (Build.VERSION.SDK_INT < 31 || (kVar = this.Y0) == null) {
            return;
        }
        kVar.d(this, getSemanticsOwner(), getCoroutineContext(), consumer);
    }

    @Override // android.view.View
    public void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        k0.b bVar = this.L;
        bVar.C(bVar, longSparseArray);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z4) {
        boolean zG;
        this.f506y.d(z4);
        this.X0 = true;
        super.onWindowFocusChanged(z4);
        if (!z4 || Build.VERSION.SDK_INT >= 30 || getShowLayoutBounds() == (zG = f462b1.g())) {
            return;
        }
        setShowLayoutBounds(zG);
        w0();
    }

    @Override // d1.k1
    public void p(d1.g0 g0Var) {
        j0.f fVar;
        m0getLayoutNodes().n(g0Var.y());
        this.f480k0.x(g0Var);
        L0();
        if (i0.g.f2729b) {
            getRectManager().o(g0Var);
        }
        if (i0() && i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.e(g0Var);
        }
    }

    @Override // d1.k1
    public long r(long j5) {
        H0();
        return p0.g1.f(this.f487o0, j5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i5, Rect rect) {
        View viewP0;
        if (!i0.g.f2731d) {
            if (isFocused()) {
                return true;
            }
            if (getFocusOwner().u().a()) {
                return super.requestFocus(i5, rect);
            }
            androidx.compose.ui.focus.b bVarD = androidx.compose.ui.focus.d.d(i5);
            int iO = bVarD != null ? bVarD.o() : androidx.compose.ui.focus.b.f174b.b();
            return v3.n.a(getFocusOwner().m(iO, rect != null ? p0.q1.e(rect) : null, new o(iO)), Boolean.TRUE);
        }
        if (isFocused()) {
            return true;
        }
        if (this.f508z) {
            return false;
        }
        androidx.compose.ui.focus.b bVarD2 = androidx.compose.ui.focus.d.d(i5);
        int iO2 = bVarD2 != null ? bVarD2.o() : androidx.compose.ui.focus.b.f174b.b();
        if (hasFocus() && E0(iO2)) {
            return true;
        }
        v3.w wVar = new v3.w();
        Boolean boolM = getFocusOwner().m(iO2, rect != null ? p0.q1.e(rect) : null, new q(wVar, iO2));
        if (boolM == null) {
            return false;
        }
        if (boolM.booleanValue()) {
            return true;
        }
        if (wVar.f5624m) {
            return false;
        }
        if ((rect != null && !hasFocus() && v3.n.a(getFocusOwner().m(iO2, null, new p(iO2)), Boolean.TRUE)) || (viewP0 = p0(i5)) == null || viewP0 == this) {
            return true;
        }
        this.f508z = true;
        boolean zRequestFocus = viewP0.requestFocus(i5);
        this.f508z = false;
        return zRequestFocus;
    }

    @Override // d1.k1
    public void s() {
        j0.f fVar;
        if (this.f471b0) {
            getSnapshotObserver().a();
            this.f471b0 = false;
        }
        v0 v0Var = this.f476g0;
        if (v0Var != null) {
            m0(v0Var);
        }
        if (i0() && i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.f();
        }
        while (this.P0.g() && this.P0.c(0) != null) {
            int iD = this.P0.d();
            for (int i5 = 0; i5 < iD; i5++) {
                u3.a aVar = (u3.a) this.P0.c(i5);
                this.P0.u(i5, null);
                if (aVar != null) {
                    aVar.a();
                }
            }
            this.P0.s(0, iD);
        }
    }

    public void setAccessibilityEventBatchIntervalMillis(long j5) {
        this.K.I0(j5);
    }

    public final void setConfigurationChangeObserver(u3.l lVar) {
        this.V = lVar;
    }

    public final void setContentCaptureManager$ui_release(k0.b bVar) {
        this.L = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [x.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public void setCoroutineContext(m3.g gVar) {
        this.f502w = gVar;
        d1.j jVarK = getRoot().r0().k();
        if (jVarK instanceof x0.j0) {
            ((x0.j0) jVarK).Q0();
        }
        int iA = d1.c1.a(16);
        if (!jVarK.X().c1()) {
            a1.a.b("visitSubtreeIf called on an unattached node");
        }
        x.c cVar = new x.c(new k.c[16], 0);
        k.c cVarT0 = jVarK.X().T0();
        if (cVarT0 == null) {
            d1.k.c(cVar, jVarK.X(), false);
        } else {
            cVar.b(cVarT0);
        }
        while (cVar.k() != 0) {
            k.c cVar2 = (k.c) cVar.p(cVar.k() - 1);
            if ((cVar2.S0() & iA) != 0) {
                for (k.c cVarT02 = cVar2; cVarT02 != null; cVarT02 = cVarT02.T0()) {
                    if ((cVarT02.X0() & iA) != 0) {
                        d1.l lVarH = cVarT02;
                        ?? cVar3 = 0;
                        while (lVarH != 0) {
                            if (lVarH instanceof d1.q1) {
                                d1.q1 q1Var = (d1.q1) lVarH;
                                if (q1Var instanceof x0.j0) {
                                    ((x0.j0) q1Var).Q0();
                                }
                            } else if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                k.c cVarX1 = lVarH.x1();
                                int i5 = 0;
                                lVarH = lVarH;
                                cVar3 = cVar3;
                                while (cVarX1 != null) {
                                    if ((cVarX1.X0() & iA) != 0) {
                                        i5++;
                                        cVar3 = cVar3;
                                        if (i5 == 1) {
                                            lVarH = cVarX1;
                                        } else {
                                            if (cVar3 == 0) {
                                                cVar3 = new x.c(new k.c[16], 0);
                                            }
                                            if (lVarH != 0) {
                                                cVar3.b(lVarH);
                                                lVarH = 0;
                                            }
                                            cVar3.b(cVarX1);
                                        }
                                    }
                                    cVarX1 = cVarX1.T0();
                                    lVarH = lVarH;
                                    cVar3 = cVar3;
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarH = d1.k.h(cVar3);
                        }
                    }
                }
            }
            d1.k.c(cVar, cVar2, false);
        }
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j5) {
        this.f491q0 = j5;
    }

    public final void setOnViewTreeOwnersAvailable(u3.l lVar) {
        b viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners != null) {
            lVar.i(viewTreeOwners);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.f503w0 = lVar;
    }

    @Override // d1.k1
    public void setShowLayoutBounds(boolean z4) {
        this.f475f0 = z4;
    }

    public void setUncaughtExceptionHandler(s1.a aVar) {
        this.f480k0.I(aVar);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // d1.k1
    public void t() {
        this.K.o0();
        this.L.A();
    }

    @Override // d1.k1
    public void v(d1.g0 g0Var, int i5) {
        m0getLayoutNodes().n(i5);
        m0getLayoutNodes().q(g0Var.y(), g0Var);
    }

    @Override // d1.k1
    public void w(d1.g0 g0Var) {
        this.K.n0(g0Var);
        this.L.z();
    }

    public void w0() {
        x0(getRoot());
    }

    @Override // d1.k1
    public void x(d1.g0 g0Var, int i5) {
        j0.f fVar;
        if (i0() && i0.g.f2730c && (fVar = this.f469a0) != null) {
            fVar.i(g0Var, i5);
        }
        getRectManager().l(g0Var, true);
    }

    @Override // d1.k1
    public void y(float f5) {
        if (this.f492r) {
            if (f5 > 0.0f) {
                if (Float.isNaN(this.Q0) || f5 > this.Q0) {
                    this.Q0 = f5;
                    return;
                }
                return;
            }
            if (f5 < 0.0f) {
                if (Float.isNaN(this.R0) || f5 < this.R0) {
                    this.R0 = f5;
                }
            }
        }
    }

    @Override // d1.i1
    public void z(final u3.a aVar) {
        Handler handler = getHandler();
        if (handler == null) {
            throw new IllegalArgumentException("schedule is called when outOfFrameExecutor is not available (view is detached)");
        }
        handler.postAtFrontOfQueue(new Runnable() { // from class: androidx.compose.ui.platform.r
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.M0(aVar);
            }
        });
    }

    public final boolean z0() {
        return this.f492r;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5) {
        v3.n.b(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addView(view, i5, layoutParams);
    }

    @Override // d1.k1
    public androidx.compose.ui.platform.j getAccessibilityManager() {
        return this.M;
    }

    @Override // d1.k1
    public androidx.compose.ui.platform.k getClipboard() {
        return this.f473d0;
    }

    @Override // d1.k1
    public androidx.compose.ui.platform.l getClipboardManager() {
        return this.f472c0;
    }

    @Override // d1.k1
    public AndroidDragAndDropManager getDragAndDropManager() {
        return this.f504x;
    }

    /* renamed from: getLayoutNodes, reason: merged with bridge method [inline-methods] */
    public i.d0 m0getLayoutNodes() {
        return this.G;
    }

    @Override // d1.k1
    public AndroidComposeView getOutOfFrameExecutor() {
        if (isAttachedToWindow()) {
            return this;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, int i6) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i5;
        layoutParamsGenerateDefaultLayoutParams.height = i6;
        i3.x xVar = i3.x.f2830a;
        addView(view, -1, layoutParamsGenerateDefaultLayoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addView(view, -1, layoutParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i5, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i5, layoutParams, true);
    }

    @i3.a
    public static /* synthetic */ void getFontLoader$annotations() {
    }

    public static /* synthetic */ void getLastMatrixRecalculationAnimationTime$ui_release$annotations() {
    }

    public static /* synthetic */ void getRoot$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }

    @i3.a
    public static /* synthetic */ void getTextInputService$annotations() {
    }

    public View getView() {
        return this;
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class d extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final d f514n = new d();

        d() {
            super(1);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((Configuration) obj);
            return i3.x.f2830a;
        }

        public final void c(Configuration configuration) {
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    public final void setUncaughtExceptionHandler$ui_release(s1.a aVar) {
    }
}
