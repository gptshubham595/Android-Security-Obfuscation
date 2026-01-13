package b1;

import android.text.TextPaint;
import android.util.SparseArray;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import v.n2;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m implements v.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f449a;

    /* renamed from: b, reason: collision with root package name */
    public Object f450b;

    /* renamed from: c, reason: collision with root package name */
    public Object f451c;

    public m(Method method, Method method2, Method method3) {
        this.f449a = method;
        this.f450b = method2;
        this.f451c = method3;
    }

    @Override // v.c
    public void b(int i4, Object obj) {
        ((k0) this.f451c).y(i4, (k0) obj);
    }

    @Override // v.c
    public void c(Object obj) {
        ((ArrayList) this.f450b).add(this.f451c);
        this.f451c = obj;
    }

    @Override // v.c
    public void d() {
        i0.c cVar;
        k0 k0Var = (k0) this.f451c;
        g1 g1Var = k0Var.F;
        if (!k0Var.F()) {
            y0.a.a("onReuse is only expected on attached node");
        }
        z0.v vVar = k0Var.H;
        if (vVar != null) {
            vVar.e(false);
        }
        k0Var.f422u = false;
        if (k0Var.O) {
            k0Var.O = false;
        } else {
            h0.l lVar = k0Var.F.f380e;
            for (h0.l lVar2 = lVar; lVar2 != null; lVar2 = lVar2.f1358h) {
                if (lVar2.f1367q) {
                    lVar2.U();
                }
            }
            for (h0.l lVar3 = lVar; lVar3 != null; lVar3 = lVar3.f1358h) {
                if (lVar3.f1367q) {
                    lVar3.W();
                }
            }
            while (lVar != null) {
                if (lVar.f1367q) {
                    lVar.Q();
                }
                lVar = lVar.f1358h;
            }
        }
        int i4 = k0Var.f406e;
        k0Var.f406e = i1.j.f1669a.addAndGet(1);
        r1 r1Var = k0Var.f417p;
        if (r1Var != null) {
            c1.w wVar = (c1.w) r1Var;
            wVar.getLayoutNodes().f(i4);
            wVar.getLayoutNodes().g(k0Var.f406e, k0Var);
        }
        for (h0.l lVar4 = g1Var.f381f; lVar4 != null; lVar4 = lVar4.f1359i) {
            lVar4.P();
        }
        g1Var.e();
        if (g1Var.d(8)) {
            k0Var.D();
        }
        k0.T(k0Var);
        r1 r1Var2 = k0Var.f417p;
        if (r1Var2 != null) {
            c1.w wVar2 = (c1.w) r1Var2;
            if (c1.w.g() && (cVar = wVar2.H) != null) {
                c1.w wVar3 = cVar.f1616c;
                a1.d dVar = cVar.f1614a;
                i.w wVar4 = cVar.f1620g;
                if (wVar4.e(i4)) {
                    dVar.i(wVar3, i4, false);
                }
                i1.i iVarT = k0Var.t();
                if (iVarT != null && iVarT.f1665d.b(i1.r.f1719q)) {
                    wVar4.a(k0Var.f406e);
                    dVar.i(wVar3, k0Var.f406e, true);
                }
            }
            wVar2.getRectManager().g(k0Var, true);
        }
    }

    @Override // v.c
    public void e() {
        this.f451c = ((ArrayList) this.f450b).remove(r0.size() - 1);
    }

    @Override // v.c
    public /* bridge */ /* synthetic */ void f(int i4, Object obj) {
    }

    @Override // v.c
    public void g() {
        r1 r1Var = ((k0) this.f449a).f417p;
        if (r1Var != null) {
            ((c1.w) r1Var).u();
        }
    }

    @Override // v.c
    public void h(int i4, int i5, int i6) {
        ((k0) this.f451c).I(i4, i5, i6);
    }

    @Override // v.c
    public Object i() {
        return this.f451c;
    }

    @Override // v.c
    public void j(int i4, int i5) {
        ((k0) this.f451c).O(i4, i5);
    }

    public void k(k0 k0Var, u uVar) {
        a1.d dVar = (a1.d) this.f449a;
        a1.d dVar2 = (a1.d) this.f450b;
        a1.d dVar3 = (a1.d) this.f451c;
        int iOrdinal = uVar.ordinal();
        if (iOrdinal == 0) {
            dVar.f(k0Var);
            dVar3.f(k0Var);
            return;
        }
        if (iOrdinal == 1) {
            dVar2.f(k0Var);
            dVar3.f(k0Var);
            return;
        }
        if (iOrdinal == 2) {
            if (k0Var.f411j != null) {
                dVar3.f(k0Var);
                return;
            } else {
                dVar.f(k0Var);
                return;
            }
        }
        if (iOrdinal != 3) {
            throw new d3.d();
        }
        if (k0Var.f411j != null) {
            dVar3.f(k0Var);
        } else {
            dVar2.f(k0Var);
        }
    }

    public void l(t2.i iVar, int i4) {
        if (i4 != 1 && i4 != 0) {
            throw new IllegalArgumentException(("Unsupported priority value: " + i4).toString());
        }
        if (((LinkedHashSet) this.f451c).add(iVar)) {
            ((t2.e) this.f450b).a(this, iVar, i4);
        }
    }

    public void m() {
        ((ArrayList) this.f450b).clear();
        this.f451c = this.f449a;
        ((k0) this.f449a).N();
    }

    public void n(t2.d dVar, t2.b bVar) {
        t2.e eVar = (t2.e) this.f450b;
        eVar.getClass();
        if (eVar.f2895e != 0) {
            return;
        }
        eVar.b();
        eVar.f2895e = -1;
        eVar.f2896f = dVar;
        if (bVar != null) {
            z3.b0 b0Var = eVar.f2891a;
            t2.g gVar = new t2.g(bVar);
            b0Var.getClass();
            b0Var.i(null, gVar);
        }
    }

    public Object o() {
        long jB = d0.k.b();
        if (jB == d0.n.f1048a) {
            return this.f451c;
        }
        d0.m mVar = (d0.m) ((AtomicReference) this.f449a).get();
        int iA = mVar.a(jB);
        if (iA >= 0) {
            return mVar.f1047c[iA];
        }
        return null;
    }

    public n0.j p() {
        return ((p0.b) this.f451c).f2496d.f2494c;
    }

    public long q() {
        return ((p0.b) this.f451c).f2496d.f2495d;
    }

    public boolean r(CharSequence charSequence, int i4, int i5, m2.u uVar) {
        if ((uVar.f2235c & 3) == 0) {
            m2.g gVar = (m2.g) this.f451c;
            n2.a aVarB = uVar.b();
            int iA = aVarB.a(8);
            if (iA != 0) {
                ((ByteBuffer) aVarB.f1282g).getShort(iA + aVarB.f1279d);
            }
            m2.d dVar = (m2.d) gVar;
            dVar.getClass();
            ThreadLocal threadLocal = m2.d.f2187b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i4 < i5) {
                sb.append(charSequence.charAt(i4));
                i4++;
            }
            TextPaint textPaint = dVar.f2188a;
            String string = sb.toString();
            int i6 = c2.c.f977a;
            boolean zHasGlyph = textPaint.hasGlyph(string);
            int i7 = uVar.f2235c & 4;
            uVar.f2235c = zHasGlyph ? i7 | 2 : i7 | 1;
        }
        return (uVar.f2235c & 3) == 2;
    }

    public boolean s() {
        return !(((a2) ((a1.d) this.f449a).f37e).isEmpty() && ((a2) ((a1.d) this.f451c).f37e).isEmpty() && ((a2) ((a1.d) this.f450b).f37e).isEmpty());
    }

    public boolean t() {
        if (((n2) this.f449a).getValue() != this.f451c) {
            return true;
        }
        m mVar = (m) this.f450b;
        return mVar != null && mVar.t();
    }

    public Object u(CharSequence charSequence, int i4, int i5, int i6, boolean z4, m2.p pVar) {
        int i7;
        char c4;
        m2.q qVar = new m2.q((m2.t) ((i0.a) this.f450b).f1610c);
        int iCodePointAt = Character.codePointAt(charSequence, i4);
        int i8 = 0;
        boolean zF = true;
        int iCharCount = i4;
        loop0: while (true) {
            i7 = iCharCount;
            while (iCharCount < i5 && i8 < i6 && zF) {
                SparseArray sparseArray = qVar.f2214c.f2230a;
                m2.t tVar = sparseArray == null ? null : (m2.t) sparseArray.get(iCodePointAt);
                if (qVar.f2212a == 2) {
                    if (tVar != null) {
                        qVar.f2214c = tVar;
                        qVar.f2217f++;
                    } else {
                        if (iCodePointAt == 65038) {
                            qVar.a();
                        } else if (iCodePointAt != 65039) {
                            m2.t tVar2 = qVar.f2214c;
                            if (tVar2.f2231b != null) {
                                if (qVar.f2217f != 1) {
                                    qVar.f2215d = tVar2;
                                    qVar.a();
                                } else if (qVar.b()) {
                                    qVar.f2215d = qVar.f2214c;
                                    qVar.a();
                                } else {
                                    qVar.a();
                                }
                                c4 = 3;
                            } else {
                                qVar.a();
                            }
                        }
                        c4 = 1;
                    }
                    c4 = 2;
                } else if (tVar == null) {
                    qVar.a();
                    c4 = 1;
                } else {
                    qVar.f2212a = 2;
                    qVar.f2214c = tVar;
                    qVar.f2217f = 1;
                    c4 = 2;
                }
                qVar.f2216e = iCodePointAt;
                if (c4 == 1) {
                    iCharCount = Character.charCount(Character.codePointAt(charSequence, i7)) + i7;
                    if (iCharCount < i5) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                    }
                } else if (c4 == 2) {
                    int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                    if (iCharCount2 < i5) {
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                    }
                    iCharCount = iCharCount2;
                } else if (c4 == 3) {
                    if (z4 || !r(charSequence, i7, iCharCount, qVar.f2215d.f2231b)) {
                        zF = pVar.f(charSequence, i7, iCharCount, qVar.f2215d.f2231b);
                        i8++;
                    }
                }
            }
            break loop0;
        }
        if (qVar.f2212a == 2 && qVar.f2214c.f2231b != null && ((qVar.f2217f > 1 || qVar.b()) && i8 < i6 && zF && (z4 || !r(charSequence, i7, iCharCount, qVar.f2214c.f2231b)))) {
            pVar.f(charSequence, i7, iCharCount, qVar.f2214c.f2231b);
        }
        return pVar.b();
    }

    public void v(Object obj) {
        long jB = d0.k.b();
        if (jB == d0.n.f1048a) {
            this.f451c = obj;
            return;
        }
        synchronized (this.f450b) {
            d0.m mVar = (d0.m) ((AtomicReference) this.f449a).get();
            int iA = mVar.a(jB);
            if (iA < 0) {
                ((AtomicReference) this.f449a).set(mVar.b(jB, obj));
            } else {
                mVar.f1047c[iA] = obj;
            }
        }
    }

    public void w(n0.j jVar) {
        ((p0.b) this.f451c).f2496d.f2494c = jVar;
    }

    public void x(w1.c cVar) {
        ((p0.b) this.f451c).f2496d.f2492a = cVar;
    }

    public void y(w1.i iVar) {
        ((p0.b) this.f451c).f2496d.f2493b = iVar;
    }

    public void z(long j4) {
        ((p0.b) this.f451c).f2496d.f2495d = j4;
    }

    public m(int i4) {
        switch (i4) {
            case 2:
                this.f449a = new AtomicReference(d0.k.f1033b);
                this.f450b = new Object();
                break;
            case 6:
                this.f451c = new a2.b(24);
                break;
            case 8:
                this.f449a = new WeakHashMap();
                this.f450b = new WeakHashMap();
                this.f451c = new WeakHashMap();
                break;
            default:
                this.f449a = new a1.d(2);
                this.f450b = new a1.d(2);
                this.f451c = new a1.d(2);
                break;
        }
    }

    public m(o1.s sVar, m mVar) {
        this.f449a = sVar;
        this.f450b = mVar;
        this.f451c = sVar.f2444d;
    }

    public m(k0 k0Var) {
        this.f449a = k0Var;
        this.f450b = new ArrayList();
        this.f451c = k0Var;
    }
}
