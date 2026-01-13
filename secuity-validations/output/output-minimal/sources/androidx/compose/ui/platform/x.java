package androidx.compose.ui.platform;

import android.R;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.lifecycle.k;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import l2.v;
import p0.i1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class x extends k2.a {
    public static final d S = new d(null);
    public static final int T = 8;
    private static final i.k U = i.l.a(i0.n.f2767a, i0.n.f2768b, i0.n.f2779m, i0.n.f2790x, i0.n.A, i0.n.B, i0.n.C, i0.n.D, i0.n.E, i0.n.F, i0.n.f2769c, i0.n.f2770d, i0.n.f2771e, i0.n.f2772f, i0.n.f2773g, i0.n.f2774h, i0.n.f2775i, i0.n.f2776j, i0.n.f2777k, i0.n.f2778l, i0.n.f2780n, i0.n.f2781o, i0.n.f2782p, i0.n.f2783q, i0.n.f2784r, i0.n.f2785s, i0.n.f2786t, i0.n.f2787u, i0.n.f2788v, i0.n.f2789w, i0.n.f2791y, i0.n.f2792z);
    private final i.b A;
    private final e4.g B;
    private boolean C;
    private f D;
    private i.m E;
    private i.e0 F;
    private i.b0 G;
    private i.b0 H;
    private final String I;
    private final String J;
    private final u1.u K;
    private i.d0 L;
    private r2 M;
    private boolean N;
    private final i.b0 O;
    private final Runnable P;
    private final List Q;
    private final u3.l R;

    /* renamed from: d, reason: collision with root package name */
    private final AndroidComposeView f860d;

    /* renamed from: e, reason: collision with root package name */
    private int f861e = Integer.MIN_VALUE;

    /* renamed from: f, reason: collision with root package name */
    private u3.l f862f = new h();

    /* renamed from: g, reason: collision with root package name */
    private final AccessibilityManager f863g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f864h;

    /* renamed from: i, reason: collision with root package name */
    private long f865i;

    /* renamed from: j, reason: collision with root package name */
    private final AccessibilityManager.AccessibilityStateChangeListener f866j;

    /* renamed from: k, reason: collision with root package name */
    private final AccessibilityManager.TouchExplorationStateChangeListener f867k;

    /* renamed from: l, reason: collision with root package name */
    private List f868l;

    /* renamed from: m, reason: collision with root package name */
    private Boolean f869m;

    /* renamed from: n, reason: collision with root package name */
    private final Handler f870n;

    /* renamed from: o, reason: collision with root package name */
    private e f871o;

    /* renamed from: p, reason: collision with root package name */
    private int f872p;

    /* renamed from: q, reason: collision with root package name */
    private int f873q;

    /* renamed from: r, reason: collision with root package name */
    private l2.v f874r;

    /* renamed from: s, reason: collision with root package name */
    private l2.v f875s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f876t;

    /* renamed from: u, reason: collision with root package name */
    private final i.d0 f877u;

    /* renamed from: v, reason: collision with root package name */
    private final i.d0 f878v;

    /* renamed from: w, reason: collision with root package name */
    private i.d1 f879w;

    /* renamed from: x, reason: collision with root package name */
    private i.d1 f880x;

    /* renamed from: y, reason: collision with root package name */
    private int f881y;

    /* renamed from: z, reason: collision with root package name */
    private Integer f882z;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            AccessibilityManager accessibilityManager = x.this.f863g;
            x xVar = x.this;
            xVar.f868l = xVar.f863g.getEnabledAccessibilityServiceList(-1);
            accessibilityManager.addAccessibilityStateChangeListener(xVar.f866j);
            accessibilityManager.addTouchExplorationStateChangeListener(xVar.f867k);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            x.this.f870n.removeCallbacks(x.this.P);
            AccessibilityManager accessibilityManager = x.this.f863g;
            x xVar = x.this;
            accessibilityManager.removeAccessibilityStateChangeListener(xVar.f866j);
            accessibilityManager.removeTouchExplorationStateChangeListener(xVar.f867k);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final b f884a = new b();

        private b() {
        }

        public static final void a(l2.v vVar, k1.r rVar) {
            k1.a aVar;
            if (!y.n(rVar) || (aVar = (k1.a) k1.l.a(rVar.y(), k1.j.f3109a.v())) == null) {
                return;
            }
            vVar.b(new v.a(R.id.accessibilityActionSetProgress, aVar.b()));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final c f885a = new c();

        private c() {
        }

        public static final void a(l2.v vVar, k1.r rVar) {
            k1.f fVar = (k1.f) k1.l.a(rVar.y(), k1.w.f3158a.A());
            if (y.n(rVar)) {
                if (fVar == null ? false : k1.f.m(fVar.p(), k1.f.f3086b.b())) {
                    return;
                }
                k1.k kVarY = rVar.y();
                k1.j jVar = k1.j.f3109a;
                k1.a aVar = (k1.a) k1.l.a(kVarY, jVar.q());
                if (aVar != null) {
                    vVar.b(new v.a(R.id.accessibilityActionPageUp, aVar.b()));
                }
                k1.a aVar2 = (k1.a) k1.l.a(rVar.y(), jVar.n());
                if (aVar2 != null) {
                    vVar.b(new v.a(R.id.accessibilityActionPageDown, aVar2.b()));
                }
                k1.a aVar3 = (k1.a) k1.l.a(rVar.y(), jVar.o());
                if (aVar3 != null) {
                    vVar.b(new v.a(R.id.accessibilityActionPageLeft, aVar3.b()));
                }
                k1.a aVar4 = (k1.a) k1.l.a(rVar.y(), jVar.p());
                if (aVar4 != null) {
                    vVar.b(new v.a(R.id.accessibilityActionPageRight, aVar4.b()));
                }
            }
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d {
        public /* synthetic */ d(v3.h hVar) {
            this();
        }

        private d() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private final class e extends l2.w {
        public e() {
        }

        @Override // l2.w
        public void a(int i5, l2.v vVar, String str, Bundle bundle) {
            x.this.L(i5, vVar, str, bundle);
        }

        @Override // l2.w
        public l2.v b(int i5) {
            l2.v vVarT = x.this.T(i5);
            x xVar = x.this;
            if (xVar.f876t) {
                if (i5 == xVar.f872p) {
                    xVar.f874r = vVarT;
                }
                if (i5 == xVar.f873q) {
                    xVar.f875s = vVarT;
                }
            }
            return vVarT;
        }

        @Override // l2.w
        public l2.v d(int i5) {
            if (i5 == 1) {
                if (x.this.f873q == Integer.MIN_VALUE) {
                    return null;
                }
                return b(x.this.f873q);
            }
            if (i5 == 2) {
                return b(x.this.f872p);
            }
            throw new IllegalArgumentException("Unknown focus type: " + i5);
        }

        @Override // l2.w
        public boolean f(int i5, int i6, Bundle bundle) {
            return x.this.p0(i5, i6, bundle);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class f {

        /* renamed from: a, reason: collision with root package name */
        private final k1.r f887a;

        /* renamed from: b, reason: collision with root package name */
        private final int f888b;

        /* renamed from: c, reason: collision with root package name */
        private final int f889c;

        /* renamed from: d, reason: collision with root package name */
        private final int f890d;

        /* renamed from: e, reason: collision with root package name */
        private final int f891e;

        /* renamed from: f, reason: collision with root package name */
        private final long f892f;

        public f(k1.r rVar, int i5, int i6, int i7, int i8, long j5) {
            this.f887a = rVar;
            this.f888b = i5;
            this.f889c = i6;
            this.f890d = i7;
            this.f891e = i8;
            this.f892f = j5;
        }

        public final int a() {
            return this.f888b;
        }

        public final int b() {
            return this.f890d;
        }

        public final int c() {
            return this.f889c;
        }

        public final k1.r d() {
            return this.f887a;
        }

        public final int e() {
            return this.f891e;
        }

        public final long f() {
            return this.f892f;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class g extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f893p;

        /* renamed from: q, reason: collision with root package name */
        Object f894q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f895r;

        /* renamed from: t, reason: collision with root package name */
        int f897t;

        g(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f895r = obj;
            this.f897t |= Integer.MIN_VALUE;
            return x.this.N(this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class h extends v3.o implements u3.l {
        h() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(x.this.f0().getParent().requestSendAccessibilityEvent(x.this.f0(), accessibilityEvent));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class i extends v3.o implements u3.a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ q2 f899n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ x f900o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(q2 q2Var, x xVar) {
            super(0);
            this.f899n = q2Var;
            this.f900o = xVar;
        }

        @Override // u3.a
        public /* bridge */ /* synthetic */ Object a() {
            c();
            return i3.x.f2830a;
        }

        public final void c() {
            k1.r rVarB;
            d1.g0 g0VarS;
            this.f899n.a();
            this.f899n.e();
            this.f899n.b();
            this.f899n.c();
            if (0.0f == 0.0f && 0.0f == 0.0f) {
                return;
            }
            int iW0 = this.f900o.w0(this.f899n.d());
            k1.t tVar = (k1.t) this.f900o.b0().b(this.f900o.f872p);
            if (tVar != null) {
                x xVar = this.f900o;
                try {
                    l2.v vVar = xVar.f874r;
                    if (vVar != null) {
                        vVar.h0(xVar.M(tVar));
                        i3.x xVar2 = i3.x.f2830a;
                    }
                } catch (IllegalStateException unused) {
                    i3.x xVar3 = i3.x.f2830a;
                }
            }
            k1.t tVar2 = (k1.t) this.f900o.b0().b(this.f900o.f873q);
            if (tVar2 != null) {
                x xVar4 = this.f900o;
                try {
                    l2.v vVar2 = xVar4.f875s;
                    if (vVar2 != null) {
                        vVar2.h0(xVar4.M(tVar2));
                        i3.x xVar5 = i3.x.f2830a;
                    }
                } catch (IllegalStateException unused2) {
                    i3.x xVar6 = i3.x.f2830a;
                }
            }
            this.f900o.f0().invalidate();
            k1.t tVar3 = (k1.t) this.f900o.b0().b(iW0);
            if (tVar3 == null || (rVarB = tVar3.b()) == null || (g0VarS = rVarB.s()) == null) {
                return;
            }
            this.f900o.m0(g0VarS);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class j extends v3.o implements u3.l {
        j() {
            super(1);
        }

        public final void c(q2 q2Var) {
            x.this.u0(q2Var);
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((q2) obj);
            return i3.x.f2830a;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class k extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final k f902n = new k();

        k() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(d1.g0 g0Var) {
            k1.k kVarC = g0Var.c();
            boolean z4 = false;
            if (kVarC != null && kVarC.p()) {
                z4 = true;
            }
            return Boolean.valueOf(z4);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class l extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        public static final l f903n = new l();

        l() {
            super(1);
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(d1.g0 g0Var) {
            return Boolean.valueOf(g0Var.r0().p(d1.c1.a(8)));
        }
    }

    public x(AndroidComposeView androidComposeView) {
        this.f860d = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        v3.n.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f863g = accessibilityManager;
        this.f865i = 100L;
        this.f866j = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.u
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z4) {
                x.Y(this.f848a, z4);
            }
        };
        this.f867k = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.v
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z4) {
                x.Q0(this.f855a, z4);
            }
        };
        this.f868l = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f870n = new Handler(Looper.getMainLooper());
        this.f871o = new e();
        this.f872p = Integer.MIN_VALUE;
        this.f873q = Integer.MIN_VALUE;
        this.f877u = new i.d0(0, 1, null);
        this.f878v = new i.d0(0, 1, null);
        this.f879w = new i.d1(0, 1, null);
        this.f880x = new i.d1(0, 1, null);
        this.f881y = -1;
        this.A = new i.b(0, 1, null);
        this.B = e4.j.b(1, null, null, 6, null);
        this.C = true;
        this.E = i.n.b();
        this.F = new i.e0(0, 1, null);
        this.G = new i.b0(0, 1, null);
        this.H = new i.b0(0, 1, null);
        this.I = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.J = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.K = new u1.u();
        this.L = i.n.c();
        this.M = new r2(androidComposeView.getSemanticsOwner().d(), i.n.b());
        this.O = i.j.a();
        androidComposeView.addOnAttachStateChangeListener(new a());
        this.P = new Runnable() { // from class: androidx.compose.ui.platform.w
            @Override // java.lang.Runnable
            public final void run() {
                x.v0(this.f858m);
            }
        };
        this.Q = new ArrayList();
        this.R = new j();
    }

    static /* synthetic */ boolean A0(x xVar, int i5, int i6, Integer num, List list, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            num = null;
        }
        if ((i7 & 8) != 0) {
            list = null;
        }
        return xVar.z0(i5, i6, num, list);
    }

    private final void B0(int i5, int i6, String str) {
        AccessibilityEvent accessibilityEventS = S(w0(i5), 32);
        accessibilityEventS.setContentChangeTypes(i6);
        if (str != null) {
            accessibilityEventS.getText().add(str);
        }
        y0(accessibilityEventS);
    }

    private final void C0(int i5) {
        f fVar = this.D;
        if (fVar != null) {
            if (i5 != fVar.d().q()) {
                return;
            }
            if (SystemClock.uptimeMillis() - fVar.f() <= 1000) {
                AccessibilityEvent accessibilityEventS = S(w0(fVar.d().q()), 131072);
                accessibilityEventS.setFromIndex(fVar.b());
                accessibilityEventS.setToIndex(fVar.e());
                accessibilityEventS.setAction(fVar.a());
                accessibilityEventS.setMovementGranularity(fVar.c());
                accessibilityEventS.getText().add(c0(fVar.d()));
                y0(accessibilityEventS);
            }
        }
        this.D = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r28v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r28v4 */
    /* JADX WARN: Type inference failed for: r28v5 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.util.Collection, java.util.LinkedHashSet, java.util.Set] */
    private final void D0(i.m mVar) {
        Integer num;
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i5;
        Integer num2;
        int i6;
        Integer num3;
        int i7;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i8;
        Integer num4;
        int i9;
        k1.r rVar;
        int i10;
        boolean zV;
        Object[] objArr;
        Object obj;
        int i11;
        int i12;
        long[] jArr3;
        int i13;
        Integer num5;
        Object[] objArr2;
        int i14;
        long[] jArr4;
        long[] jArr5;
        int[] iArr3;
        ArrayList arrayList3;
        k1.h hVar;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Integer num6;
        String str;
        Integer num7;
        String strI;
        int i20;
        int i21;
        boolean z4;
        AccessibilityEvent accessibilityEventV;
        x xVar = this;
        i.m mVar2 = mVar;
        Integer num8 = 64;
        ArrayList arrayList4 = new ArrayList(xVar.Q);
        xVar.Q.clear();
        int[] iArr4 = mVar2.f2595b;
        long[] jArr6 = mVar2.f2594a;
        int i22 = 2;
        int length = jArr6.length - 2;
        int i23 = 0;
        Integer num9 = 0;
        if (length < 0) {
            return;
        }
        int i24 = 0;
        while (true) {
            long j5 = jArr6[i24];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i25 = 8;
                int i26 = 8 - ((~(i24 - length)) >>> 31);
                long j6 = j5;
                int i27 = i23;
                while (i27 < i26) {
                    if ((j6 & 255) < 128) {
                        int i28 = iArr4[(i24 << 3) + i27];
                        r2 r2Var = (r2) xVar.L.b(i28);
                        if (r2Var == null) {
                            i6 = i27;
                            num3 = num8;
                            i7 = i26;
                            arrayList2 = arrayList4;
                            iArr2 = iArr4;
                            jArr2 = jArr6;
                            i8 = i22;
                            num4 = num9;
                        } else {
                            k1.t tVar = (k1.t) mVar2.b(i28);
                            i8 = i22;
                            k1.r rVarB = tVar != null ? tVar.b() : null;
                            if (rVarB == null) {
                                a1.a.c("no value for specified key");
                                throw new i3.f();
                            }
                            Object obj2 = null;
                            i.m0 m0VarN = rVarB.y().n();
                            Object[] objArr3 = m0VarN.f2675b;
                            int i29 = i26;
                            Object[] objArr4 = m0VarN.f2676c;
                            long[] jArr7 = m0VarN.f2674a;
                            int i30 = i25;
                            int length2 = jArr7.length - 2;
                            if (length2 >= 0) {
                                Integer num10 = num8;
                                zV = false;
                                int i31 = 0;
                                while (true) {
                                    long j7 = jArr7[i31];
                                    int i32 = length2;
                                    rVar = rVarB;
                                    if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i33 = 8 - ((~(i31 - i32)) >>> 31);
                                        long j8 = j7;
                                        int i34 = 0;
                                        ?? r28 = obj2;
                                        while (i34 < i33) {
                                            if ((j8 & 255) < 128) {
                                                int i35 = (i31 << 3) + i34;
                                                Object obj3 = objArr3[i35];
                                                Object obj4 = objArr4[i35];
                                                k1.a0 a0Var = (k1.a0) obj3;
                                                k1.w wVar = k1.w.f3158a;
                                                i13 = i27;
                                                if (((v3.n.a(a0Var, wVar.l()) || v3.n.a(a0Var, wVar.L())) ? xVar.s0(i28, arrayList4) : false) || !v3.n.a(obj4, k1.l.a(r2Var.b(), a0Var))) {
                                                    if (v3.n.a(a0Var, wVar.x())) {
                                                        v3.n.c(obj4, "null cannot be cast to non-null type kotlin.String");
                                                        String str2 = (String) obj4;
                                                        if (r2Var.b().d(wVar.x())) {
                                                            xVar.B0(i28, i30, str2);
                                                        }
                                                        i3.x xVar2 = i3.x.f2830a;
                                                    } else if (v3.n.a(a0Var, wVar.E()) || v3.n.a(a0Var, wVar.J())) {
                                                        iArr3 = iArr4;
                                                        objArr2 = objArr3;
                                                        Integer num11 = num9;
                                                        hVar = r28;
                                                        i19 = i29;
                                                        num5 = num10;
                                                        i17 = i32;
                                                        i14 = i34;
                                                        arrayList3 = arrayList4;
                                                        jArr5 = jArr6;
                                                        i16 = i31;
                                                        i18 = i28;
                                                        jArr4 = jArr7;
                                                        i15 = i33;
                                                        A0(xVar, xVar.w0(i18), 2048, num5, null, 8, null);
                                                        num6 = num11;
                                                        A0(xVar, xVar.w0(i18), 2048, num6, null, 8, null);
                                                    } else {
                                                        if (v3.n.a(a0Var, wVar.z())) {
                                                            iArr3 = iArr4;
                                                            i19 = i29;
                                                            i17 = i32;
                                                            i14 = i34;
                                                            arrayList3 = arrayList4;
                                                            Integer num12 = num10;
                                                            i18 = i28;
                                                            jArr5 = jArr6;
                                                            i16 = i31;
                                                            jArr4 = jArr7;
                                                            i15 = i33;
                                                            objArr2 = objArr3;
                                                            A0(xVar, xVar.w0(i28), 2048, num12, null, 8, null);
                                                            num5 = num12;
                                                            num6 = num9;
                                                            A0(xVar, xVar.w0(i18), 2048, num6, null, 8, null);
                                                        } else {
                                                            iArr3 = iArr4;
                                                            objArr2 = objArr3;
                                                            i19 = i29;
                                                            num5 = num10;
                                                            i17 = i32;
                                                            i14 = i34;
                                                            arrayList3 = arrayList4;
                                                            jArr5 = jArr6;
                                                            num6 = num9;
                                                            i16 = i31;
                                                            i18 = i28;
                                                            jArr4 = jArr7;
                                                            i15 = i33;
                                                            if (v3.n.a(a0Var, wVar.C())) {
                                                                k1.f fVar = (k1.f) k1.l.a(rVar.y(), wVar.A());
                                                                if (!(fVar == null ? false : k1.f.m(fVar.p(), k1.f.f3086b.h()))) {
                                                                    A0(xVar, xVar.w0(i18), 2048, num5, null, 8, null);
                                                                    num6 = num6;
                                                                    A0(xVar, xVar.w0(i18), 2048, num6, null, 8, null);
                                                                } else if (v3.n.a(k1.l.a(rVar.y(), wVar.C()), Boolean.TRUE)) {
                                                                    AccessibilityEvent accessibilityEventS = xVar.S(xVar.w0(i18), 4);
                                                                    k1.r rVarB2 = rVar.b();
                                                                    List list = (List) k1.l.a(rVarB2.p(), wVar.d());
                                                                    String strD = list != null ? a2.a.d(list, ",", null, null, 0, null, null, 62, null) : r28;
                                                                    List list2 = (List) k1.l.a(rVarB2.p(), wVar.G());
                                                                    String strD2 = list2 != null ? a2.a.d(list2, ",", null, null, 0, null, null, 62, null) : r28;
                                                                    if (strD != null) {
                                                                        accessibilityEventS.setContentDescription(strD);
                                                                        i3.x xVar3 = i3.x.f2830a;
                                                                    }
                                                                    if (strD2 != null) {
                                                                        accessibilityEventS.getText().add(strD2);
                                                                    }
                                                                    xVar.y0(accessibilityEventS);
                                                                } else {
                                                                    A0(xVar, xVar.w0(i18), 2048, num6, null, 8, null);
                                                                }
                                                            } else if (v3.n.a(a0Var, wVar.d())) {
                                                                int iW0 = xVar.w0(i18);
                                                                v3.n.c(obj4, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                                                xVar.z0(iW0, 2048, 4, (List) obj4);
                                                            } else {
                                                                str = "";
                                                                if (!v3.n.a(a0Var, wVar.g())) {
                                                                    num7 = num6;
                                                                    if (v3.n.a(a0Var, wVar.H())) {
                                                                        n1.d dVarE0 = xVar.e0(rVar.y());
                                                                        if (dVarE0 != null && (strI = dVarE0.i()) != null) {
                                                                            str = strI;
                                                                        }
                                                                        long jN = ((n1.m2) rVar.y().j(wVar.H())).n();
                                                                        xVar.y0(xVar.V(xVar.w0(i18), Integer.valueOf(n1.m2.k(jN)), Integer.valueOf(n1.m2.g(jN)), Integer.valueOf(str.length()), xVar.S0(str, 100000)));
                                                                        xVar.C0(rVar.q());
                                                                        i3.x xVar4 = i3.x.f2830a;
                                                                    } else {
                                                                        if (v3.n.a(a0Var, wVar.l()) || v3.n.a(a0Var, wVar.L())) {
                                                                            xVar.m0(rVar.s());
                                                                            q2 q2VarA = s2.a(xVar.Q, i18);
                                                                            v3.n.b(q2VarA);
                                                                            e.b.a(k1.l.a(rVar.y(), wVar.l()));
                                                                            hVar = r28;
                                                                            q2VarA.f(hVar);
                                                                            e.b.a(k1.l.a(rVar.y(), wVar.L()));
                                                                            q2VarA.g(hVar);
                                                                            xVar.u0(q2VarA);
                                                                            i3.x xVar5 = i3.x.f2830a;
                                                                        } else if (v3.n.a(a0Var, wVar.i())) {
                                                                            v3.n.c(obj4, "null cannot be cast to non-null type kotlin.Boolean");
                                                                            if (((Boolean) obj4).booleanValue()) {
                                                                                xVar.y0(xVar.S(xVar.w0(rVar.q()), 8));
                                                                            }
                                                                            num6 = num7;
                                                                            A0(xVar, xVar.w0(rVar.q()), 2048, num6, null, 8, null);
                                                                        } else {
                                                                            k1.j jVar = k1.j.f3109a;
                                                                            if (v3.n.a(a0Var, jVar.d())) {
                                                                                List list3 = (List) rVar.y().j(jVar.d());
                                                                                List list4 = (List) k1.l.a(r2Var.b(), jVar.d());
                                                                                if (list4 != null) {
                                                                                    ?? linkedHashSet = new LinkedHashSet();
                                                                                    if (list3.size() > 0) {
                                                                                        e.b.a(list3.get(0));
                                                                                        throw r28;
                                                                                    }
                                                                                    ?? linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list4.size() > 0) {
                                                                                        e.b.a(list4.get(0));
                                                                                        throw r28;
                                                                                    }
                                                                                    zV = (linkedHashSet.containsAll(linkedHashSet2) && linkedHashSet2.containsAll(linkedHashSet)) ? false : true;
                                                                                } else if (!list3.isEmpty()) {
                                                                                    zV = true;
                                                                                }
                                                                                i3.x xVar6 = i3.x.f2830a;
                                                                            } else {
                                                                                zV = ((obj4 instanceof k1.a) && y.l((k1.a) obj4, k1.l.a(r2Var.b(), a0Var))) ? false : true;
                                                                                i3.x xVar7 = i3.x.f2830a;
                                                                            }
                                                                            hVar = r28;
                                                                        }
                                                                        num6 = num7;
                                                                    }
                                                                } else if (rVar.y().d(k1.j.f3109a.x())) {
                                                                    n1.d dVarE02 = xVar.e0(r2Var.b());
                                                                    if (dVarE02 == null) {
                                                                        dVarE02 = "";
                                                                    }
                                                                    n1.d dVarE03 = xVar.e0(rVar.y());
                                                                    str = dVarE03 != null ? dVarE03 : "";
                                                                    CharSequence charSequenceS0 = xVar.S0(str, 100000);
                                                                    int length3 = dVarE02.length();
                                                                    int length4 = str.length();
                                                                    int iH = y3.g.h(length3, length4);
                                                                    int i36 = 0;
                                                                    while (true) {
                                                                        num7 = num6;
                                                                        if (i36 >= iH) {
                                                                            i20 = length3;
                                                                            break;
                                                                        }
                                                                        i20 = length3;
                                                                        if (dVarE02.charAt(i36) != str.charAt(i36)) {
                                                                            break;
                                                                        }
                                                                        i36++;
                                                                        length3 = i20;
                                                                        num6 = num7;
                                                                    }
                                                                    int i37 = 0;
                                                                    while (true) {
                                                                        if (i37 >= iH - i36) {
                                                                            i21 = i37;
                                                                            break;
                                                                        }
                                                                        i21 = i37;
                                                                        if (dVarE02.charAt((i20 - 1) - i37) != str.charAt((length4 - 1) - i21)) {
                                                                            break;
                                                                        } else {
                                                                            i37 = i21 + 1;
                                                                        }
                                                                    }
                                                                    int i38 = (i20 - i21) - i36;
                                                                    int i39 = (length4 - i21) - i36;
                                                                    k1.k kVarB = r2Var.b();
                                                                    k1.w wVar2 = k1.w.f3158a;
                                                                    boolean zD = kVarB.d(wVar2.y());
                                                                    boolean zD2 = rVar.y().d(wVar2.y());
                                                                    boolean zD3 = r2Var.b().d(wVar2.g());
                                                                    boolean z5 = zD3 && !zD && zD2;
                                                                    boolean z6 = zD3 && zD && !zD2;
                                                                    if (z5 || z6) {
                                                                        z4 = z5;
                                                                        accessibilityEventV = xVar.V(xVar.w0(i18), num7, num7, Integer.valueOf(length4), charSequenceS0);
                                                                    } else {
                                                                        z4 = z5;
                                                                        accessibilityEventV = xVar.S(xVar.w0(i18), 16);
                                                                        accessibilityEventV.setFromIndex(i36);
                                                                        accessibilityEventV.setRemovedCount(i38);
                                                                        accessibilityEventV.setAddedCount(i39);
                                                                        accessibilityEventV.setBeforeText(dVarE02);
                                                                        accessibilityEventV.getText().add(charSequenceS0);
                                                                    }
                                                                    accessibilityEventV.setClassName("android.widget.EditText");
                                                                    xVar.y0(accessibilityEventV);
                                                                    if (z4 || z6) {
                                                                        long jN2 = ((n1.m2) rVar.y().j(wVar2.H())).n();
                                                                        accessibilityEventV.setFromIndex(n1.m2.k(jN2));
                                                                        accessibilityEventV.setToIndex(n1.m2.g(jN2));
                                                                        xVar.y0(accessibilityEventV);
                                                                    }
                                                                    i3.x xVar8 = i3.x.f2830a;
                                                                } else {
                                                                    num7 = num6;
                                                                    A0(xVar, xVar.w0(i18), 2048, Integer.valueOf(i8), null, 8, null);
                                                                }
                                                                hVar = r28;
                                                                num6 = num7;
                                                            }
                                                        }
                                                        hVar = r28;
                                                    }
                                                }
                                                j8 >>= 8;
                                                int i40 = i14 + 1;
                                                i32 = i17;
                                                i33 = i15;
                                                r28 = hVar;
                                                iArr4 = iArr3;
                                                jArr7 = jArr4;
                                                objArr3 = objArr2;
                                                i30 = 8;
                                                num9 = num6;
                                                i31 = i16;
                                                jArr6 = jArr5;
                                                i27 = i13;
                                                num10 = num5;
                                                i34 = i40;
                                                i28 = i18;
                                                arrayList4 = arrayList3;
                                                i29 = i19;
                                            } else {
                                                i13 = i27;
                                            }
                                            iArr3 = iArr4;
                                            objArr2 = objArr3;
                                            i19 = i29;
                                            num5 = num10;
                                            i17 = i32;
                                            i14 = i34;
                                            arrayList3 = arrayList4;
                                            jArr5 = jArr6;
                                            num6 = num9;
                                            hVar = r28;
                                            i16 = i31;
                                            i18 = i28;
                                            jArr4 = jArr7;
                                            i15 = i33;
                                            j8 >>= 8;
                                            int i402 = i14 + 1;
                                            i32 = i17;
                                            i33 = i15;
                                            r28 = hVar;
                                            iArr4 = iArr3;
                                            jArr7 = jArr4;
                                            objArr3 = objArr2;
                                            i30 = 8;
                                            num9 = num6;
                                            i31 = i16;
                                            jArr6 = jArr5;
                                            i27 = i13;
                                            num10 = num5;
                                            i34 = i402;
                                            i28 = i18;
                                            arrayList4 = arrayList3;
                                            i29 = i19;
                                        }
                                        i6 = i27;
                                        objArr = objArr3;
                                        num4 = num9;
                                        obj = r28;
                                        i7 = i29;
                                        int i41 = i30;
                                        num3 = num10;
                                        i23 = 0;
                                        arrayList2 = arrayList4;
                                        iArr2 = iArr4;
                                        jArr2 = jArr6;
                                        i12 = i31;
                                        i11 = i32;
                                        i10 = i28;
                                        jArr3 = jArr7;
                                        if (i33 != i41) {
                                            break;
                                        }
                                    } else {
                                        i6 = i27;
                                        iArr2 = iArr4;
                                        objArr = objArr3;
                                        num4 = num9;
                                        obj = obj2;
                                        i7 = i29;
                                        num3 = num10;
                                        i11 = i32;
                                        i23 = 0;
                                        arrayList2 = arrayList4;
                                        jArr2 = jArr6;
                                        i12 = i31;
                                        i10 = i28;
                                        jArr3 = jArr7;
                                    }
                                    if (i12 == i11) {
                                        break;
                                    }
                                    int i42 = i12 + 1;
                                    i28 = i10;
                                    length2 = i11;
                                    obj2 = obj;
                                    arrayList4 = arrayList2;
                                    iArr4 = iArr2;
                                    jArr6 = jArr2;
                                    jArr7 = jArr3;
                                    rVarB = rVar;
                                    objArr3 = objArr;
                                    num10 = num3;
                                    i30 = 8;
                                    i31 = i42;
                                    num9 = num4;
                                    i29 = i7;
                                    i27 = i6;
                                }
                            } else {
                                i6 = i27;
                                num3 = num8;
                                rVar = rVarB;
                                iArr2 = iArr4;
                                jArr2 = jArr6;
                                num4 = num9;
                                i7 = i29;
                                i23 = 0;
                                arrayList2 = arrayList4;
                                i10 = i28;
                                zV = false;
                            }
                            if (!zV) {
                                zV = y.v(rVar, r2Var.b());
                            }
                            if (zV) {
                                A0(xVar, xVar.w0(i10), 2048, num4, null, 8, null);
                            }
                        }
                        i9 = 8;
                    } else {
                        i6 = i27;
                        num3 = num8;
                        i7 = i26;
                        arrayList2 = arrayList4;
                        iArr2 = iArr4;
                        jArr2 = jArr6;
                        i8 = i22;
                        num4 = num9;
                        i9 = i25;
                    }
                    j6 >>= i9;
                    i25 = i9;
                    num9 = num4;
                    i26 = i7;
                    i22 = i8;
                    arrayList4 = arrayList2;
                    iArr4 = iArr2;
                    jArr6 = jArr2;
                    num8 = num3;
                    mVar2 = mVar;
                    i27 = i6 + 1;
                    xVar = this;
                }
                num = num8;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr6;
                i5 = i22;
                num2 = num9;
                if (i26 != i25) {
                    return;
                }
            } else {
                num = num8;
                arrayList = arrayList4;
                iArr = iArr4;
                jArr = jArr6;
                i5 = i22;
                num2 = num9;
            }
            if (i24 == length) {
                return;
            }
            i24++;
            xVar = this;
            mVar2 = mVar;
            num9 = num2;
            i22 = i5;
            arrayList4 = arrayList;
            iArr4 = iArr;
            jArr6 = jArr;
            num8 = num;
        }
    }

    private final void E0(d1.g0 g0Var, i.e0 e0Var) {
        k1.k kVarC;
        d1.g0 g0VarP;
        if (g0Var.w() && !this.f860d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(g0Var)) {
            if (!g0Var.r0().p(d1.c1.a(8))) {
                g0Var = y.p(g0Var, l.f903n);
            }
            if (g0Var == null || (kVarC = g0Var.c()) == null) {
                return;
            }
            if (!kVarC.p() && (g0VarP = y.p(g0Var, k.f902n)) != null) {
                g0Var = g0VarP;
            }
            int iY = g0Var.y();
            if (e0Var.g(iY)) {
                A0(this, w0(iY), 2048, 1, null, 8, null);
            }
        }
    }

    private final void F0(d1.g0 g0Var) {
        if (g0Var.w() && !this.f860d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(g0Var)) {
            int iY = g0Var.y();
            e.b.a(this.f877u.b(iY));
            e.b.a(this.f878v.b(iY));
        }
    }

    private final boolean G0(k1.r rVar, int i5, int i6, boolean z4) {
        String strC0;
        k1.k kVarY = rVar.y();
        k1.j jVar = k1.j.f3109a;
        if (kVarY.d(jVar.w()) && y.n(rVar)) {
            u3.q qVar = (u3.q) ((k1.a) rVar.y().j(jVar.w())).a();
            if (qVar != null) {
                return ((Boolean) qVar.e(Integer.valueOf(i5), Integer.valueOf(i6), Boolean.valueOf(z4))).booleanValue();
            }
            return false;
        }
        if ((i5 == i6 && i6 == this.f881y) || (strC0 = c0(rVar)) == null) {
            return false;
        }
        if (i5 < 0 || i5 != i6 || i6 > strC0.length()) {
            i5 = -1;
        }
        this.f881y = i5;
        boolean z5 = strC0.length() > 0;
        y0(V(w0(rVar.q()), z5 ? Integer.valueOf(this.f881y) : null, z5 ? Integer.valueOf(this.f881y) : null, z5 ? Integer.valueOf(strC0.length()) : null, strC0));
        C0(rVar.q());
        return true;
    }

    private final void H0(k1.r rVar, l2.v vVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        if (kVarY.d(wVar.h())) {
            vVar.p0(true);
            vVar.t0((CharSequence) k1.l.a(rVar.y(), wVar.h()));
        }
    }

    private final void J0(k1.r rVar, l2.v vVar) {
        n1.d dVarS = y.s(rVar);
        vVar.M0(dVarS != null ? P0(dVarS) : null);
    }

    private final Rect K0(o0.g gVar) {
        return new Rect((int) gVar.e(), (int) gVar.h(), (int) gVar.f(), (int) gVar.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void L(int i5, l2.v vVar, String str, Bundle bundle) {
        k1.r rVarB;
        Region regionN0;
        float[] fArrM0;
        Rect rectL0;
        k1.t tVar = (k1.t) b0().b(i5);
        if (tVar == null || (rVarB = tVar.b()) == null) {
            return;
        }
        String strC0 = c0(rVarB);
        if (v3.n.a(str, this.I)) {
            int iE = this.G.e(i5, -1);
            if (iE != -1) {
                vVar.w().putInt(str, iE);
                return;
            }
            return;
        }
        if (v3.n.a(str, this.J)) {
            int iE2 = this.H.e(i5, -1);
            if (iE2 != -1) {
                vVar.w().putInt(str, iE2);
                return;
            }
            return;
        }
        if (rVarB.y().d(k1.j.f3109a.i()) && bundle != null && v3.n.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i6 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i7 > 0 && i6 >= 0) {
                if (i6 < (strC0 != null ? strC0.length() : Integer.MAX_VALUE)) {
                    n1.k2 k2VarC = s2.c(rVarB.y());
                    if (k2VarC == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i8 = 0; i8 < i7; i8++) {
                        int i9 = i6 + i8;
                        if (i9 >= k2VarC.k().j().length()) {
                            arrayList.add(null);
                        } else {
                            arrayList.add(O0(rVarB, k2VarC.d(i9)));
                        }
                    }
                    vVar.w().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        k1.k kVarY = rVarB.y();
        k1.w wVar = k1.w.f3158a;
        if (kVarY.d(wVar.F()) && bundle != null && v3.n.a(str, "androidx.compose.ui.semantics.testTag")) {
            String str2 = (String) k1.l.a(rVarB.y(), wVar.F());
            if (str2 != null) {
                vVar.w().putCharSequence(str, str2);
                return;
            }
            return;
        }
        if (v3.n.a(str, "androidx.compose.ui.semantics.id")) {
            vVar.w().putInt(str, rVarB.q());
            return;
        }
        if (v3.n.a(str, "androidx.compose.ui.semantics.shapeType")) {
            p0.v1 v1Var = (p0.v1) k1.l.a(rVarB.y(), wVar.D());
            if (v1Var != null) {
                p0.i1 i1VarU = U(v1Var, rVarB);
                if (i1VarU instanceof i1.b) {
                    vVar.w().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    vVar.w().putParcelable("androidx.compose.ui.semantics.shapeRect", L0(i1VarU));
                    return;
                } else if (i1VarU instanceof i1.c) {
                    vVar.w().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    vVar.w().putParcelable("androidx.compose.ui.semantics.shapeRect", L0(i1VarU));
                    vVar.w().putFloatArray("androidx.compose.ui.semantics.shapeCorners", M0(i1VarU));
                    return;
                } else {
                    if (!(i1VarU instanceof i1.a)) {
                        throw new i3.l();
                    }
                    vVar.w().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    vVar.w().putParcelable("androidx.compose.ui.semantics.shapeRegion", N0(i1VarU));
                    return;
                }
            }
            return;
        }
        if (v3.n.a(str, "androidx.compose.ui.semantics.shapeRect")) {
            p0.v1 v1Var2 = (p0.v1) k1.l.a(rVarB.y(), wVar.D());
            if (v1Var2 == null || (rectL0 = L0(U(v1Var2, rVarB))) == null) {
                return;
            }
            vVar.w().putParcelable("androidx.compose.ui.semantics.shapeRect", rectL0);
            return;
        }
        if (v3.n.a(str, "androidx.compose.ui.semantics.shapeCorners")) {
            p0.v1 v1Var3 = (p0.v1) k1.l.a(rVarB.y(), wVar.D());
            if (v1Var3 == null || (fArrM0 = M0(U(v1Var3, rVarB))) == null) {
                return;
            }
            vVar.w().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrM0);
            return;
        }
        if (v3.n.a(str, "androidx.compose.ui.semantics.shapeRegion")) {
            p0.v1 v1Var4 = (p0.v1) k1.l.a(rVarB.y(), wVar.D());
            if (v1Var4 == null || (regionN0 = N0(U(v1Var4, rVarB))) == null) {
                return;
            }
            vVar.w().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionN0);
            return;
        }
        i.y0 y0VarK = rVarB.y().k();
        if (y0VarK == null) {
            return;
        }
        Object[] objArr = y0VarK.f2693b;
        long[] jArr = y0VarK.f2692a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j5 = jArr[i10];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j5) < 128) {
                        k1.a0 a0Var = (k1.a0) objArr[(i10 << 3) + i12];
                        String strA = a0Var.a();
                        if (v3.n.a(strA, str)) {
                            Object objA = k1.l.a(rVarB.y(), a0Var);
                            if (objA instanceof Serializable) {
                                vVar.w().putSerializable(strA, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                vVar.w().putParcelable(strA, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j5 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final Rect L0(p0.i1 i1Var) {
        if ((i1Var instanceof i1.b) || (i1Var instanceof i1.c)) {
            return K0(i1Var.a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect M(k1.t tVar) {
        y1.o oVarA = tVar.a();
        AndroidComposeView androidComposeView = this.f860d;
        float f5 = oVarA.f();
        float fH = oVarA.h();
        long jD = androidComposeView.d(o0.f.e((Float.floatToRawIntBits(fH) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32)));
        AndroidComposeView androidComposeView2 = this.f860d;
        float fG = oVarA.g();
        float fD = oVarA.d();
        long jD2 = androidComposeView2.d(o0.f.e((Float.floatToRawIntBits(fG) << 32) | (Float.floatToRawIntBits(fD) & 4294967295L)));
        int i5 = (int) (jD >> 32);
        int i6 = (int) (jD2 >> 32);
        int i7 = (int) (jD & 4294967295L);
        int i8 = (int) (jD2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6))), (int) Math.floor(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8))));
    }

    private final float[] M0(p0.i1 i1Var) {
        if (!(i1Var instanceof i1.c)) {
            return null;
        }
        i1.c cVar = (i1.c) i1Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.b().h() >> 32)), Float.intBitsToFloat((int) (cVar.b().h() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().i() >> 32)), Float.intBitsToFloat((int) (cVar.b().i() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().c() >> 32)), Float.intBitsToFloat((int) (cVar.b().c() & 4294967295L)), Float.intBitsToFloat((int) (cVar.b().b() >> 32)), Float.intBitsToFloat((int) (cVar.b().b() & 4294967295L))};
    }

    private final Region N0(p0.i1 i1Var) {
        if (!(i1Var instanceof i1.a)) {
            return null;
        }
        i1.a aVar = (i1.a) i1Var;
        Region region = new Region(K0(aVar.a()));
        Region region2 = new Region();
        p0.m1 m1VarB = aVar.b();
        if (!(m1VarB instanceof p0.l0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(((p0.l0) m1VarB).i(), region);
        return region2;
    }

    private final RectF O0(k1.r rVar, o0.g gVar) {
        if (rVar == null) {
            return null;
        }
        o0.g gVarN = gVar.n(rVar.u());
        o0.g gVarK = rVar.k();
        o0.g gVarJ = gVarN.l(gVarK) ? gVarN.j(gVarK) : null;
        if (gVarJ == null) {
            return null;
        }
        AndroidComposeView androidComposeView = this.f860d;
        float fE = gVarJ.e();
        long jD = androidComposeView.d(o0.f.e((Float.floatToRawIntBits(gVarJ.h()) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32)));
        long jD2 = this.f860d.d(o0.f.e((Float.floatToRawIntBits(gVarJ.f()) << 32) | (Float.floatToRawIntBits(gVarJ.c()) & 4294967295L)));
        int i5 = (int) (jD >> 32);
        int i6 = (int) (jD2 >> 32);
        int i7 = (int) (jD & 4294967295L);
        int i8 = (int) (jD2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean P(i.m r18, boolean r19, int r20, long r21) {
        /*
            r17 = this;
            r0 = r18
            r1 = r19
            r2 = r21
            o0.f$a r4 = o0.f.f3816b
            long r4 = r4.b()
            boolean r4 = o0.f.i(r2, r4)
            r5 = 0
            if (r4 != 0) goto La3
            r6 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r6 = r6 & r2
            r8 = 36028792732385279(0x7fffff007fffff, double:2.848093183464406E-306)
            long r6 = r6 + r8
            r8 = -9223372034707292160(0x8000000080000000, double:-1.0609978955E-314)
            long r6 = r6 & r8
            r8 = 0
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 != 0) goto La3
            r4 = 1
            if (r1 != r4) goto L35
            k1.w r1 = k1.w.f3158a
            k1.a0 r1 = r1.L()
            goto L3d
        L35:
            if (r1 != 0) goto L9d
            k1.w r1 = k1.w.f3158a
            k1.a0 r1 = r1.l()
        L3d:
            java.lang.Object[] r4 = r0.f2596c
            long[] r0 = r0.f2594a
            int r6 = r0.length
            int r6 = r6 + (-2)
            if (r6 < 0) goto L9c
            r7 = r5
        L47:
            r8 = r0[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L97
            int r10 = r7 - r6
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L61:
            if (r12 >= r10) goto L95
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L91
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r4[r13]
            k1.t r13 = (k1.t) r13
            y1.o r14 = r13.a()
            o0.g r14 = y1.p.b(r14)
            boolean r14 = r14.b(r2)
            if (r14 != 0) goto L82
            goto L91
        L82:
            k1.r r13 = r13.b()
            k1.k r13 = r13.y()
            java.lang.Object r13 = k1.l.a(r13, r1)
            e.b.a(r13)
        L91:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L61
        L95:
            if (r10 != r11) goto L9c
        L97:
            if (r7 == r6) goto L9c
            int r7 = r7 + 1
            goto L47
        L9c:
            return r5
        L9d:
            i3.l r0 = new i3.l
            r0.<init>()
            throw r0
        La3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.P(i.m, boolean, int, long):boolean");
    }

    private final SpannableString P0(n1.d dVar) {
        return (SpannableString) S0(u1.a.b(dVar, this.f860d.getDensity(), this.f860d.getFontFamilyResolver(), this.K), 100000);
    }

    private final void Q() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (j0()) {
                x0(this.f860d.getSemanticsOwner().d(), this.M);
            }
            i3.x xVar = i3.x.f2830a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                D0(b0());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    U0();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(x xVar, boolean z4) {
        xVar.f868l = xVar.f863g.getEnabledAccessibilityServiceList(-1);
    }

    private final boolean R(int i5) {
        if (!h0(i5)) {
            return false;
        }
        this.f872p = Integer.MIN_VALUE;
        this.f874r = null;
        this.f860d.invalidate();
        A0(this, i5, 65536, null, null, 12, null);
        return true;
    }

    private final boolean R0(k1.r rVar, int i5, boolean z4, boolean z5) {
        int iA0;
        int i6;
        int iQ = rVar.q();
        Integer num = this.f882z;
        if (num == null || iQ != num.intValue()) {
            this.f881y = -1;
            this.f882z = Integer.valueOf(rVar.q());
        }
        String strC0 = c0(rVar);
        boolean z6 = false;
        if (strC0 != null && strC0.length() != 0) {
            androidx.compose.ui.platform.g gVarD0 = d0(rVar, i5);
            if (gVarD0 == null) {
                return false;
            }
            int iZ = Z(rVar);
            if (iZ == -1) {
                iZ = z4 ? 0 : strC0.length();
            }
            int[] iArrB = z4 ? gVarD0.b(iZ) : gVarD0.a(iZ);
            if (iArrB == null) {
                return false;
            }
            int i7 = iArrB[0];
            z6 = true;
            int i8 = iArrB[1];
            if (z5 && i0(rVar)) {
                iA0 = a0(rVar);
                if (iA0 == -1) {
                    iA0 = z4 ? i7 : i8;
                }
                i6 = z4 ? i8 : i7;
            } else {
                iA0 = z4 ? i8 : i7;
                i6 = iA0;
            }
            this.D = new f(rVar, z4 ? 256 : 512, i5, i7, i8, SystemClock.uptimeMillis());
            G0(rVar, iA0, i6, true);
        }
        return z6;
    }

    private final AccessibilityEvent S(int i5, int i6) {
        k1.t tVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.f860d.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.f860d, i5);
        if (j0() && (tVar = (k1.t) b0().b(i5)) != null) {
            k1.k kVarY = tVar.b().y();
            k1.w wVar = k1.w.f3158a;
            accessibilityEventObtain.setPassword(kVarY.d(wVar.y()));
            l2.b.a(accessibilityEventObtain, v3.n.a(k1.l.a(tVar.b().y(), wVar.r()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    private final CharSequence S0(CharSequence charSequence, int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (charSequence == null || charSequence.length() == 0 || charSequence.length() <= i5) {
            return charSequence;
        }
        int i6 = i5 - 1;
        if (Character.isHighSurrogate(charSequence.charAt(i6)) && Character.isLowSurrogate(charSequence.charAt(i5))) {
            i5 = i6;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, i5);
        v3.n.c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return charSequenceSubSequence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final l2.v T(int i5) {
        androidx.lifecycle.o oVarA;
        androidx.lifecycle.k kVarF;
        AndroidComposeView.b viewTreeOwners = this.f860d.getViewTreeOwners();
        if (((viewTreeOwners == null || (oVarA = viewTreeOwners.a()) == null || (kVarF = oVarA.f()) == null) ? null : kVarF.b()) == k.b.f1121m) {
            return X();
        }
        k1.t tVar = (k1.t) b0().b(i5);
        if (tVar == null) {
            return X();
        }
        k1.r rVarB = tVar.b();
        boolean zA = v3.n.a(k1.l.a(rVarB.p(), k1.w.f3158a.r()), Boolean.TRUE);
        if (zA && !k0()) {
            return null;
        }
        l2.v vVarA0 = l2.v.a0();
        vVarA0.d0(zA);
        if (i5 == -1) {
            ViewParent parentForAccessibility = this.f860d.getParentForAccessibility();
            vVarA0.D0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            k1.r rVarT = rVarB.t();
            Integer numValueOf = rVarT != null ? Integer.valueOf(rVarT.q()) : null;
            if (numValueOf == null) {
                a1.a.c("semanticsNode " + i5 + " has null parent");
                throw new i3.f();
            }
            int iIntValue = numValueOf.intValue();
            vVarA0.E0(this.f860d, iIntValue != this.f860d.getSemanticsOwner().d().q() ? iIntValue : -1);
        }
        vVarA0.K0(this.f860d, i5);
        vVarA0.h0(M(tVar));
        r0(i5, vVarA0, rVarB);
        return vVarA0;
    }

    private final void T0(int i5) {
        int i6 = this.f861e;
        if (i6 == i5) {
            return;
        }
        this.f861e = i5;
        A0(this, i5, 128, null, null, 12, null);
        A0(this, i6, 256, null, null, 12, null);
    }

    private final p0.i1 U(p0.v1 v1Var, k1.r rVar) {
        return v1Var.a(y1.r.c(rVar.w()), rVar.r().getLayoutDirection(), this.f860d.getDensity());
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void U0() {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.U0():void");
    }

    private final AccessibilityEvent V(int i5, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventS = S(i5, 8192);
        if (num != null) {
            accessibilityEventS.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventS.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventS.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventS.getText().add(charSequence);
        }
        return accessibilityEventS;
    }

    private final l2.v X() {
        if (this.f863g.isEnabled()) {
            return null;
        }
        return l2.v.a0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(x xVar, boolean z4) {
        xVar.f868l = z4 ? xVar.f863g.getEnabledAccessibilityServiceList(-1) : j3.q.k();
    }

    private final int Z(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        return (kVarY.d(wVar.d()) || !rVar.y().d(wVar.H())) ? this.f881y : n1.m2.g(((n1.m2) rVar.y().j(wVar.H())).n());
    }

    private final int a0(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        return (kVarY.d(wVar.d()) || !rVar.y().d(wVar.H())) ? this.f881y : n1.m2.k(((n1.m2) rVar.y().j(wVar.H())).n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final i.m b0() {
        if (this.C) {
            this.C = false;
            this.E = k1.v.a(this.f860d.getSemanticsOwner(), -1);
            if (j0()) {
                y.w(this.E, this.G, this.H, this.f860d.getContext().getResources());
            }
        }
        return this.E;
    }

    private final String c0(k1.r rVar) {
        n1.d dVar;
        if (rVar == null) {
            return null;
        }
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        if (kVarY.d(wVar.d())) {
            return a2.a.d((List) rVar.y().j(wVar.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (rVar.y().d(wVar.g())) {
            n1.d dVarE0 = e0(rVar.y());
            if (dVarE0 != null) {
                return dVarE0.i();
            }
            return null;
        }
        List list = (List) k1.l.a(rVar.y(), wVar.G());
        if (list == null || (dVar = (n1.d) j3.q.H(list)) == null) {
            return null;
        }
        return dVar.i();
    }

    private final androidx.compose.ui.platform.g d0(k1.r rVar, int i5) {
        String strC0;
        n1.k2 k2VarC;
        if (rVar == null || (strC0 = c0(rVar)) == null || strC0.length() == 0) {
            return null;
        }
        if (i5 == 1) {
            androidx.compose.ui.platform.c cVarA = androidx.compose.ui.platform.c.f562d.a(this.f860d.getContext().getResources().getConfiguration().locale);
            cVarA.e(strC0);
            return cVarA;
        }
        if (i5 == 2) {
            androidx.compose.ui.platform.h hVarA = androidx.compose.ui.platform.h.f631d.a(this.f860d.getContext().getResources().getConfiguration().locale);
            hVarA.e(strC0);
            return hVarA;
        }
        if (i5 != 4) {
            if (i5 == 8) {
                androidx.compose.ui.platform.f fVarA = androidx.compose.ui.platform.f.f621c.a();
                fVarA.e(strC0);
                return fVarA;
            }
            if (i5 != 16) {
                return null;
            }
        }
        if (!rVar.y().d(k1.j.f3109a.i()) || (k2VarC = s2.c(rVar.y())) == null) {
            return null;
        }
        if (i5 == 4) {
            androidx.compose.ui.platform.d dVarA = androidx.compose.ui.platform.d.f584d.a();
            dVarA.j(strC0, k2VarC);
            return dVarA;
        }
        androidx.compose.ui.platform.e eVarA = androidx.compose.ui.platform.e.f610f.a();
        eVarA.j(strC0, k2VarC, rVar);
        return eVarA;
    }

    private final n1.d e0(k1.k kVar) {
        return (n1.d) k1.l.a(kVar, k1.w.f3158a.g());
    }

    private final boolean h0(int i5) {
        return this.f872p == i5;
    }

    private final boolean i0(k1.r rVar) {
        k1.k kVarY = rVar.y();
        k1.w wVar = k1.w.f3158a;
        return !kVarY.d(wVar.d()) && rVar.y().d(wVar.g());
    }

    private final boolean k0() {
        Boolean bool = this.f869m;
        if (v3.n.a(bool, Boolean.TRUE)) {
            return true;
        }
        if (v3.n.a(bool, Boolean.FALSE)) {
            return false;
        }
        return l2.c.a(this.f863g);
    }

    private final boolean l0() {
        if (this.f864h) {
            return true;
        }
        return this.f863g.isEnabled() && this.f863g.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m0(d1.g0 g0Var) {
        if (this.A.add(g0Var)) {
            this.B.u(i3.x.f2830a);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:100:0x01a8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:225)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:195)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:62)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.processFallThroughCases(SwitchRegionMaker.java:105)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:64)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x01a7 -> B:100:0x01a8). Please report as a decompilation issue!!! */
    public final boolean p0(int r13, int r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instructions count: 1586
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.p0(int, int, android.os.Bundle):boolean");
    }

    private static final float q0(float f5, float f6) {
        if (Math.signum(f5) == Math.signum(f6)) {
            return Math.abs(f5) < Math.abs(f6) ? f5 : f6;
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x05bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void r0(int r23, l2.v r24, k1.r r25) {
        /*
            Method dump skipped, instructions count: 2159
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.r0(int, l2.v, k1.r):void");
    }

    private final boolean s0(int i5, List list) {
        boolean z4;
        q2 q2VarA = s2.a(list, i5);
        if (q2VarA != null) {
            z4 = false;
        } else {
            q2 q2Var = new q2(i5, this.Q, null, null, null, null);
            z4 = true;
            q2VarA = q2Var;
        }
        this.Q.add(q2VarA);
        return z4;
    }

    private final boolean t0(int i5) {
        if (!l0() || h0(i5)) {
            return false;
        }
        int i6 = this.f872p;
        if (i6 != Integer.MIN_VALUE) {
            A0(this, i6, 65536, null, null, 12, null);
        }
        this.f872p = i5;
        this.f860d.invalidate();
        A0(this, i5, 32768, null, null, 12, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u0(q2 q2Var) {
        if (q2Var.T()) {
            this.f860d.getSnapshotObserver().h(q2Var, this.R, new i(q2Var, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(x xVar) {
        Trace.beginSection("measureAndLayout");
        try {
            d1.k1.J(xVar.f860d, false, 1, null);
            i3.x xVar2 = i3.x.f2830a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                xVar.Q();
                Trace.endSection();
                xVar.N = false;
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int w0(int i5) {
        if (i5 == this.f860d.getSemanticsOwner().d().q()) {
            return -1;
        }
        return i5;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void x0(k1.r r17, androidx.compose.ui.platform.r2 r18) {
        /*
            r16 = this;
            r0 = r16
            i.e0 r1 = i.p.b()
            java.util.List r2 = r17.v()
            int r3 = r2.size()
            r4 = 0
            r5 = r4
        L10:
            if (r5 >= r3) goto L46
            java.lang.Object r6 = r2.get(r5)
            k1.r r6 = (k1.r) r6
            i.m r7 = r0.b0()
            int r8 = r6.q()
            boolean r7 = r7.a(r8)
            if (r7 == 0) goto L43
            i.e0 r7 = r18.a()
            int r8 = r6.q()
            boolean r7 = r7.a(r8)
            if (r7 != 0) goto L3c
            d1.g0 r1 = r17.s()
            r0.m0(r1)
            return
        L3c:
            int r6 = r6.q()
            r1.g(r6)
        L43:
            int r5 = r5 + 1
            goto L10
        L46:
            i.e0 r2 = r18.a()
            int[] r3 = r2.f2603b
            long[] r2 = r2.f2602a
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L97
            r6 = r4
        L54:
            r7 = r2[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L92
            int r9 = r6 - r5
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = r4
        L6e:
            if (r11 >= r9) goto L90
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L8c
            int r12 = r6 << 3
            int r12 = r12 + r11
            r12 = r3[r12]
            boolean r12 = r1.a(r12)
            if (r12 != 0) goto L8c
            d1.g0 r1 = r17.s()
            r0.m0(r1)
            return
        L8c:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L6e
        L90:
            if (r9 != r10) goto L97
        L92:
            if (r6 == r5) goto L97
            int r6 = r6 + 1
            goto L54
        L97:
            java.util.List r1 = r17.v()
            int r2 = r1.size()
        L9f:
            if (r4 >= r2) goto Lc9
            java.lang.Object r3 = r1.get(r4)
            k1.r r3 = (k1.r) r3
            i.d0 r5 = r0.L
            int r6 = r3.q()
            java.lang.Object r5 = r5.b(r6)
            androidx.compose.ui.platform.r2 r5 = (androidx.compose.ui.platform.r2) r5
            if (r5 == 0) goto Lc6
            i.m r6 = r0.b0()
            int r7 = r3.q()
            boolean r6 = r6.a(r7)
            if (r6 == 0) goto Lc6
            r0.x0(r3, r5)
        Lc6:
            int r4 = r4 + 1
            goto L9f
        Lc9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.x0(k1.r, androidx.compose.ui.platform.r2):void");
    }

    private final boolean y0(AccessibilityEvent accessibilityEvent) {
        if (!j0()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.f876t = true;
        }
        try {
            return ((Boolean) this.f862f.i(accessibilityEvent)).booleanValue();
        } finally {
            this.f876t = false;
        }
    }

    private final boolean z0(int i5, int i6, Integer num, List list) {
        if (i5 == Integer.MIN_VALUE || !j0()) {
            return false;
        }
        AccessibilityEvent accessibilityEventS = S(i5, i6);
        if (num != null) {
            accessibilityEventS.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventS.setContentDescription(a2.a.d(list, ",", null, null, 0, null, null, 62, null));
        }
        return y0(accessibilityEventS);
    }

    public final void I0(long j5) {
        this.f865i = j5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (c4.o0.a(r7, r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(m3.d r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof androidx.compose.ui.platform.x.g
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.ui.platform.x$g r0 = (androidx.compose.ui.platform.x.g) r0
            int r1 = r0.f897t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f897t = r1
            goto L18
        L13:
            androidx.compose.ui.platform.x$g r0 = new androidx.compose.ui.platform.x$g
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f895r
            java.lang.Object r1 = n3.b.e()
            int r2 = r0.f897t
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L4d
            if (r2 == r5) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r2 = r0.f894q
            e4.i r2 = (e4.i) r2
            java.lang.Object r6 = r0.f893p
            i.e0 r6 = (i.e0) r6
            i3.q.b(r11)     // Catch: java.lang.Throwable -> L36
        L34:
            r11 = r6
            goto L5c
        L36:
            r11 = move-exception
            goto Lcd
        L39:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L41:
            java.lang.Object r2 = r0.f894q
            e4.i r2 = (e4.i) r2
            java.lang.Object r6 = r0.f893p
            i.e0 r6 = (i.e0) r6
            i3.q.b(r11)     // Catch: java.lang.Throwable -> L36
            goto L6c
        L4d:
            i3.q.b(r11)
            i.e0 r11 = new i.e0     // Catch: java.lang.Throwable -> L36
            r2 = 0
            r11.<init>(r3, r5, r2)     // Catch: java.lang.Throwable -> L36
            e4.g r2 = r10.B     // Catch: java.lang.Throwable -> L36
            e4.i r2 = r2.iterator()     // Catch: java.lang.Throwable -> L36
        L5c:
            r0.f893p = r11     // Catch: java.lang.Throwable -> L36
            r0.f894q = r2     // Catch: java.lang.Throwable -> L36
            r0.f897t = r5     // Catch: java.lang.Throwable -> L36
            java.lang.Object r6 = r2.a(r0)     // Catch: java.lang.Throwable -> L36
            if (r6 != r1) goto L69
            goto Lc4
        L69:
            r9 = r6
            r6 = r11
            r11 = r9
        L6c:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L36
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto Lc5
            r2.next()     // Catch: java.lang.Throwable -> L36
            boolean r11 = r10.j0()     // Catch: java.lang.Throwable -> L36
            if (r11 == 0) goto La7
            i.b r11 = r10.A     // Catch: java.lang.Throwable -> L36
            int r11 = r11.size()     // Catch: java.lang.Throwable -> L36
            r7 = r3
        L84:
            if (r7 >= r11) goto L97
            i.b r8 = r10.A     // Catch: java.lang.Throwable -> L36
            java.lang.Object r8 = r8.n(r7)     // Catch: java.lang.Throwable -> L36
            d1.g0 r8 = (d1.g0) r8     // Catch: java.lang.Throwable -> L36
            r10.E0(r8, r6)     // Catch: java.lang.Throwable -> L36
            r10.F0(r8)     // Catch: java.lang.Throwable -> L36
            int r7 = r7 + 1
            goto L84
        L97:
            r6.i()     // Catch: java.lang.Throwable -> L36
            boolean r11 = r10.N     // Catch: java.lang.Throwable -> L36
            if (r11 != 0) goto La7
            r10.N = r5     // Catch: java.lang.Throwable -> L36
            android.os.Handler r11 = r10.f870n     // Catch: java.lang.Throwable -> L36
            java.lang.Runnable r7 = r10.P     // Catch: java.lang.Throwable -> L36
            r11.post(r7)     // Catch: java.lang.Throwable -> L36
        La7:
            i.b r11 = r10.A     // Catch: java.lang.Throwable -> L36
            r11.clear()     // Catch: java.lang.Throwable -> L36
            i.d0 r11 = r10.f877u     // Catch: java.lang.Throwable -> L36
            r11.g()     // Catch: java.lang.Throwable -> L36
            i.d0 r11 = r10.f878v     // Catch: java.lang.Throwable -> L36
            r11.g()     // Catch: java.lang.Throwable -> L36
            long r7 = r10.f865i     // Catch: java.lang.Throwable -> L36
            r0.f893p = r6     // Catch: java.lang.Throwable -> L36
            r0.f894q = r2     // Catch: java.lang.Throwable -> L36
            r0.f897t = r4     // Catch: java.lang.Throwable -> L36
            java.lang.Object r11 = c4.o0.a(r7, r0)     // Catch: java.lang.Throwable -> L36
            if (r11 != r1) goto L34
        Lc4:
            return r1
        Lc5:
            i.b r11 = r10.A
            r11.clear()
            i3.x r11 = i3.x.f2830a
            return r11
        Lcd:
            i.b r0 = r10.A
            r0.clear()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.x.N(m3.d):java.lang.Object");
    }

    public final boolean O(boolean z4, int i5, long j5) {
        if (v3.n.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return P(b0(), z4, i5, j5);
        }
        return false;
    }

    public final boolean W(MotionEvent motionEvent) {
        if (!l0()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iG0 = g0(motionEvent.getX(), motionEvent.getY());
            boolean zDispatchGenericMotionEvent = this.f860d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
            T0(iG0);
            if (iG0 == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.f861e == Integer.MIN_VALUE) {
            return this.f860d.getAndroidViewsHandler$ui_release().dispatchGenericMotionEvent(motionEvent);
        }
        T0(Integer.MIN_VALUE);
        return true;
    }

    @Override // k2.a
    public l2.w b(View view) {
        return this.f871o;
    }

    public final AndroidComposeView f0() {
        return this.f860d;
    }

    public final int g0(float f5, float f6) {
        d1.k1.J(this.f860d, false, 1, null);
        d1.u uVar = new d1.u();
        d1.g0.J0(this.f860d.getRoot(), o0.f.e((Float.floatToRawIntBits(f6) & 4294967295L) | (Float.floatToRawIntBits(f5) << 32)), uVar, 0, false, 12, null);
        for (int iM = j3.q.m(uVar); -1 < iM; iM--) {
            d1.g0 g0VarJ = d1.k.j(uVar.get(iM));
            e.b.a(this.f860d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(g0VarJ));
            if (g0VarJ.r0().p(d1.c1.a(8))) {
                int iW0 = w0(g0VarJ.y());
                k1.r rVarA = k1.s.a(g0VarJ, false);
                if (k1.v.d(rVarA) && !rVarA.p().d(k1.w.f3158a.u())) {
                    return iW0;
                }
            }
        }
        return Integer.MIN_VALUE;
    }

    public final boolean j0() {
        if (this.f864h) {
            return true;
        }
        return this.f863g.isEnabled() && !this.f868l.isEmpty();
    }

    public final void n0(d1.g0 g0Var) {
        this.C = true;
        if (j0()) {
            m0(g0Var);
        }
    }

    public final void o0() {
        this.C = true;
        if (!j0() || this.N) {
            return;
        }
        this.N = true;
        this.f870n.post(this.P);
    }
}
