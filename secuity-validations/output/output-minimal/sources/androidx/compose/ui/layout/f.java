package androidx.compose.ui.layout;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.compose.ui.layout.y;
import androidx.compose.ui.platform.AndroidComposeView;
import i.d0;
import i.j0;
import i.m0;
import i.w0;
import java.util.List;
import k2.c0;
import k2.o;
import v.k4;
import v.n4;
import v.t1;
import v.v1;
import v.z3;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class f extends o.b implements Runnable, k2.f, View.OnAttachStateChangeListener {

    /* renamed from: o, reason: collision with root package name */
    private final AndroidComposeView f335o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f336p;

    /* renamed from: q, reason: collision with root package name */
    private int f337q;

    /* renamed from: r, reason: collision with root package name */
    private c0 f338r;

    /* renamed from: s, reason: collision with root package name */
    private final w0 f339s;

    /* renamed from: t, reason: collision with root package name */
    private final t1 f340t;

    /* renamed from: u, reason: collision with root package name */
    private final j0 f341u;

    /* renamed from: v, reason: collision with root package name */
    private final f0.a0 f342v;

    public f(AndroidComposeView androidComposeView) {
        super(1);
        this.f335o = androidComposeView;
        m0 m0Var = new m0(9);
        y.a aVar = y.f444a;
        m0Var.w(aVar.a(), new b1.v("caption bar"));
        m0Var.w(aVar.b(), new b1.v("display cutout"));
        m0Var.w(aVar.c(), new b1.v("ime"));
        m0Var.w(aVar.d(), new b1.v("mandatory system gestures"));
        m0Var.w(aVar.e(), new b1.v("navigation bars"));
        m0Var.w(aVar.f(), new b1.v("status bars"));
        m0Var.w(aVar.g(), new b1.v("system gestures"));
        m0Var.w(aVar.h(), new b1.v("tappable element"));
        m0Var.w(aVar.i(), new b1.v("waterfall"));
        this.f339s = m0Var;
        this.f340t = z3.a(0);
        this.f341u = new j0(4);
        this.f342v = k4.c();
    }

    private final void k(b1.v vVar) {
        vVar.i(false);
        vVar.n(b1.u.a());
        vVar.o(b1.u.a());
    }

    private final void l(b1.v vVar, k2.o oVar) {
        vVar.l(oVar.c());
        vVar.h(oVar.a());
        vVar.k(oVar.b());
    }

    private final void m(c0 c0Var) {
        long j5;
        boolean z4;
        long j6;
        char c5;
        char c6;
        char c7;
        char c8;
        int i5;
        boolean z5;
        boolean z6;
        long jA;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        long[] jArr3;
        int[] iArr3;
        long[] jArr4;
        int[] iArr4;
        int i6;
        long j7;
        int i7;
        i.m mVar = a0.f313a;
        int[] iArr5 = mVar.f2595b;
        Object[] objArr = mVar.f2596c;
        long[] jArr5 = mVar.f2594a;
        int i8 = 2;
        int length = jArr5.length - 2;
        long j8 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            int i10 = 0;
            z5 = false;
            z6 = false;
            z4 = true;
            j6 = 255;
            while (true) {
                long j9 = jArr5[i10];
                c5 = 7;
                c6 = 16;
                if ((((~j9) << 7) & j9 & j8) != j8) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j9 & 255) < 128) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = iArr5[i13];
                            y yVar = (y) objArr[i13];
                            e2.e eVarF = c0Var.f(i14);
                            j7 = j8;
                            i7 = i8;
                            i6 = i9;
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            long jA2 = b1.t.a((eVarF.f1918b << 32) | (eVarF.f1917a << 48) | (eVarF.f1919c << 16) | eVarF.f1920d);
                            Object objE = this.f339s.e(yVar);
                            v3.n.b(objE);
                            b1.v vVar = (b1.v) objE;
                            if (!b1.t.b(jA2, vVar.a())) {
                                vVar.j(jA2);
                                z5 = true;
                                if (!b1.t.b(jA2, b1.u.b())) {
                                    z6 = true;
                                }
                            }
                        } else {
                            jArr4 = jArr5;
                            iArr4 = iArr5;
                            i6 = i9;
                            j7 = j8;
                            i7 = i8;
                        }
                        j9 >>= i6;
                        i12++;
                        i8 = i7;
                        i9 = i6;
                        j8 = j7;
                        iArr5 = iArr4;
                        jArr5 = jArr4;
                    }
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j5 = j8;
                    c7 = ' ';
                    c8 = '0';
                    i5 = i8;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    jArr3 = jArr5;
                    iArr3 = iArr5;
                    j5 = j8;
                    c7 = ' ';
                    c8 = '0';
                    i5 = i8;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                i8 = i5;
                j8 = j5;
                iArr5 = iArr3;
                jArr5 = jArr3;
                i9 = 8;
            }
        } else {
            j5 = -9187201950435737472L;
            z4 = true;
            j6 = 255;
            c5 = 7;
            c6 = 16;
            c7 = ' ';
            c8 = '0';
            i5 = 2;
            z5 = false;
            z6 = false;
        }
        d0 d0Var = a0.f315c;
        int[] iArr6 = d0Var.f2595b;
        Object[] objArr2 = d0Var.f2596c;
        long[] jArr6 = d0Var.f2594a;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i15 = 0;
            while (true) {
                long j10 = jArr6[i15];
                if ((((~j10) << c5) & j10 & j5) != j5) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j10 & j6) < 128) {
                            int i18 = (i15 << 3) + i17;
                            int i19 = iArr6[i18];
                            Object objE2 = this.f339s.e((y) objArr2[i18]);
                            v3.n.b(objE2);
                            b1.v vVar2 = (b1.v) objE2;
                            if (i19 != c0.p.c()) {
                                e2.e eVarG = c0Var.g(i19);
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                                long jA3 = b1.t.a((eVarG.f1918b << c7) | (eVarG.f1917a << c8) | (eVarG.f1919c << c6) | eVarG.f1920d);
                                if (!b1.t.b(vVar2.b(), jA3)) {
                                    vVar2.m(jA3);
                                    z5 = z4;
                                    if (!b1.t.b(jA3, b1.u.b())) {
                                        z6 = z5;
                                    }
                                }
                            } else {
                                jArr2 = jArr6;
                                iArr2 = iArr6;
                            }
                            vVar2.p(c0Var.j(i19));
                        } else {
                            jArr2 = jArr6;
                            iArr2 = iArr6;
                        }
                        j10 >>= 8;
                        i17++;
                        jArr6 = jArr2;
                        iArr6 = iArr2;
                    }
                    jArr = jArr6;
                    iArr = iArr6;
                    if (i16 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    iArr = iArr6;
                }
                if (i15 == length2) {
                    break;
                }
                i15++;
                jArr6 = jArr;
                iArr6 = iArr;
            }
        }
        k2.c cVarE = c0Var.e();
        if (cVarE == null) {
            jA = b1.u.b();
        } else {
            e2.e eVarF2 = cVarE.f();
            jA = b1.t.a((eVarF2.f1917a << c8) | (eVarF2.f1918b << c7) | (eVarF2.f1919c << c6) | eVarF2.f1920d);
        }
        w0 w0Var = this.f339s;
        y.a aVar = y.f444a;
        Object objE3 = w0Var.e(aVar.i());
        v3.n.b(objE3);
        b1.v vVar3 = (b1.v) objE3;
        if (!b1.t.b(vVar3.a(), jA)) {
            vVar3.j(jA);
            vVar3.m(jA);
            z5 = z4;
            if (!b1.t.b(jA, b1.u.b())) {
                z6 = z5;
            }
        }
        long jB = cVarE == null ? b1.u.b() : b1.t.a((cVarE.e() << c7) | (cVarE.c() << c8) | (cVarE.d() << c6) | cVarE.b());
        Object objE4 = this.f339s.e(aVar.b());
        v3.n.b(objE4);
        b1.v vVar4 = (b1.v) objE4;
        if (!b1.t.b(jB, vVar4.a())) {
            vVar4.j(jB);
            vVar4.m(jB);
            z5 = z4;
            if (!b1.t.b(jB, b1.u.b())) {
                z6 = z5;
            }
        }
        if (cVarE != null) {
            List listA = cVarE.a();
            if (listA.size() < this.f341u.d()) {
                this.f341u.s(listA.size(), this.f341u.d());
                this.f342v.l(listA.size(), this.f342v.size());
                z5 = z4;
            } else {
                int size = listA.size() - this.f341u.d();
                int i20 = 0;
                while (i20 < size) {
                    j0 j0Var = this.f341u;
                    j0Var.k(n4.c(listA.get(j0Var.d()), null, i5, null));
                    this.f342v.add(p.a("display cutout rect " + this.f341u.d()));
                    i20++;
                    z5 = z4;
                }
            }
            int size2 = listA.size();
            for (int i21 = 0; i21 < size2; i21++) {
                Rect rect = (Rect) listA.get(i21);
                v1 v1Var = (v1) this.f341u.c(i21);
                if (!v3.n.a(v1Var.getValue(), rect)) {
                    v1Var.setValue(rect);
                    z5 = z4;
                }
            }
            if (!listA.isEmpty()) {
                z6 = z4;
            }
        } else if (this.f341u.d() > 0) {
            this.f341u.n();
            this.f342v.clear();
            z5 = z4;
        }
        if ((z6 || this.f340t.d() != 0) && z5) {
            t1 t1Var = this.f340t;
            t1Var.k(t1Var.d() + 1);
            f0.l.f2063e.m();
        }
    }

    @Override // k2.f
    public c0 a(View view, c0 c0Var) {
        if (this.f336p) {
            this.f338r = c0Var;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return c0Var;
            }
        } else if (this.f337q == 0) {
            m(c0Var);
        }
        return c0Var;
    }

    @Override // k2.o.b
    public void c(k2.o oVar) {
        this.f336p = false;
        int iD = oVar.d();
        this.f337q &= ~iD;
        this.f338r = null;
        y yVar = (y) a0.f315c.b(iD);
        if (yVar != null) {
            Object objE = this.f339s.e(yVar);
            v3.n.b(objE);
            b1.v vVar = (b1.v) objE;
            vVar.l(0.0f);
            vVar.h(1.0f);
            vVar.k(0L);
            vVar.l(0.0f);
            k(vVar);
            t1 t1Var = this.f340t;
            t1Var.k(t1Var.d() + 1);
            f0.l.f2063e.m();
        }
        super.c(oVar);
    }

    @Override // k2.o.b
    public void d(k2.o oVar) {
        this.f336p = true;
        super.d(oVar);
    }

    @Override // k2.o.b
    public c0 e(c0 c0Var, List list) {
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            k2.o oVar = (k2.o) list.get(i5);
            y yVar = (y) a0.f315c.b(oVar.d());
            if (yVar != null) {
                Object objE = this.f339s.e(yVar);
                v3.n.b(objE);
                b1.v vVar = (b1.v) objE;
                if (vVar.g()) {
                    l(vVar, oVar);
                }
            }
        }
        m(c0Var);
        return c0Var;
    }

    @Override // k2.o.b
    public o.a f(k2.o oVar, o.a aVar) {
        c0 c0Var = this.f338r;
        this.f336p = false;
        this.f338r = null;
        if (oVar.b() > 0 && c0Var != null) {
            int iD = oVar.d();
            this.f337q |= iD;
            y yVar = (y) a0.f315c.b(iD);
            if (yVar != null) {
                Object objE = this.f339s.e(yVar);
                v3.n.b(objE);
                b1.v vVar = (b1.v) objE;
                e2.e eVarF = c0Var.f(iD);
                long jA = b1.t.a(eVarF.f1920d | (eVarF.f1917a << 48) | (eVarF.f1918b << 32) | (eVarF.f1919c << 16));
                long jA2 = vVar.a();
                if (!b1.t.b(jA, jA2)) {
                    vVar.n(jA2);
                    vVar.o(jA);
                    vVar.i(true);
                    l(vVar, oVar);
                    t1 t1Var = this.f340t;
                    t1Var.k(t1Var.d() + 1);
                    f0.l.f2063e.m();
                }
            }
        }
        return super.f(oVar, aVar);
    }

    public final f0.a0 g() {
        return this.f342v;
    }

    public final j0 h() {
        return this.f341u;
    }

    public final t1 i() {
        return this.f340t;
    }

    public final w0 j() {
        return this.f339s;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        k2.k.q(view, this);
        k2.k.r(view, this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        if (view2 != null) {
            view = view2;
        }
        k2.k.q(view, null);
        k2.k.r(view, null);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f336p) {
            this.f337q = 0;
            this.f336p = false;
            c0 c0Var = this.f338r;
            if (c0Var != null) {
                m(c0Var);
                this.f338r = null;
            }
        }
    }
}
