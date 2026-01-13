package v;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class u3 implements h0.e, Iterable, w3.a {

    /* renamed from: n, reason: collision with root package name */
    private int f5504n;

    /* renamed from: p, reason: collision with root package name */
    private int f5506p;

    /* renamed from: q, reason: collision with root package name */
    private int f5507q;

    /* renamed from: s, reason: collision with root package name */
    private boolean f5509s;

    /* renamed from: t, reason: collision with root package name */
    private int f5510t;

    /* renamed from: v, reason: collision with root package name */
    private HashMap f5512v;

    /* renamed from: w, reason: collision with root package name */
    private i.d0 f5513w;

    /* renamed from: m, reason: collision with root package name */
    private int[] f5503m = new int[0];

    /* renamed from: o, reason: collision with root package name */
    private Object[] f5505o = new Object[0];

    /* renamed from: r, reason: collision with root package name */
    private final Object f5508r = new Object();

    /* renamed from: u, reason: collision with root package name */
    private ArrayList f5511u = new ArrayList();

    private final b B(int i5) {
        int i6;
        if (this.f5509s) {
            v.t("use active SlotWriter to crate an anchor for location instead");
        }
        if (i5 < 0 || i5 >= (i6 = this.f5504n)) {
            return null;
        }
        return w3.n(this.f5511u, i5, i6);
    }

    public final d1 A(int i5) {
        b bVarB;
        HashMap map = this.f5512v;
        if (map == null || (bVarB = B(i5)) == null) {
            return null;
        }
        return (d1) map.get(bVarB);
    }

    public final b b(int i5) {
        if (this.f5509s) {
            v.t("use active SlotWriter to create an anchor location instead");
        }
        boolean z4 = false;
        if (i5 >= 0 && i5 < this.f5504n) {
            z4 = true;
        }
        if (!z4) {
            o2.a("Parameter index is out of range");
        }
        ArrayList arrayList = this.f5511u;
        int iS = w3.s(arrayList, i5, this.f5504n);
        if (iS >= 0) {
            return (b) arrayList.get(iS);
        }
        b bVar = new b(i5);
        arrayList.add(-(iS + 1), bVar);
        return bVar;
    }

    public final int c(b bVar) {
        if (this.f5509s) {
            v.t("Use active SlotWriter to determine anchor location instead");
        }
        if (!bVar.b()) {
            o2.a("Anchor refers to a group that was removed");
        }
        return bVar.a();
    }

    public final void d(t3 t3Var, HashMap map) {
        if (!(t3Var.z() == this && this.f5507q > 0)) {
            v.t("Unexpected reader close()");
        }
        this.f5507q--;
        if (map != null) {
            synchronized (this.f5508r) {
                try {
                    HashMap map2 = this.f5512v;
                    if (map2 != null) {
                        map2.putAll(map);
                    } else {
                        this.f5512v = map;
                    }
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void h(x3 x3Var, int[] iArr, int i5, Object[] objArr, int i6, ArrayList arrayList, HashMap map, i.d0 d0Var) {
        if (!(x3Var.c0() == this && this.f5509s)) {
            o2.a("Unexpected writer close()");
        }
        this.f5509s = false;
        z(iArr, i5, objArr, i6, arrayList, map, d0Var);
    }

    public final void i() {
        this.f5513w = new i.d0(0, 1, null);
    }

    public boolean isEmpty() {
        return this.f5504n == 0;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b1(this, 0, this.f5504n);
    }

    public final void j() {
        this.f5512v = new HashMap();
    }

    public final boolean k() {
        return this.f5504n > 0 && (this.f5503m[1] & 67108864) != 0;
    }

    public final ArrayList l() {
        return this.f5511u;
    }

    public final i.d0 m() {
        return this.f5513w;
    }

    public final int[] n() {
        return this.f5503m;
    }

    public final int o() {
        return this.f5504n;
    }

    public final Object[] p() {
        return this.f5505o;
    }

    public final int q() {
        return this.f5506p;
    }

    public final HashMap r() {
        return this.f5512v;
    }

    public final int s() {
        return this.f5510t;
    }

    public final boolean t() {
        return this.f5509s;
    }

    public final boolean u(int i5, b bVar) {
        if (this.f5509s) {
            v.t("Writer is active");
        }
        if (!(i5 >= 0 && i5 < this.f5504n)) {
            v.t("Invalid group index");
        }
        if (y(bVar)) {
            int iO = w3.o(this.f5503m, i5) + i5;
            int iA = bVar.a();
            if (i5 <= iA && iA < iO) {
                return true;
            }
        }
        return false;
    }

    public final boolean v(b bVar, b bVar2) {
        int iA = bVar.a();
        int iO = w3.o(this.f5503m, iA) + iA;
        int iA2 = bVar2.a();
        return iA <= iA2 && iA2 < iO;
    }

    public final t3 w() {
        if (this.f5509s) {
            throw new IllegalStateException("Cannot read while a writer is pending");
        }
        this.f5507q++;
        return new t3(this);
    }

    public final x3 x() {
        if (this.f5509s) {
            v.t("Cannot start a writer when another writer is pending");
        }
        if (!(this.f5507q <= 0)) {
            v.t("Cannot start a writer when a reader is pending");
        }
        this.f5509s = true;
        this.f5510t++;
        return new x3(this);
    }

    public final boolean y(b bVar) {
        int iS;
        return bVar.b() && (iS = w3.s(this.f5511u, bVar.a(), this.f5504n)) >= 0 && v3.n.a(this.f5511u.get(iS), bVar);
    }

    public final void z(int[] iArr, int i5, Object[] objArr, int i6, ArrayList arrayList, HashMap map, i.d0 d0Var) {
        this.f5503m = iArr;
        this.f5504n = i5;
        this.f5505o = objArr;
        this.f5506p = i6;
        this.f5511u = arrayList;
        this.f5512v = map;
        this.f5513w = d0Var;
    }
}
